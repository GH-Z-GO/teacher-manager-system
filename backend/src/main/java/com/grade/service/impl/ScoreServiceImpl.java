package com.grade.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.grade.entity.*;
import com.grade.mapper.*;
import com.grade.service.ScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class ScoreServiceImpl extends ServiceImpl<ScoreMapper, Score> implements ScoreService {

    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private ExamMapper examMapper;
    @Autowired
    private SubjectMapper subjectMapper;
    @Autowired
    private ClassInfoMapper classInfoMapper;

    @Override
    public List<Map<String, Object>> getScoreList(Map<String, Object> params) {
        QueryWrapper<Score> queryWrapper = new QueryWrapper<>();
        
        if (params != null) {
            if (params.get("studentId") != null) {
                queryWrapper.eq("student_id", params.get("studentId"));
            }
            if (params.get("examId") != null) {
                queryWrapper.eq("exam_id", params.get("examId"));
            }
            if (params.get("classId") != null) {
                queryWrapper.eq("class_id", params.get("classId"));
            }
        }
        
        List<Score> scores = this.list(queryWrapper);
        List<Map<String, Object>> result = new ArrayList<>();
        
        for (Score score : scores) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", score.getId());
            map.put("score", score.getScore());
            map.put("rank", score.getRank());
            map.put("remark", score.getRemark());
            
            if (score.getStudentId() != null) {
                Student student = studentMapper.selectById(score.getStudentId());
                if (student != null) {
                    map.put("studentName", student.getName());
                    map.put("studentNo", student.getStudentNo());
                }
            }
            
            if (score.getExamId() != null) {
                Exam exam = examMapper.selectById(score.getExamId());
                if (exam != null) {
                    map.put("examName", exam.getExamName());
                    map.put("examDate", exam.getExamDate());
                }
            }
            
            if (score.getSubjectId() != null) {
                Subject subject = subjectMapper.selectById(score.getSubjectId());
                if (subject != null) {
                    map.put("subjectName", subject.getSubjectName());
                }
            }
            
            if (score.getClassId() != null) {
                ClassInfo classInfo = classInfoMapper.selectById(score.getClassId());
                if (classInfo != null) {
                    map.put("className", classInfo.getClassName());
                }
            }
            
            result.add(map);
        }
        return result;
    }

    @Override
    public List<Map<String, Object>> getStudentScores(Long studentId) {
        return getScoreList(Map.of("studentId", studentId));
    }

    @Override
    public boolean addScore(Score score) {
        score.setCreateTime(LocalDateTime.now());
        score.setUpdateTime(LocalDateTime.now());
        return this.save(score);
    }

    @Override
    public boolean updateScore(Score score) {
        score.setUpdateTime(LocalDateTime.now());
        return this.updateById(score);
    }

    @Override
    public boolean deleteScore(Long id) {
        return this.removeById(id);
    }
}
