package com.grade.controller;

import com.grade.common.Result;
import com.grade.service.AnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/analysis")
@CrossOrigin(origins = "*")
public class AnalysisController {

    @Autowired
    private AnalysisService analysisService;

    @GetMapping("/student/{studentId}")
    public Result<Map<String, Object>> getStudentAnalysis(@PathVariable Long studentId) {
        return Result.success(analysisService.getStudentAnalysis(studentId));
    }

    @GetMapping("/class/{classId}")
    public Result<Map<String, Object>> getClassAnalysis(@PathVariable Long classId) {
        return Result.success(analysisService.getClassAnalysis(classId));
    }

    @GetMapping("/grade")
    public Result<Map<String, Object>> getGradeAnalysis() {
        return Result.success(analysisService.getGradeAnalysis());
    }

    @GetMapping("/datascreen")
    public Result<Map<String, Object>> getDataScreen() {
        return Result.success(analysisService.getDataScreen());
    }
}
