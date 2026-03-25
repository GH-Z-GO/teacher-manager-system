package com.grade.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.grade.entity.Teacher;
import com.grade.mapper.TeacherMapper;
import com.grade.service.TeacherService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TeacherServiceImpl extends ServiceImpl<TeacherMapper, Teacher> implements TeacherService {

    @Override
    public List<Map<String, Object>> getTeacherList() {
        List<Teacher> teachers = this.list();
        List<Map<String, Object>> result = new ArrayList<>();
        for (Teacher teacher : teachers) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", teacher.getId());
            map.put("teacherNo", teacher.getTeacherNo());
            map.put("name", teacher.getName());
            map.put("gender", teacher.getGender());
            map.put("phone", teacher.getPhone());
            map.put("email", teacher.getEmail());
            map.put("subject", teacher.getSubject());
            result.add(map);
        }
        return result;
    }

    @Override
    public boolean addTeacher(Teacher teacher) {
        teacher.setCreateTime(LocalDateTime.now());
        teacher.setUpdateTime(LocalDateTime.now());
        return this.save(teacher);
    }
}
