package com.grade.controller;

import com.grade.common.Result;
import com.grade.entity.Subject;
import com.grade.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subject")
@CrossOrigin(origins = "*")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    @GetMapping("/list")
    public Result<List<Subject>> getSubjectList() {
        return Result.success(subjectService.getSubjectList());
    }

    @PostMapping("/add")
    public Result<Boolean> addSubject(@RequestBody Subject subject) {
        return Result.success(subjectService.addSubject(subject));
    }

    @PutMapping("/update")
    public Result<Boolean> updateSubject(@RequestBody Subject subject) {
        return Result.success(subjectService.updateSubject(subject));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> deleteSubject(@PathVariable Long id) {
        return Result.success(subjectService.removeById(id));
    }
}
