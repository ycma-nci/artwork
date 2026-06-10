package com.artwork.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "作品搜索请求")
public class WorkSearchReq {

    @Schema(description = "关键词（搜索标题）", example = "落日")
    private String keyword;

    @Schema(description = "页码", example = "1")
    private int pageNum = 1;

    @Schema(description = "每页条数", example = "10")
    private int pageSize = 10;

    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }
    public int getPageNum() { return pageNum; }
    public void setPageNum(int pageNum) { this.pageNum = pageNum; }
    public int getPageSize() { return pageSize; }
    public void setPageSize(int pageSize) { this.pageSize = pageSize; }
}
