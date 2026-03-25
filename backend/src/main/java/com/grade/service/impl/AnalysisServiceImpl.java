package com.grade.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.grade.entity.*;
import com.grade.mapper.*;
import com.grade.service.AnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AnalysisServiceImpl implements AnalysisService {

    @Autowired
    private ScoreMapper scoreMapper;
    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private ClassInfoMapper classInfoMapper;
    @Autowired
    private SubjectMapper subjectMapper;
    @Autowired
    private ExamMapper examMapper;

    @Override
    public Map<String, Object> getStudentAnalysis(Long studentId) {
        Map<String, Object> result = new HashMap<>();
        
        QueryWrapper<Score> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("student_id", studentId);
        List<Score> scores = scoreMapper.selectList(queryWrapper);
        
        if (scores.isEmpty()) {
            result.put("totalExams", 0);
            result.put("averageScore", 0);
            result.put("scores", new ArrayList<>());
            return result;
        }
        
        BigDecimal total = BigDecimal.ZERO;
        List<Map<String, Object>> scoreList = new ArrayList<>();
        
        for (Score score : scores) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", score.getId());
            map.put("score", score.getScore());
            map.put("rank", score.getRank());
            
            Subject subject = subjectMapper.selectById(score.getSubjectId());
            if (subject != null) {
                map.put("subjectName", subject.getSubjectName());
            }
            
            Exam exam = examMapper.selectById(score.getExamId());
            if (exam != null) {
                map.put("examName", exam.getExamName());
                map.put("examDate", exam.getExamDate());
            }
            
            scoreList.add(map);
            total = total.add(score.getScore());
        }
        
        BigDecimal average = total.divide(BigDecimal.valueOf(scores.size()), 2, RoundingMode.HALF_UP);
        
        result.put("totalExams", scores.size());
        result.put("averageScore", average);
        result.put("maxScore", scores.stream().map(Score::getScore).max(BigDecimal::compareTo).orElse(BigDecimal.ZERO));
        result.put("minScore", scores.stream().map(Score::getScore).min(BigDecimal::compareTo).orElse(BigDecimal.ZERO));
        result.put("scores", scoreList);
        
        return result;
    }

    @Override
    public Map<String, Object> getClassAnalysis(Long classId) {
        Map<String, Object> result = new HashMap<>();
        
        QueryWrapper<Score> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("class_id", classId);
        List<Score> scores = scoreMapper.selectList(queryWrapper);
        
        if (scores.isEmpty()) {
            result.put("studentCount", 0);
            result.put("averageScore", 0);
            result.put("subjectAnalysis", new ArrayList<>());
            return result;
        }
        
        QueryWrapper<Student> studentQuery = new QueryWrapper<>();
        studentQuery.eq("class_id", classId);
        int studentCount = studentMapper.selectCount(studentQuery).intValue();
        
        BigDecimal total = scores.stream().map(Score::getScore).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal average = total.divide(BigDecimal.valueOf(scores.size()), 2, RoundingMode.HALF_UP);
        
        // 按科目分析
        Map<Long, List<Score>> bySubject = scores.stream().collect(Collectors.groupingBy(Score::getSubjectId));
        List<Map<String, Object>> subjectAnalysis = new ArrayList<>();
        
        for (Map.Entry<Long, List<Score>> entry : bySubject.entrySet()) {
            Map<String, Object> subjectMap = new HashMap<>();
            Subject subject = subjectMapper.selectById(entry.getKey());
            if (subject != null) {
                subjectMap.put("subjectName", subject.getSubjectName());
            }
            
            List<BigDecimal> subjectScores = entry.getValue().stream().map(Score::getScore).collect(Collectors.toList());
            BigDecimal subjectAvg = subjectScores.stream().reduce(BigDecimal.ZERO, BigDecimal::add)
                    .divide(BigDecimal.valueOf(subjectScores.size()), 2, RoundingMode.HALF_UP);
            
            subjectMap.put("average", subjectAvg);
            subjectMap.put("max", Collections.max(subjectScores));
            subjectMap.put("min", Collections.min(subjectScores));
            subjectAnalysis.add(subjectMap);
        }
        
        result.put("studentCount", studentCount);
        result.put("averageScore", average);
        result.put("subjectAnalysis", subjectAnalysis);
        
        return result;
    }

    @Override
    public Map<String, Object> getGradeAnalysis() {
        Map<String, Object> result = new HashMap<>();
        
        List<Score> allScores = scoreMapper.selectList(new QueryWrapper<>());
        List<ClassInfo> classes = classInfoMapper.selectList(new QueryWrapper<>());
        List<Subject> subjects = subjectMapper.selectList(new QueryWrapper<>());
        
        if (allScores.isEmpty()) {
            result.put("totalStudents", 0);
            result.put("averageScore", 0);
            result.put("passRate", 0);
            return result;
        }
        
        BigDecimal total = allScores.stream().map(Score::getScore).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal average = total.divide(BigDecimal.valueOf(allScores.size()), 2, RoundingMode.HALF_UP);
        
        long passCount = allScores.stream().filter(s -> s.getScore().compareTo(BigDecimal.valueOf(60)) >= 0).count();
        double passRate = (double) passCount / allScores.size() * 100;
        
        result.put("totalStudents", studentMapper.selectCount(new QueryWrapper<>()).intValue());
        result.put("totalClasses", classes.size());
        result.put("totalSubjects", subjects.size());
        result.put("averageScore", average);
        result.put("passRate", Math.round(passRate * 100) / 100.0);
        
        return result;
    }

    @Override
    public Map<String, Object> getDataScreen() {
        Map<String, Object> result = new HashMap<>();
        
        // 基本统计
        int totalStudents = studentMapper.selectCount(new QueryWrapper<>()).intValue();
        int totalClasses = classInfoMapper.selectCount(new QueryWrapper<>()).intValue();
        int totalSubjects = subjectMapper.selectCount(new QueryWrapper<>()).intValue();
        int totalExams = examMapper.selectCount(new QueryWrapper<>()).intValue();
        
        result.put("totalStudents", totalStudents);
        result.put("totalClasses", totalClasses);
        result.put("totalSubjects", totalSubjects);
        result.put("totalExams", totalExams);
        
        // 成绩分布
        List<Score> allScores = scoreMapper.selectList(new QueryWrapper<>());
        Map<String, Long> scoreDistribution = new LinkedHashMap<>();
        scoreDistribution.put("优秀(90-100)", allScores.stream().filter(s -> s.getScore().compareTo(BigDecimal.valueOf(90)) >= 0).count());
        scoreDistribution.put("良好(80-89)", allScores.stream().filter(s -> s.getScore().compareTo(BigDecimal.valueOf(80)) >= 0 && s.getScore().compareTo(BigDecimal.valueOf(90)) < 0).count());
        scoreDistribution.put("中等(70-79)", allScores.stream().filter(s -> s.getScore().compareTo(BigDecimal.valueOf(70)) >= 0 && s.getScore().compareTo(BigDecimal.valueOf(80)) < 0).count());
        scoreDistribution.put("及格(60-69)", allScores.stream().filter(s -> s.getScore().compareTo(BigDecimal.valueOf(60)) >= 0 && s.getScore().compareTo(BigDecimal.valueOf(70)) < 0).count());
        scoreDistribution.put("不及格(<60)", allScores.stream().filter(s -> s.getScore().compareTo(BigDecimal.valueOf(60)) < 0).count());
        
        result.put("scoreDistribution", scoreDistribution);
        
        // 各科目平均分
        Map<Long, List<Score>> bySubject = allScores.stream().collect(Collectors.groupingBy(Score::getSubjectId));
        List<Map<String, Object>> subjectAvgList = new ArrayList<>();
        
        for (Map.Entry<Long, List<Score>> entry : bySubject.entrySet()) {
            Map<String, Object> map = new HashMap<>();
            Subject subject = subjectMapper.selectById(entry.getKey());
            if (subject != null) {
                map.put("subjectName", subject.getSubjectName());
            }
            BigDecimal avg = entry.getValue().stream().map(Score::getScore)
                    .reduce(BigDecimal.ZERO, BigDecimal::add)
                    .divide(BigDecimal.valueOf(entry.getValue().size()), 2, RoundingMode.HALF_UP);
            map.put("average", avg);
            subjectAvgList.add(map);
        }
        
        result.put("subjectAverages", subjectAvgList);
        
        return result;
    }
}
