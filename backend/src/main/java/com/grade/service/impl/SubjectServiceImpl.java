package com.grade.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.grade.entity.Subject;
import com.grade.mapper.SubjectMapper;
import com.grade.service.SubjectService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SubjectServiceImpl extends ServiceImpl<SubjectMapper, Subject> implements SubjectService {

    @Override
    public List<Subject> getSubjectList() {
        return this.list();
    }

    @Override
    public boolean addSubject(Subject subject) {
        subject.setCreateTime(LocalDateTime.now());
        subject.setUpdateTime(LocalDateTime.now());
        return this.save(subject);
    }

    @Override
    public boolean updateSubject(Subject subject) {
        subject.setUpdateTime(LocalDateTime.now());
        return this.updateById(subject);
    }
}
