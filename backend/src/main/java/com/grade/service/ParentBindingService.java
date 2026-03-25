package com.grade.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.grade.entity.ParentStudentBinding;
import java.util.List;
import java.util.Map;

public interface ParentBindingService extends IService<ParentStudentBinding> {
    List<Map<String, Object>> getBindingList();
    List<Map<String, Object>> getStudentBindings(Long studentId);
    boolean applyBinding(Long parentId, Long studentId);
    boolean auditBinding(Long bindingId, String status, Long auditorId);
}
