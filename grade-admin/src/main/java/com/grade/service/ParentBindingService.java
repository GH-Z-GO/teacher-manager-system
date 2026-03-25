package com.grade.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.dto.BindingAuditDTO;
import com.grade.entity.ParentStudentBinding;
import java.util.Map;

public interface ParentBindingService {
    void applyBinding(Long parentId, Long studentId);
    Page<Map<String, Object>> getPendingBindings(int pageNum, int pageSize);
    void audit(BindingAuditDTO dto, Long auditUserId);
    Page<Map<String, Object>> getMyBindings(Long parentId, int pageNum, int pageSize);
}
