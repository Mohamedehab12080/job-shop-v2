package com.jobshop.platform.matching.adapter.ai;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.platform.matching.adapter.ai.client.AiMatchingClientImpl;
import com.jobshop.platform.matching.adapter.ai.config.MatchingAiProperties;
import com.jobshop.platform.matching.adapter.ai.mq.handler.PostEventMQHandler;
import com.jobshop.platform.matching.api.repository.AiSyncOutboxRepository;
import com.jobshop.platform.matching.model.dto.AiRecommendationDTO;
import com.jobshop.platform.matching.model.dto.AiRetrainDTO;
import com.jobshop.platform.matching.model.entity.AiSyncOutbox;
import com.jobshop.platform.post.model.enums.PostEvents;
import com.jobshop.platform.post.model.event.data.PostDeletedEventData;
import com.jobshop.platform.post.model.event.data.PostPublishedEventData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withServerError;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

class AiMatchingAdapterUnitTest {

    private MockRestServiceServer mockServer;
    private AiMatchingClientImpl client;
    private MatchingAiProperties properties;
    private AiSyncOutboxRepository outboxRepository;
    private PostEventMQHandler postEventHandler;

    @BeforeEach
    void setUp() {
        RestClient.Builder builder = RestClient.builder().baseUrl("http://localhost:5000");
        mockServer = MockRestServiceServer.bindTo(builder).build();
        properties = new MatchingAiProperties();
        properties.setBaseUrl("http://localhost:5000");
        properties.setTimeoutMs(3000);
        properties.setFallbackEnabled(true);

        client = new AiMatchingClientImpl(builder.build(), properties);
        outboxRepository = mock(AiSyncOutboxRepository.class);
        when(outboxRepository.save(any(AiSyncOutbox.class))).thenAnswer(inv -> inv.getArgument(0));
        postEventHandler = new PostEventMQHandler(outboxRepository, client, new ObjectMapper());
    }

    @Test
    void recommendParsesAiPayloadAndSupportsFallbackOnFailure() {
        String responseJson = """
                {
                  "recommendedPosts": [
                    {
                      "postId": "42",
                      "jobTitle": "Senior Backend Engineer",
                      "rowType": "in site",
                      "similarityScore": 0.85,
                      "skillCoverage": 0.75,
                      "rfConfidence": 0.90,
                      "hybridScore": 0.84,
                      "matchSource": "HYBRID",
                      "matchedSkills": ["Java", "Spring Boot"],
                      "missingSkills": ["Kubernetes"]
                    }
                  ],
                  "recommendedCareers": [
                    {
                      "jobTitle": "Java Architect",
                      "rowType": "Train",
                      "similarityScore": 0.80,
                      "skillCoverage": 0.70,
                      "rfConfidence": 0.88,
                      "hybridScore": 0.81,
                      "matchSource": "HYBRID",
                      "matchedSkills": ["Java"],
                      "missingSkills": ["Kafka"]
                    }
                  ],
                  "rfPredictedTitles": [
                    {"jobTitle": "Java Architect", "confidence": 0.88}
                  ]
                }
                """;
        mockServer.expect(requestTo("http://localhost:5000/v1/recommendations"))
                .andExpect(method(HttpMethod.POST))
                .andRespond(withSuccess(responseJson, MediaType.APPLICATION_JSON));

        AiRecommendationDTO ok = client.recommend(List.of("Java", "Spring Boot"), 10, 0.25);
        assertFalse(ok.isFallbackUsed());
        assertEquals(1, ok.getRecommendedPosts().size());
        assertEquals("42", ok.getRecommendedPosts().get(0).getPostId());
        assertEquals(1, ok.getRecommendedCareers().size());
        assertEquals("Java Architect", ok.getRfPredictedTitles().get(0).getJobTitle());
        mockServer.verify();

        mockServer.reset();
        mockServer.expect(requestTo("http://localhost:5000/v1/recommendations"))
                .andExpect(method(HttpMethod.POST))
                .andRespond(withServerError());

        AiRecommendationDTO fallback = client.recommend(List.of("Java"), 10, 0.25);
        assertTrue(fallback.isFallbackUsed());
        assertTrue(fallback.getRecommendedPosts().isEmpty());
        mockServer.verify();
    }

    @Test
    void retrainParsesMetricsAndThrows503WhenUnavailable() {
        mockServer.expect(requestTo("http://localhost:5000/train-model"))
                .andExpect(method(HttpMethod.POST))
                .andRespond(withSuccess("""
                        {"status":"retrained","accuracy":0.92,"numSamples":120}
                        """, MediaType.APPLICATION_JSON));

        AiRetrainDTO retrain = client.retrain();
        assertEquals("retrained", retrain.getStatus());
        assertEquals(0.92, retrain.getAccuracy(), 0.001);
        assertEquals(120, retrain.getNumSamples());
        mockServer.verify();

        mockServer.reset();
        mockServer.expect(requestTo("http://localhost:5000/train-model"))
                .andExpect(method(HttpMethod.POST))
                .andRespond(withServerError());

        BusinessException ex = assertThrows(BusinessException.class, () -> client.retrain());
        assertEquals(503, ex.getError().httpStatusCode());
    }

    @Test
    void mqHandlerPersistsOutboxAndSyncsCorpusOnPostPublishedAndDeleted() {
        mockServer.expect(requestTo("http://localhost:5000/corpus/posts"))
                .andExpect(method(HttpMethod.POST))
                .andRespond(withSuccess());
        mockServer.expect(requestTo("http://localhost:5000/corpus/posts/77"))
                .andExpect(method(HttpMethod.DELETE))
                .andRespond(withSuccess());

        postEventHandler.handleEvent(PostEvents.POST_PUBLISHED, PostPublishedEventData.builder()
                .postId(77L)
                .companyId(5L)
                .title("Platform Engineer")
                .skills(List.of("Java", "Docker"))
                .qualifications(List.of("B.Sc."))
                .build());

        postEventHandler.handleEvent(PostEvents.POST_DELETED, PostDeletedEventData.builder()
                .postId(77L)
                .build());

        mockServer.verify();

        ArgumentCaptor<AiSyncOutbox> captor = ArgumentCaptor.forClass(AiSyncOutbox.class);
        verify(outboxRepository, atLeast(2)).save(captor.capture());
        List<AiSyncOutbox> saved = captor.getAllValues();
        assertTrue(saved.stream().anyMatch(o -> "POST_PUBLISHED".equals(o.getEventType()) && "SYNCED".equals(o.getSyncStatus())));
        assertTrue(saved.stream().anyMatch(o -> "POST_DELETED".equals(o.getEventType()) && "SYNCED".equals(o.getSyncStatus())));
    }
}
