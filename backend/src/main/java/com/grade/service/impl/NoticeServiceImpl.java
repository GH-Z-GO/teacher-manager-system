package com.grade.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.grade.entity.Notice;
import com.grade.mapper.NoticeMapper;
import com.grade.service.NoticeService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NoticeServiceImpl extends ServiceImpl<NoticeMapper, Notice> implements NoticeService {

    @Override
    public List<Notice> getNoticeList() {
        return this.list();
    }

    @Override
    public Notice getNoticeDetail(Long id) {
        return this.getById(id);
    }

    @Override
    public boolean addNotice(Notice notice) {
        notice.setCreateTime(LocalDateTime.now());
        notice.setUpdateTime(LocalDateTime.now());
        notice.setPublishTime(LocalDateTime.now());
        return this.save(notice);
    }

    @Override
    public boolean updateNotice(Notice notice) {
        notice.setUpdateTime(LocalDateTime.now());
        return this.updateById(notice);
    }

    @Override
    public boolean deleteNotice(Long id) {
        return this.removeById(id);
    }
}
