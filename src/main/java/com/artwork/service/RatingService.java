package com.artwork.service;

public interface RatingService {

    void rate(Long workId, Long userId, Integer score);

    Double getAverageScore(Long workId);

    Integer getUserRating(Long workId, Long userId);
}
