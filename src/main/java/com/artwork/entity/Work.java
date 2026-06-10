package com.artwork.entity;

import com.artwork.enums.PublishScope;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "作品实体")
@TableName("work")
public class Work {

    @Schema(description = "作品ID")
    @TableId(type = IdType.AUTO)
    private Long workId;

    @Schema(description = "作者ID")
    private Long userId;

    @Schema(description = "作品标题", example = "落日余晖")
    private String title;

    @Schema(description = "作品说明", example = "用油画模式绘制的一次日落")
    private String description;

    @Schema(description = "作品数据（画布JSON）")
    private String content;

    @Schema(description = "发布范围：public-公开，private-仅自己可见", example = "public")
    private PublishScope publishScope;

    @Schema(description = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @Schema(description = "更新时间")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;

    public Long getWorkId() { return workId; }
    public void setWorkId(Long workId) { this.workId = workId; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public PublishScope getPublishScope() { return publishScope; }
    public void setPublishScope(PublishScope publishScope) { this.publishScope = publishScope; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
