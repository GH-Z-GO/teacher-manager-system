package com.grade.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.grade.entity.ClassInfo;
import com.grade.entity.Teacher;
import com.grade.mapper.ClassInfoMapper;
import com.grade.mapper.TeacherMapper;
import com.grade.service.ClassInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ClassInfoServiceImpl extends ServiceImpl<ClassInfoMapper, ClassInfo> implements ClassInfoService {

    @Autowired
    private TeacherMapper teacherMapper;

    @Override
    public List<Map<String, Object>> getClassList() {
        List<ClassInfo> classes = this.list();
        List<Map<String, Object>> result = new ArrayList<>();
        for (ClassInfo classInfo : classes) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", classInfo.getId());
            map.put("className", classInfo.getClassName());
            map.put("grade", classInfo.getGrade());
            map.put("studentCount", classInfo.getStudentCount());
            
            if (classInfo.getTeacherId() != null) {
                Teacher teacher = teacherMapper.selectById(classInfo.getTeacherId());
                if (teacher != null) {
                    map.put("teacherName", teacher.getName());
                    map.put("subject", teacher.getSubject());
                }
            }
            result.add(map);
        }
        return result;
    }

    @Override
    public boolean addClass(ClassInfo classInfo) {
        classInfo.setCreateTime(LocalDateTime.now());
        classInfo.setUpdateTime(LocalDateTime.now());
        return this.save(classInfo);
    }

    @Override
    public boolean updateClass(ClassInfo classInfo) {
        classInfo.setUpdateTime(LocalDateTime.now());
        return this.updateById(classInfo);
    }
}
