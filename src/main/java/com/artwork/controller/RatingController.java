package com.artwork.controller;

import com.artwork.dto.ApiResponse;
import com.artwork.dto.RatingReq;
import com.artwork.service.RatingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@Tag(name = "评价管理", description = "作品评星相关接口")
@RestController
@RequestMapping("/api/ratings")
public class RatingController {

    private final RatingService ratingService;

    public RatingController(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    @Operation(summary = "评星/修改评星")
    @PostMapping
    public ApiResponse<Void> rate(@RequestHeader Long userId,
                                  @Valid @RequestBody RatingReq req) {
        ratingService.rate(req.getWorkId(), userId, req.getScore());
        return ApiResponse.success();
    }

    @Operation(summary = "获取作品平均分")
    @GetMapping("/average/{workId}")
    public ApiResponse<Double> getAverage(@PathVariable Long workId) {
        Double avg = ratingService.getAverageScore(workId);
        return ApiResponse.success(avg);
    }

    @Operation(summary = "获取用户对作品的评星")
    @GetMapping("/{workId}/{userId}")
    public ApiResponse<Integer> getUserRating(@PathVariable Long workId,
                                              @PathVariable Long userId) {
        Integer score = ratingService.getUserRating(workId, userId);
        return ApiResponse.success(score);
    }
}
