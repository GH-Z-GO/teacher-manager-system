package com.grade.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.dto.ScoreInputDTO;
import com.grade.entity.Score;
import com.grade.entity.Student;
import com.grade.mapper.ScoreMapper;
import com.grade.mapper.StudentMapper;
import com.grade.service.ScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ScoreServiceImpl implements ScoreService {
    
    @Autowired
    private ScoreMapper scoreMapper;
    @Autowired
    private StudentMapper studentMapper;
    
    @Override
    @Transactional
    public void inputScore(ScoreInputDTO dto) {
        // 判断是否已存在记录
        LambdaQueryWrapper<Score> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Score::getStudentId, dto.getStudentId())
               .eq(Score::getExamId, dto.getExamId())
               .eq(Score::getSubjectId, dto.getSubjectId());
        Score existing = scoreMapper.selectOne(wrapper);
        
        Score score = new Score();
        score.setStudentId(dto.getStudentId());
        score.setExamId(dto.getExamId());
        score.setSubjectId(dto.getSubjectId());
        score.setScore(dto.getScore());
        // 设置预警：分数低于60分
        score.setIsWarning(dto.getScore() < 60 ? 1 : 0);
        
        if (existing != null) {
            score.setId(existing.getId());
            scoreMapper.updateById(score);
        } else {
            scoreMapper.insert(score);
        }
    }
    
    @Override
    @Transactional
    public void batchInput(List<ScoreInputDTO> scores) {
        for (ScoreInputDTO dto : scores) {
            inputScore(dto);
        }
    }
    
    @Override
    public Page<Map<String, Object>> queryScores(int pageNum, int pageSize, Long examId, Long classId, Long studentId) {
        Page<Score> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Score> wrapper = new LambdaQueryWrapper<>();
        if (examId != null) {
            wrapper.eq(Score::getExamId, examId);
        }
        if (studentId != null) {
            wrapper.eq(Score::getStudentId, studentId);
        }
        wrapper.orderByDesc(Score::getCreateTime);
        
        Page<Score> result = scoreMapper.selectPage(page, wrapper);
        
        // 转换为带学生信息的Map
        Page<Map<String, Object>> mapPage = new Page<>(result.getCurrent(), result.getSize(), result.getTotal());
        List<Map<String, Object>> records = new ArrayList<>();
        for (Score score : result.getRecords()) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", score.getId());
            map.put("studentId", score.getStudentId());
            map.put("examId", score.getExamId());
            map.put("subjectId", score.getSubjectId());
            map.put("score", score.getScore());
            map.put("rank", score.getRank());
            map.put("isWarning", score.getIsWarning());
            map.put("createTime", score.getCreateTime());
            
            // 填充学生信息
            Student student = studentMapper.selectById(score.getStudentId());
            if (student != null) {
                map.put("studentName", student.getName());
                map.put("studentNo", student.getStudentNo());
            }
            
            records.add(map);
        }
        mapPage.setRecords(records);
        return mapPage;
    }
    
    @Override
    public List<Map<String, Object>> getStudentScores(Long studentId) {
        LambdaQueryWrapper<Score> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Score::getStudentId, studentId);
        wrapper.orderByDesc(Score::getCreateTime);
        List<Score> scores = scoreMapper.selectList(wrapper);
        
        List<Map<String, Object>> result = new ArrayList<>();
        for (Score score : scores) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", score.getId());
            map.put("examId", score.getExamId());
            map.put("subjectId", score.getSubjectId());
            map.put("score", score.getScore());
            map.put("rank", score.getRank());
            map.put("isWarning", score.getIsWarning());
            result.add(map);
        }
        return result;
    }
    
    @Override
    public void delete(Long id) {
        scoreMapper.deleteById(id);
    }
}
