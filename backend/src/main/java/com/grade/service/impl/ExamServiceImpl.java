package com.grade.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.grade.entity.ClassInfo;
import com.grade.entity.Exam;
import com.grade.entity.Subject;
import com.grade.mapper.ClassInfoMapper;
import com.grade.mapper.ExamMapper;
import com.grade.mapper.SubjectMapper;
import com.grade.service.ExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExamServiceImpl extends ServiceImpl<ExamMapper, Exam> implements ExamService {

    @Autowired
    private SubjectMapper subjectMapper;
    
    @Autowired
    private ClassInfoMapper classInfoMapper;

    @Override
    public List<Map<String, Object>> getExamList() {
        List<Exam> exams = this.list();
        List<Map<String, Object>> result = new ArrayList<>();
        for (Exam exam : exams) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", exam.getId());
            map.put("examName", exam.getExamName());
            map.put("examDate", exam.getExamDate());
            map.put("totalScore", exam.getTotalScore());
            map.put("remark", exam.getRemark());
            
            if (exam.getSubjectId() != null) {
                Subject subject = subjectMapper.selectById(exam.getSubjectId());
                if (subject != null) {
                    map.put("subjectName", subject.getSubjectName());
                }
            }
            
            if (exam.getClassId() != null) {
                ClassInfo classInfo = classInfoMapper.selectById(exam.getClassId());
                if (classInfo != null) {
                    map.put("className", classInfo.getClassName());
                }
            }
            result.add(map);
        }
        return result;
    }

    @Override
    public boolean addExam(Exam exam) {
        exam.setCreateTime(LocalDateTime.now());
        exam.setUpdateTime(LocalDateTime.now());
        return this.save(exam);
    }
}
