package com.grade.controller;

import com.grade.common.Result;
import com.grade.entity.Exam;
import com.grade.service.ExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/exam")
@CrossOrigin(origins = "*")
public class ExamController {

    @Autowired
    private ExamService examService;

    @GetMapping("/list")
    public Result<List<Map<String, Object>>> getExamList() {
        return Result.success(examService.getExamList());
    }

    @PostMapping("/add")
    public Result<Boolean> addExam(@RequestBody Exam exam) {
        return Result.success(examService.addExam(exam));
    }

    @PutMapping("/update")
    public Result<Boolean> updateExam(@RequestBody Exam exam) {
        return Result.success(examService.updateById(exam));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> deleteExam(@PathVariable Long id) {
        return Result.success(examService.removeById(id));
    }
}
