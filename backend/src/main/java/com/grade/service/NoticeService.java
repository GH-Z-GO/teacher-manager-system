package com.grade.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.grade.entity.Notice;
import java.util.List;

public interface NoticeService extends IService<Notice> {
    List<Notice> getNoticeList();
    Notice getNoticeDetail(Long id);
    boolean addNotice(Notice notice);
    boolean updateNotice(Notice notice);
    boolean deleteNotice(Long id);
}
