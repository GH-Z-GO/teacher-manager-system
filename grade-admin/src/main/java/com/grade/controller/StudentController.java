package com.grade.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.common.R;
import com.grade.entity.Student;
import com.grade.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    
    @Autowired
    private StudentService studentService;
    
    @GetMapping("/page")
    public R<Page<Student>> getPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Long classId) {
        return R.success(studentService.getPage(pageNum, pageSize, name, classId));
    }
    
    @GetMapping("/{id}")
    public R<Student> getById(@PathVariable Long id) {
        return R.success(studentService.getById(id));
    }
    
    @PostMapping
    public R<String> add(@RequestBody Student student) {
        studentService.add(student);
        return R.success("添加成功");
    }
    
    @PutMapping
    public R<String> update(@RequestBody Student student) {
        studentService.update(student);
        return R.success("更新成功");
    }
    
    @DeleteMapping("/{id}")
    public R<String> delete(@PathVariable Long id) {
        studentService.delete(id);
        return R.success("删除成功");
    }
    
    @GetMapping("/list")
    public R<List<Student>> list(@RequestParam(required = false) Long classId) {
        return R.success(studentService.listByClass(classId));
    }
}
