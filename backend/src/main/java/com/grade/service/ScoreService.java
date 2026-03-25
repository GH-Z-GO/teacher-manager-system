package com.grade.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.grade.entity.Score;
import java.util.List;
import java.util.Map;

public interface ScoreService extends IService<Score> {
    List<Map<String, Object>> getScoreList(Map<String, Object> params);
    List<Map<String, Object>> getStudentScores(Long studentId);
    boolean addScore(Score score);
    boolean updateScore(Score score);
    boolean deleteScore(Long id);
}
