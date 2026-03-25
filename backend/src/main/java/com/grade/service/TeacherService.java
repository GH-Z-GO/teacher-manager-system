package com.grade.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.grade.entity.Teacher;

import java.util.List;
import java.util.Map;

public interface TeacherService extends IService<Teacher> {
    List<Map<String, Object>> getTeacherList();
    boolean addTeacher(Teacher teacher);
}
