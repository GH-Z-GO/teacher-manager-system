package com.grade.controller;

import com.grade.common.Result;
import com.grade.entity.Student;
import com.grade.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/student")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/list")
    public Result<List<Map<String, Object>>> getStudentList() {
        return Result.success(studentService.getStudentList());
    }

    @GetMapping("/detail/{id}")
    public Result<Map<String, Object>> getStudentDetail(@PathVariable Long id) {
        return Result.success(studentService.getStudentDetail(id));
    }

    @PostMapping("/add")
    public Result<Boolean> addStudent(@RequestBody Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        return Result.success(studentService.save(student));
    }

    @PutMapping("/update")
    public Result<Boolean> updateStudent(@RequestBody Student student) {
        student.setUpdateTime(LocalDateTime.now());
        return Result.success(studentService.updateById(student));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> deleteStudent(@PathVariable Long id) {
        return Result.success(studentService.removeById(id));
    }
}
