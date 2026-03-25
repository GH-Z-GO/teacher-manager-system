package com.grade.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.common.R;
import com.grade.entity.Notice;
import com.grade.mapper.NoticeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notice")
public class NoticeController {
    
    @Autowired
    private NoticeMapper noticeMapper;
    
    @GetMapping("/page")
    public R<Page<Notice>> getPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        Page<Notice> page = new Page<>(pageNum, pageSize);
        com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<Notice> wrapper =
            new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<>();
        wrapper.orderByDesc(Notice::getCreateTime);
        return R.success(noticeMapper.selectPage(page, wrapper));
    }
    
    @GetMapping("/{id}")
    public R<Notice> getById(@PathVariable Long id) {
        return R.success(noticeMapper.selectById(id));
    }
    
    @PostMapping
    public R<String> add(@RequestBody Notice notice) {
        noticeMapper.insert(notice);
        return R.success("发布成功");
    }
    
    @DeleteMapping("/{id}")
    public R<String> delete(@PathVariable Long id) {
        noticeMapper.deleteById(id);
        return R.success("删除成功");
    }
}
