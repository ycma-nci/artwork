package com.artwork.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Schema(description = "评星请求")
public class RatingReq {

    @NotNull(message = "作品ID不能为空")
    @Schema(description = "作品ID", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long workId;

    @NotNull(message = "评星不能为空")
    @Min(value = 1, message = "评星最低为1星")
    @Max(value = 5, message = "评星最高为5星")
    @Schema(description = "评星分数（1-5）", example = "5", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer score;

    public Long getWorkId() { return workId; }
    public void setWorkId(Long workId) { this.workId = workId; }
    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }
}
