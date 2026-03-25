package com.grade.controller;

import com.grade.common.Result;
import com.grade.entity.ClassInfo;
import com.grade.service.ClassInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/class")
@CrossOrigin(origins = "*")
public class ClassController {

    @Autowired
    private ClassInfoService classInfoService;

    @GetMapping("/list")
    public Result<List<Map<String, Object>>> getClassList() {
        return Result.success(classInfoService.getClassList());
    }

    @PostMapping("/add")
    public Result<Boolean> addClass(@RequestBody ClassInfo classInfo) {
        return Result.success(classInfoService.addClass(classInfo));
    }

    @PutMapping("/update")
    public Result<Boolean> updateClass(@RequestBody ClassInfo classInfo) {
        return Result.success(classInfoService.updateClass(classInfo));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> deleteClass(@PathVariable Long id) {
        return Result.success(classInfoService.removeById(id));
    }
}
