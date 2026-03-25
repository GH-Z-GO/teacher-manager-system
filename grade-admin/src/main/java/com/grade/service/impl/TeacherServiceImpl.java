package com.grade.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.entity.Teacher;
import com.grade.mapper.TeacherMapper;
import com.grade.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService {
    
    @Autowired
    private TeacherMapper teacherMapper;
    
    @Override
    public Page<Teacher> getPage(int pageNum, int pageSize, String name) {
        Page<Teacher> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Teacher> wrapper = new LambdaQueryWrapper<>();
        if (name != null && !name.isEmpty()) {
            wrapper.like(Teacher::getName, name);
        }
        wrapper.orderByDesc(Teacher::getCreateTime);
        return teacherMapper.selectPage(page, wrapper);
    }
    
    @Override
    public Teacher getById(Long id) {
        return teacherMapper.selectById(id);
    }
    
    @Override
    public void add(Teacher teacher) {
        teacherMapper.insert(teacher);
    }
    
    @Override
    public void update(Teacher teacher) {
        teacherMapper.updateById(teacher);
    }
    
    @Override
    public void delete(Long id) {
        teacherMapper.deleteById(id);
    }
    
    @Override
    public List<Teacher> list() {
        return teacherMapper.selectList(null);
    }
}
