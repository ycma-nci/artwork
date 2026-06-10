package com.artwork.controller;

import com.artwork.dto.ApiResponse;
import com.artwork.dto.WorkSaveReq;
import com.artwork.dto.WorkSearchReq;
import com.artwork.entity.Work;
import com.artwork.service.WorkService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "作品管理", description = "作品的创建、查看、搜索、删除")
@RestController
@RequestMapping("/api/works")
public class WorkController {

    private final WorkService workService;

    public WorkController(WorkService workService) {
        this.workService = workService;
    }

    @Operation(summary = "保存作品")
    @PostMapping
    public ApiResponse<Long> saveWork(@RequestHeader Long userId,
                                      @Valid @RequestBody WorkSaveReq req) {
        Long workId = workService.saveWork(userId, req.getTitle(), req.getDescription(), req.getContent(), req.getPublishScope());
        return ApiResponse.created(workId);
    }

    @Operation(summary = "删除作品")
    @DeleteMapping("/{workId}")
    public ApiResponse<Void> deleteWork(@PathVariable Long workId,
                                        @RequestHeader Long userId) {
        workService.deleteWork(workId, userId);
        return ApiResponse.success();
    }

    @Operation(summary = "获取用户的作品列表")
    @GetMapping("/my")
    public ApiResponse<List<Work>> myWorks(@RequestHeader Long userId) {
        List<Work> works = workService.listByUser(userId);
        return ApiResponse.success(works);
    }

    @Operation(summary = "获取作品详情")
    @GetMapping("/{workId}")
    public ApiResponse<Work> getWork(@PathVariable Long workId) {
        Work work = workService.getById(workId);
        return ApiResponse.success(work);
    }

    @Operation(summary = "搜索公开作品")
    @GetMapping("/search")
    public ApiResponse<List<Work>> searchWorks(@Valid WorkSearchReq req) {
        List<Work> works = workService.searchPublic(req.getKeyword(), req.getPageNum(), req.getPageSize());
        return ApiResponse.success(works);
    }
}
