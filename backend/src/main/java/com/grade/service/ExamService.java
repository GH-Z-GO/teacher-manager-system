package com.grade.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.grade.entity.Exam;
import java.util.List;
import java.util.Map;

public interface ExamService extends IService<Exam> {
    List<Map<String, Object>> getExamList();
    boolean addExam(Exam exam);
}
