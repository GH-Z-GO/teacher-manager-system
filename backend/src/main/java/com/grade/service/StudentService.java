package com.grade.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.grade.entity.Student;

import java.util.List;
import java.util.Map;

public interface StudentService extends IService<Student> {
    List<Map<String, Object>> getStudentList();
    Map<String, Object> getStudentDetail(Long id);
}
