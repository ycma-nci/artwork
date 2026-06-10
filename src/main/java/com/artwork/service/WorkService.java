package com.artwork.service;

import com.artwork.entity.Work;

import java.util.List;

public interface WorkService {

    Long saveWork(Long userId, String title, String content, String publishScope);

    Long saveWork(Long userId, String title, String description, String content, String publishScope);

    void deleteWork(Long workId, Long userId);

    List<Work> listByUser(Long userId);

    Work getById(Long workId);

    List<Work> searchPublic(String keyword, int pageNum, int pageSize);
}
