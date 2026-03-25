package com.grade.controller;

import com.grade.common.Result;
import com.grade.entity.Score;
import com.grade.service.ScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/score")
@CrossOrigin(origins = "*")
public class ScoreController {

    @Autowired
    private ScoreService scoreService;

    @GetMapping("/list")
    public Result<List<Map<String, Object>>> getScoreList(@RequestParam(required = false) Long studentId,
                                                           @RequestParam(required = false) Long examId,
                                                           @RequestParam(required = false) Long classId) {
        Map<String, Object> params = Map.of(
            "studentId", studentId != null ? studentId : "",
            "examId", examId != null ? examId : "",
            "classId", classId != null ? classId : ""
        );
        return Result.success(scoreService.getScoreList(params));
    }

    @GetMapping("/student/{studentId}")
    public Result<List<Map<String, Object>>> getStudentScores(@PathVariable Long studentId) {
        return Result.success(scoreService.getStudentScores(studentId));
    }

    @PostMapping("/add")
    public Result<Boolean> addScore(@RequestBody Score score) {
        return Result.success(scoreService.addScore(score));
    }

    @PutMapping("/update")
    public Result<Boolean> updateScore(@RequestBody Score score) {
        return Result.success(scoreService.updateScore(score));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> deleteScore(@PathVariable Long id) {
        return Result.success(scoreService.deleteScore(id));
    }
}
