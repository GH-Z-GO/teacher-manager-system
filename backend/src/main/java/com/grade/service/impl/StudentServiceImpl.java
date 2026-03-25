package com.grade.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.grade.entity.ClassInfo;
import com.grade.entity.Student;
import com.grade.mapper.ClassInfoMapper;
import com.grade.mapper.StudentMapper;
import com.grade.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class StudentServiceImpl extends ServiceImpl<StudentMapper, Student> implements StudentService {

    @Autowired
    private ClassInfoMapper classInfoMapper;

    @Override
    public List<Map<String, Object>> getStudentList() {
        List<Student> students = this.list();
        List<Map<String, Object>> result = new ArrayList<>();
        for (Student student : students) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", student.getId());
            map.put("studentNo", student.getStudentNo());
            map.put("name", student.getName());
            map.put("gender", student.getGender());
            map.put("phone", student.getPhone());
            map.put("birthDate", student.getBirthDate());
            map.put("email", student.getEmail());
            
            if (student.getClassId() != null) {
                ClassInfo classInfo = classInfoMapper.selectById(student.getClassId());
                if (classInfo != null) {
                    map.put("className", classInfo.getClassName());
                    map.put("grade", classInfo.getGrade());
                }
            }
            result.add(map);
        }
        return result;
    }

    @Override
    public Map<String, Object> getStudentDetail(Long id) {
        Student student = this.getById(id);
        if (student == null) {
            return null;
        }
        Map<String, Object> map = new HashMap<>();
        map.put("id", student.getId());
        map.put("studentNo", student.getStudentNo());
        map.put("name", student.getName());
        map.put("classId", student.getClassId());
        map.put("gender", student.getGender());
        map.put("birthDate", student.getBirthDate());
        map.put("phone", student.getPhone());
        map.put("email", student.getEmail());
        return map;
    }
}
