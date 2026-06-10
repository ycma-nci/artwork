package com.artwork.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "保存作品请求")
public class WorkSaveReq {

    @NotBlank(message = "作品标题不能为空")
    @Schema(description = "作品标题", example = "落日余晖", requiredMode = Schema.RequiredMode.REQUIRED)
    private String title;

    @Schema(description = "作品说明", example = "用油画模式绘制的一次日落")
    private String description;

    @Schema(description = "作品数据（画布JSON）")
    private String content;

    @Schema(description = "发布范围：public-公开，private-仅自己可见", example = "public")
    private String publishScope;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getPublishScope() { return publishScope; }
    public void setPublishScope(String publishScope) { this.publishScope = publishScope; }
}
