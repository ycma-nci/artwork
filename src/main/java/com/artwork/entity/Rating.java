package com.artwork.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "评价实体")
@TableName("rating")
public class Rating {

    @Schema(description = "评价ID")
    @TableId(type = IdType.AUTO)
    private Long ratingId;

    @Schema(description = "作品ID")
    private Long workId;

    @Schema(description = "评价用户ID")
    private Long userId;

    @Schema(description = "评星（1-5）", example = "5")
    private Integer score;

    @Schema(description = "评价时间")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    public Long getRatingId() { return ratingId; }
    public void setRatingId(Long ratingId) { this.ratingId = ratingId; }
    public Long getWorkId() { return workId; }
    public void setWorkId(Long workId) { this.workId = workId; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
