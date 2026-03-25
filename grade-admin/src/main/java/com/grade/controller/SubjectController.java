package com.grade.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.common.R;
import com.grade.entity.Subject;
import com.grade.mapper.SubjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/subject")
public class SubjectController {
    
    @Autowired
    private SubjectMapper subjectMapper;
    
    @GetMapping("/page")
    public R<Page<Subject>> getPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        Page<Subject> page = new Page<>(pageNum, pageSize);
        com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<Subject> wrapper =
            new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<>();
        wrapper.orderByAsc(Subject::getId);
        return R.success(subjectMapper.selectPage(page, wrapper));
    }
    
    @GetMapping("/{id}")
    public R<Subject> getById(@PathVariable Long id) {
        return R.success(subjectMapper.selectById(id));
    }
    
    @PostMapping
    public R<String> add(@RequestBody Subject subject) {
        subjectMapper.insert(subject);
        return R.success("添加成功");
    }
    
    @PutMapping
    public R<String> update(@RequestBody Subject subject) {
        subjectMapper.updateById(subject);
        return R.success("更新成功");
    }
    
    @DeleteMapping("/{id}")
    public R<String> delete(@PathVariable Long id) {
        subjectMapper.deleteById(id);
        return R.success("删除成功");
    }
    
    @GetMapping("/list")
    public R<?> list() {
        return R.success(subjectMapper.selectList(null));
    }
}
