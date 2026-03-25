package com.grade.controller;

import com.grade.common.Result;
import com.grade.entity.ParentStudentBinding;
import com.grade.service.ParentBindingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/parent")
@CrossOrigin(origins = "*")
public class ParentController {

    @Autowired
    private ParentBindingService parentBindingService;

    @GetMapping("/binding/list")
    public Result<List<Map<String, Object>>> getBindingList() {
        return Result.success(parentBindingService.getBindingList());
    }

    @GetMapping("/binding/student/{studentId}")
    public Result<List<Map<String, Object>>> getStudentBindings(@PathVariable Long studentId) {
        return Result.success(parentBindingService.getStudentBindings(studentId));
    }

    @PostMapping("/binding/apply")
    public Result<Boolean> applyBinding(@RequestParam Long parentId, @RequestParam Long studentId) {
        return Result.success(parentBindingService.applyBinding(parentId, studentId));
    }

    @PostMapping("/binding/audit")
    public Result<Boolean> auditBinding(@RequestParam Long bindingId, 
                                        @RequestParam String status,
                                        @RequestParam Long auditorId) {
        return Result.success(parentBindingService.auditBinding(bindingId, status, auditorId));
    }
}
