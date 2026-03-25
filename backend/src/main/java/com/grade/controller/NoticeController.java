package com.grade.controller;

import com.grade.common.Result;
import com.grade.entity.Notice;
import com.grade.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notice")
@CrossOrigin(origins = "*")
public class NoticeController {

    @Autowired
    private NoticeService noticeService;

    @GetMapping("/list")
    public Result<List<Notice>> getNoticeList() {
        return Result.success(noticeService.getNoticeList());
    }

    @GetMapping("/detail/{id}")
    public Result<Notice> getNoticeDetail(@PathVariable Long id) {
        return Result.success(noticeService.getNoticeDetail(id));
    }

    @PostMapping("/add")
    public Result<Boolean> addNotice(@RequestBody Notice notice) {
        return Result.success(noticeService.addNotice(notice));
    }

    @PutMapping("/update")
    public Result<Boolean> updateNotice(@RequestBody Notice notice) {
        return Result.success(noticeService.updateNotice(notice));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> deleteNotice(@PathVariable Long id) {
        return Result.success(noticeService.deleteNotice(id));
    }
}
