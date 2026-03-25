package com.grade.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.common.R;
import com.grade.entity.Exam;
import com.grade.mapper.ExamMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/exam")
public class ExamController {
    
    @Autowired
    private ExamMapper examMapper;
    
    @GetMapping("/page")
    public R<Page<Exam>> getPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        Page<Exam> page = new Page<>(pageNum, pageSize);
        com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<Exam> wrapper =
            new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<>();
        wrapper.orderByDesc(Exam::getExamDate);
        return R.success(examMapper.selectPage(page, wrapper));
    }
    
    @GetMapping("/{id}")
    public R<Exam> getById(@PathVariable Long id) {
        return R.success(examMapper.selectById(id));
    }
    
    @PostMapping
    public R<String> add(@RequestBody Exam exam) {
        examMapper.insert(exam);
        return R.success("创建成功");
    }
    
    @PutMapping
    public R<String> update(@RequestBody Exam exam) {
        examMapper.updateById(exam);
        return R.success("更新成功");
    }
    
    @DeleteMapping("/{id}")
    public R<String> delete(@PathVariable Long id) {
        examMapper.deleteById(id);
        return R.success("删除成功");
    }
}
