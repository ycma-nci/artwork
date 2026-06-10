package com.artwork.service;

import com.artwork.entity.Work;
import com.artwork.enums.PublishScope;
import com.artwork.mapper.WorkMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkServiceImpl implements WorkService {

    private final WorkMapper workMapper;

    public WorkServiceImpl(WorkMapper workMapper) {
        this.workMapper = workMapper;
    }

    @Override
    public Long saveWork(Long userId, String title, String content, String publishScope) {
        return saveWork(userId, title, null, content, publishScope);
    }

    public Long saveWork(Long userId, String title, String description, String content, String publishScope) {
        Work work = new Work();
        work.setUserId(userId);
        work.setTitle(title);
        work.setDescription(description);
        work.setContent(content);
        work.setPublishScope("private".equals(publishScope) ? PublishScope.PRIVATE : PublishScope.PUBLIC);
        workMapper.insert(work);
        return work.getWorkId();
    }

    @Override
    public void deleteWork(Long workId, Long userId) {
        Work work = workMapper.selectById(workId);
        if (work == null) {
            throw new RuntimeException("作品不存在");
        }
        if (!work.getUserId().equals(userId)) {
            throw new RuntimeException("无权删除该作品");
        }
        workMapper.deleteById(workId);
    }

    @Override
    public List<Work> listByUser(Long userId) {
        return workMapper.selectList(
                new LambdaQueryWrapper<Work>()
                        .eq(Work::getUserId, userId)
                        .orderByDesc(Work::getCreatedAt));
    }

    @Override
    public Work getById(Long workId) {
        Work work = workMapper.selectById(workId);
        if (work == null) {
            throw new RuntimeException("作品不存在");
        }
        return work;
    }

    @Override
    public List<Work> searchPublic(String keyword, int pageNum, int pageSize) {
        LambdaQueryWrapper<Work> wrapper = new LambdaQueryWrapper<Work>()
                .eq(Work::getPublishScope, PublishScope.PUBLIC)
                .orderByDesc(Work::getCreatedAt);

        if (keyword != null && !keyword.isBlank()) {
            wrapper.like(Work::getTitle, keyword);
        }

        Page<Work> page = workMapper.selectPage(new Page<>(pageNum, pageSize), wrapper);
        return page.getRecords();
    }
}
