package com.grade.controller;

import com.grade.common.Result;
import com.grade.entity.Teacher;
import com.grade.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/teacher")
@CrossOrigin(origins = "*")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    @GetMapping("/list")
    public Result<List<Map<String, Object>>> getTeacherList() {
        return Result.success(teacherService.getTeacherList());
    }

    @PostMapping("/add")
    public Result<Boolean> addTeacher(@RequestBody Teacher teacher) {
        return Result.success(teacherService.addTeacher(teacher));
    }

    @PutMapping("/update")
    public Result<Boolean> updateTeacher(@RequestBody Teacher teacher) {
        return Result.success(teacherService.updateById(teacher));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> deleteTeacher(@PathVariable Long id) {
        return Result.success(teacherService.removeById(id));
    }
}
