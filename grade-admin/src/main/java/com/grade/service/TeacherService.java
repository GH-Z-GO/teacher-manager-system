package com.grade.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.entity.Teacher;
import java.util.List;

public interface TeacherService {
    Page<Teacher> getPage(int pageNum, int pageSize, String name);
    Teacher getById(Long id);
    void add(Teacher teacher);
    void update(Teacher teacher);
    void delete(Long id);
    List<Teacher> list();
}
