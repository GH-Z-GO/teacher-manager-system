package com.grade.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.grade.entity.Subject;
import java.util.List;

public interface SubjectService extends IService<Subject> {
    List<Subject> getSubjectList();
    boolean addSubject(Subject subject);
    boolean updateSubject(Subject subject);
}
