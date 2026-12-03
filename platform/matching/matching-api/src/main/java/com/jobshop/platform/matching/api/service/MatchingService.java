package com.jobshop.platform.matching.api.service;

import com.jobshop.platform.jobseeker.model.generated.JobSeekerInventoryVTO;
import com.jobshop.platform.matching.model.dto.MatchEvaluation;
import com.jobshop.platform.matching.model.generated.AiRetrainResponseVTO;
import com.jobshop.platform.matching.model.generated.MatchingFeedPageVTO;
import com.jobshop.platform.matching.model.generated.MatchingRecommendationVTO;
import com.jobshop.platform.matching.model.generated.RecommendationRequest;
import com.jobshop.platform.post.model.generated.PostVTO;

public interface MatchingService {
    MatchingFeedPageVTO getMatchedFeed(Integer page, Integer size);

    MatchingRecommendationVTO recommendBySkills(RecommendationRequest request);

    AiRetrainResponseVTO retrainAiModel();

    MatchEvaluation evaluateMatch(JobSeekerInventoryVTO inventory, PostVTO post, double minRatio);

    MatchEvaluation evaluateMatchForCurrentSeeker(Long postId, double minRatio);
}
