package com.grade.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.common.R;
import com.grade.entity.GradeClass;
import com.grade.mapper.GradeClassMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/class")
public class ClassController {
    
    @Autowired
    private GradeClassMapper gradeClassMapper;
    
    @GetMapping("/page")
    public R<Page<GradeClass>> getPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        Page<GradeClass> page = new Page<>(pageNum, pageSize);
        com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<GradeClass> wrapper =
            new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<>();
        wrapper.orderByDesc(GradeClass::getCreateTime);
        return R.success(gradeClassMapper.selectPage(page, wrapper));
    }
    
    @GetMapping("/{id}")
    public R<GradeClass> getById(@PathVariable Long id) {
        return R.success(gradeClassMapper.selectById(id));
    }
    
    @PostMapping
    public R<String> add(@RequestBody GradeClass gradeClass) {
        gradeClassMapper.insert(gradeClass);
        return R.success("添加成功");
    }
    
    @PutMapping
    public R<String> update(@RequestBody GradeClass gradeClass) {
        gradeClassMapper.updateById(gradeClass);
        return R.success("更新成功");
    }
    
    @DeleteMapping("/{id}")
    public R<String> delete(@PathVariable Long id) {
        gradeClassMapper.deleteById(id);
        return R.success("删除成功");
    }
}
