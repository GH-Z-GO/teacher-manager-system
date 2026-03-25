package com.grade.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.common.R;
import com.grade.dto.BindingAuditDTO;
import com.grade.service.ParentBindingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/binding")
public class ParentBindingController {
    
    @Autowired
    private ParentBindingService parentBindingService;
    
    @PostMapping("/apply")
    public R<String> apply(@RequestParam Long studentId, @RequestParam Long parentId) {
        parentBindingService.applyBinding(parentId, studentId);
        return R.success("申请已提交，请等待审核");
    }
    
    @GetMapping("/pending")
    public R<Page<Map<String, Object>>> getPendingBindings(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        return R.success(parentBindingService.getPendingBindings(pageNum, pageSize));
    }
    
    @PostMapping("/audit")
    public R<String> audit(@RequestBody BindingAuditDTO dto, Authentication authentication) {
        Long auditUserId = (Long) authentication.getPrincipal();
        parentBindingService.audit(dto, auditUserId);
        return R.success("审核完成");
    }
    
    @GetMapping("/my")
    public R<Page<Map<String, Object>>> getMyBindings(
            @RequestParam Long parentId,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        return R.success(parentBindingService.getMyBindings(parentId, pageNum, pageSize));
    }
}
