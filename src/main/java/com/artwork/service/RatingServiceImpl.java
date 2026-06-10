package com.artwork.service;

import com.artwork.entity.Rating;
import com.artwork.mapper.RatingMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;

@Service
public class RatingServiceImpl implements RatingService {

    private final RatingMapper ratingMapper;

    public RatingServiceImpl(RatingMapper ratingMapper) {
        this.ratingMapper = ratingMapper;
    }

    @Override
    public void rate(Long workId, Long userId, Integer score) {
        LambdaQueryWrapper<Rating> wrapper = new LambdaQueryWrapper<Rating>()
                .eq(Rating::getWorkId, workId)
                .eq(Rating::getUserId, userId);

        Rating existing = ratingMapper.selectOne(wrapper);
        if (existing != null) {
            existing.setScore(score);
            ratingMapper.updateById(existing);
        } else {
            Rating rating = new Rating();
            rating.setWorkId(workId);
            rating.setUserId(userId);
            rating.setScore(score);
            ratingMapper.insert(rating);
        }
    }

    @Override
    public Double getAverageScore(Long workId) {
        return ratingMapper.selectList(
                new LambdaQueryWrapper<Rating>().eq(Rating::getWorkId, workId))
                .stream()
                .mapToInt(Rating::getScore)
                .average()
                .orElse(0.0);
    }

    @Override
    public Integer getUserRating(Long workId, Long userId) {
        Rating rating = ratingMapper.selectOne(
                new LambdaQueryWrapper<Rating>()
                        .eq(Rating::getWorkId, workId)
                        .eq(Rating::getUserId, userId));
        return rating != null ? rating.getScore() : null;
    }
}
