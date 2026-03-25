package com.grade.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.grade.common.R;
import com.grade.entity.*;
import com.grade.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/analysis")
public class AnalysisController {
    
    @Autowired
    private ScoreMapper scoreMapper;
    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private GradeClassMapper gradeClassMapper;
    @Autowired
    private ExamMapper examMapper;
    @Autowired
    private SubjectMapper subjectMapper;
    
    /**
     * 学生个人成绩分析
     */
    @GetMapping("/student/{studentId}")
    public R<Map<String, Object>> studentAnalysis(@PathVariable Long studentId) {
        Map<String, Object> result = new HashMap<>();
        
        // 获取学生信息
        Student student = studentMapper.selectById(studentId);
        result.put("student", student);
        
        // 获取该学生所有成绩
        LambdaQueryWrapper<Score> scoreWrapper = new LambdaQueryWrapper<>();
        scoreWrapper.eq(Score::getStudentId, studentId);
        List<Score> scores = scoreMapper.selectList(scoreWrapper);
        
        if (scores.isEmpty()) {
            result.put("avgScore", 0);
            result.put("totalExams", 0);
            result.put("passRate", 0);
            result.put("excellentRate", 0);
            result.put("warningCount", 0);
            result.put("scoreList", new ArrayList<>());
            return R.success(result);
        }
        
        // 计算平均分
        double totalScore = scores.stream().mapToDouble(Score::getScore).sum();
        double avgScore = totalScore / scores.size();
        result.put("avgScore", Math.round(avgScore * 100) / 100.0);
        result.put("totalExams", scores.size());
        
        // 计算及格率(>=60)
        long passCount = scores.stream().filter(s -> s.getScore() >= 60).count();
        double passRate = (double) passCount / scores.size() * 100;
        result.put("passRate", Math.round(passRate * 100) / 100.0);
        
        // 计算优秀率(>=90)
        long excellentCount = scores.stream().filter(s -> s.getScore() >= 90).count();
        double excellentRate = (double) excellentCount / scores.size() * 100;
        result.put("excellentRate", Math.round(excellentRate * 100) / 100.0);
        
        // 预警次数
        long warningCount = scores.stream().filter(s -> s.getIsWarning() == 1).count();
        result.put("warningCount", warningCount);
        
        // 成绩列表(带考试信息)
        List<Map<String, Object>> scoreList = new ArrayList<>();
        for (Score score : scores) {
            Map<String, Object> item = new HashMap<>();
            item.put("id", score.getId());
            item.put("score", score.getScore());
            item.put("isWarning", score.getIsWarning());
            
            Exam exam = examMapper.selectById(score.getExamId());
            if (exam != null) {
                item.put("examName", exam.getExamName());
                item.put("examType", exam.getExamType());
            }
            
            Subject subject = subjectMapper.selectById(score.getSubjectId());
            if (subject != null) {
                item.put("subjectName", subject.getName());
            }
            
            scoreList.add(item);
        }
        result.put("scoreList", scoreList);
        
        // 分数段分布
        Map<String, Long> distribution = new LinkedHashMap<>();
        distribution.put("0-59", scores.stream().filter(s -> s.getScore() < 60).count());
        distribution.put("60-69", scores.stream().filter(s -> s.getScore() >= 60 && s.getScore() < 70).count());
        distribution.put("70-79", scores.stream().filter(s -> s.getScore() >= 70 && s.getScore() < 80).count());
        distribution.put("80-89", scores.stream().filter(s -> s.getScore() >= 80 && s.getScore() < 90).count());
        distribution.put("90-100", scores.stream().filter(s -> s.getScore() >= 90).count());
        result.put("scoreDistribution", distribution);
        
        return R.success(result);
    }
    
    /**
     * 班级成绩分析
     */
    @GetMapping("/class/{classId}")
    public R<Map<String, Object>> classAnalysis(@PathVariable Long classId) {
        Map<String, Object> result = new HashMap<>();
        
        // 获取班级信息
        GradeClass gradeClass = gradeClassMapper.selectById(classId);
        result.put("class", gradeClass);
        
        // 获取班级所有学生
        LambdaQueryWrapper<Student> studentWrapper = new LambdaQueryWrapper<>();
        studentWrapper.eq(Student::getClassId, classId);
        List<Student> students = studentMapper.selectList(studentWrapper);
        result.put("studentCount", students.size());
        
        if (students.isEmpty()) {
            result.put("avgScore", 0);
            result.put("passRate", 0);
            result.put("excellentRate", 0);
            return R.success(result);
        }
        
        // 获取该班级所有学生的所有成绩
        List<Long> studentIds = new ArrayList<>();
        for (Student s : students) studentIds.add(s.getId());
        
        LambdaQueryWrapper<Score> scoreWrapper = new LambdaQueryWrapper<>();
        scoreWrapper.in(Score::getStudentId, studentIds);
        List<Score> allScores = scoreMapper.selectList(scoreWrapper);
        
        if (allScores.isEmpty()) {
            result.put("avgScore", 0);
            result.put("passRate", 0);
            result.put("excellentRate", 0);
            return R.success(result);
        }
        
        // 平均分
        double avgScore = allScores.stream().mapToDouble(Score::getScore).average().orElse(0);
        result.put("avgScore", Math.round(avgScore * 100) / 100.0);
        
        // 及格率
        long passCount = allScores.stream().filter(s -> s.getScore() >= 60).count();
        double passRate = (double) passCount / allScores.size() * 100;
        result.put("passRate", Math.round(passRate * 100) / 100.0);
        
        // 优秀率
        long excellentCount = allScores.stream().filter(s -> s.getScore() >= 90).count();
        double excellentRate = (double) excellentCount / allScores.size() * 100;
        result.put("excellentRate", Math.round(excellentRate * 100) / 100.0);
        
        // 各科目平均分
        List<Subject> subjects = subjectMapper.selectList(null);
        List<Map<String, Object>> subjectStats = new ArrayList<>();
        for (Subject subject : subjects) {
            Map<String, Object> stat = new HashMap<>();
            stat.put("subjectName", subject.getName());
            double subjectAvg = allScores.stream()
                .filter(s -> s.getSubjectId().equals(subject.getId()))
                .mapToDouble(Score::getScore)
                .average().orElse(0);
            stat.put("avgScore", Math.round(subjectAvg * 100) / 100.0);
            subjectStats.add(stat);
        }
        result.put("subjectStats", subjectStats);
        
        // 分数段分布
        Map<String, Long> distribution = new LinkedHashMap<>();
        distribution.put("不及格", allScores.stream().filter(s -> s.getScore() < 60).count());
        distribution.put("及格", allScores.stream().filter(s -> s.getScore() >= 60 && s.getScore() < 70).count());
        distribution.put("中等", allScores.stream().filter(s -> s.getScore() >= 70 && s.getScore() < 80).count());
        distribution.put("良好", allScores.stream().filter(s -> s.getScore() >= 80 && s.getScore() < 90).count());
        distribution.put("优秀", allScores.stream().filter(s -> s.getScore() >= 90).count());
        result.put("scoreDistribution", distribution);
        
        return R.success(result);
    }
    
    /**
     * 数据驾驶舱 - 全局统计
     */
    @GetMapping("/dashboard")
    public R<Map<String, Object>> dashboard() {
        Map<String, Object> result = new HashMap<>();
        
        // 学生总数
        Long studentCount = studentMapper.selectCount(null);
        result.put("studentCount", studentCount);
        
        // 班级总数
        Long classCount = gradeClassMapper.selectCount(null);
        result.put("classCount", classCount);
        
        // 考试总数
        Long examCount = examMapper.selectCount(null);
        result.put("examCount", examCount);
        
        // 成绩总数
        Long scoreCount = scoreMapper.selectCount(null);
        result.put("scoreCount", scoreCount);
        
        // 全局平均分
        List<Score> allScores = scoreMapper.selectList(null);
        if (!allScores.isEmpty()) {
            double avgScore = allScores.stream().mapToDouble(Score::getScore).average().orElse(0);
            result.put("avgScore", Math.round(avgScore * 100) / 100.0);
            
            long passCount = allScores.stream().filter(s -> s.getScore() >= 60).count();
            result.put("passRate", Math.round((double) passCount / allScores.size() * 100 * 100) / 100.0);
            
            long excellentCount = allScores.stream().filter(s -> s.getScore() >= 90).count();
            result.put("excellentRate", Math.round((double) excellentCount / allScores.size() * 100 * 100) / 100.0);
        } else {
            result.put("avgScore", 0);
            result.put("passRate", 0);
            result.put("excellentRate", 0);
        }
        
        // 预警数量
        LambdaQueryWrapper<Score> warningWrapper = new LambdaQueryWrapper<>();
        warningWrapper.eq(Score::getIsWarning, 1);
        Long warningCount = scoreMapper.selectCount(warningWrapper);
        result.put("warningCount", warningCount);
        
        // 各班级平均分
        List<GradeClass> classes = gradeClassMapper.selectList(null);
        List<Map<String, Object>> classStats = new ArrayList<>();
        for (GradeClass gc : classes) {
            Map<String, Object> classStat = new HashMap<>();
            classStat.put("className", gc.getClassName());
            
            LambdaQueryWrapper<Student> sw = new LambdaQueryWrapper<>();
            sw.eq(Student::getClassId, gc.getId());
            List<Student> classStudents = studentMapper.selectList(sw);
            
            if (!classStudents.isEmpty()) {
                List<Long> ids = new ArrayList<>();
                classStudents.forEach(s -> ids.add(s.getId()));
                
                LambdaQueryWrapper<Score> cw = new LambdaQueryWrapper<>();
                cw.in(Score::getStudentId, ids);
                List<Score> classScores = scoreMapper.selectList(cw);
                
                if (!classScores.isEmpty()) {
                    double classAvg = classScores.stream().mapToDouble(Score::getScore).average().orElse(0);
                    classStat.put("avgScore", Math.round(classAvg * 100) / 100.0);
                    classStat.put("studentCount", classStudents.size());
                }
            }
            classStats.add(classStat);
        }
        result.put("classStats", classStats);
        
        return R.success(result);
    }
}
