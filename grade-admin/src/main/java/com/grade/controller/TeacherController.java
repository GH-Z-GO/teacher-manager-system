package com.grade.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.common.R;
import com.grade.entity.Teacher;
import com.grade.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teacher")
public class TeacherController {
    
    @Autowired
    private TeacherService teacherService;
    
    @GetMapping("/page")
    public R<Page<Teacher>> getPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String name) {
        return R.success(teacherService.getPage(pageNum, pageSize, name));
    }
    
    @GetMapping("/{id}")
    public R<Teacher> getById(@PathVariable Long id) {
        return R.success(teacherService.getById(id));
    }
    
    @PostMapping
    public R<String> add(@RequestBody Teacher teacher) {
        teacherService.add(teacher);
        return R.success("添加成功");
    }
    
    @PutMapping
    public R<String> update(@RequestBody Teacher teacher) {
        teacherService.update(teacher);
        return R.success("更新成功");
    }
    
    @DeleteMapping("/{id}")
    public R<String> delete(@PathVariable Long id) {
        teacherService.delete(id);
        return R.success("删除成功");
    }
    
    @GetMapping("/list")
    public R<List<Teacher>> list() {
        return R.success(teacherService.list());
    }
}
