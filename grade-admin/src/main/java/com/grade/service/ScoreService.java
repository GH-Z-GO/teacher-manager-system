package com.grade.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.dto.ScoreInputDTO;
import com.grade.entity.Score;
import java.util.List;
import java.util.Map;

public interface ScoreService {
    void inputScore(ScoreInputDTO dto);
    void batchInput(List<ScoreInputDTO> scores);
    Page<Map<String, Object>> queryScores(int pageNum, int pageSize, Long examId, Long classId, Long studentId);
    List<Map<String, Object>> getStudentScores(Long studentId);
    void delete(Long id);
}
