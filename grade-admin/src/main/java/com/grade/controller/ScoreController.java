package com.grade.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.common.R;
import com.grade.dto.ScoreInputDTO;
import com.grade.service.ScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/score")
public class ScoreController {
    
    @Autowired
    private ScoreService scoreService;
    
    @PostMapping("/input")
    public R<String> inputScore(@RequestBody ScoreInputDTO dto) {
        scoreService.inputScore(dto);
        return R.success("录入成功");
    }
    
    @PostMapping("/batchInput")
    public R<String> batchInput(@RequestBody List<ScoreInputDTO> scores) {
        scoreService.batchInput(scores);
        return R.success("批量录入成功");
    }
    
    @GetMapping("/page")
    public R<Page<Map<String, Object>>> queryScores(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) Long examId,
            @RequestParam(required = false) Long classId,
            @RequestParam(required = false) Long studentId) {
        return R.success(scoreService.queryScores(pageNum, pageSize, examId, classId, studentId));
    }
    
    @GetMapping("/student/{studentId}")
    public R<List<Map<String, Object>>> getStudentScores(@PathVariable Long studentId) {
        return R.success(scoreService.getStudentScores(studentId));
    }
    
    @DeleteMapping("/{id}")
    public R<String> delete(@PathVariable Long id) {
        scoreService.delete(id);
        return R.success("删除成功");
    }
}
