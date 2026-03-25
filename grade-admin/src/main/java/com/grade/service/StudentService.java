package com.grade.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.entity.Student;
import java.util.List;

public interface StudentService {
    Page<Student> getPage(int pageNum, int pageSize, String name, Long classId);
    Student getById(Long id);
    void add(Student student);
    void update(Student student);
    void delete(Long id);
    List<Student> listByClass(Long classId);
}
