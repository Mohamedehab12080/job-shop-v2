package com.jobshop.platform.matching.controller;

import com.jobshop.platform.matching.api.service.MatchingService;
import com.jobshop.platform.matching.controller.config.SecurityAPIScopes;
import com.jobshop.platform.matching.controller.generated.MatchingController;
import com.jobshop.platform.matching.model.generated.AiRetrainResponseVTO;
import com.jobshop.platform.matching.model.generated.MatchingFeedPageVTO;
import com.jobshop.platform.matching.model.generated.MatchingRecommendationVTO;
import com.jobshop.platform.matching.model.generated.RecommendationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class MatchingControllerImpl implements MatchingController {

    private final MatchingService matchingService;

    @Override
    @Secured({SecurityAPIScopes.SC_READ_MATCHED_FEED})
    public ResponseEntity<MatchingFeedPageVTO> _getMatchedFeed(Integer page, Integer size) {
        return ResponseEntity.ok(matchingService.getMatchedFeed(page, size));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_REQUEST_AI_RECOMMENDATION})
    public ResponseEntity<MatchingRecommendationVTO> _recommendBySkills(RecommendationRequest recommendationRequest) {
        return ResponseEntity.ok(matchingService.recommendBySkills(recommendationRequest));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_RETRAIN_AI_MODEL})
    public ResponseEntity<AiRetrainResponseVTO> _retrainAiModel() {
        return ResponseEntity.ok(matchingService.retrainAiModel());
    }
}
