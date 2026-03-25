package com.grade.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.entity.Student;
import com.grade.mapper.StudentMapper;
import com.grade.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    
    @Autowired
    private StudentMapper studentMapper;
    
    @Override
    public Page<Student> getPage(int pageNum, int pageSize, String name, Long classId) {
        Page<Student> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();
        if (name != null && !name.isEmpty()) {
            wrapper.like(Student::getName, name);
        }
        if (classId != null) {
            wrapper.eq(Student::getClassId, classId);
        }
        wrapper.orderByDesc(Student::getCreateTime);
        return studentMapper.selectPage(page, wrapper);
    }
    
    @Override
    public Student getById(Long id) {
        return studentMapper.selectById(id);
    }
    
    @Override
    public void add(Student student) {
        studentMapper.insert(student);
    }
    
    @Override
    public void update(Student student) {
        studentMapper.updateById(student);
    }
    
    @Override
    public void delete(Long id) {
        studentMapper.deleteById(id);
    }
    
    @Override
    public List<Student> listByClass(Long classId) {
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();
        if (classId != null) {
            wrapper.eq(Student::getClassId, classId);
        }
        return studentMapper.selectList(wrapper);
    }
}
