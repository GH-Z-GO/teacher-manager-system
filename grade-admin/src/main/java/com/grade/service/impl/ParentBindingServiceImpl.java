package com.grade.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.dto.BindingAuditDTO;
import com.grade.entity.Parent;
import com.grade.entity.ParentStudentBinding;
import com.grade.entity.Student;
import com.grade.mapper.ParentMapper;
import com.grade.mapper.ParentStudentBindingMapper;
import com.grade.mapper.StudentMapper;
import com.grade.service.ParentBindingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ParentBindingServiceImpl implements ParentBindingService {
    
    @Autowired
    private ParentStudentBindingMapper bindingMapper;
    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private ParentMapper parentMapper;
    
    @Override
    public void applyBinding(Long parentId, Long studentId) {
        // 检查是否已存在
        LambdaQueryWrapper<ParentStudentBinding> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ParentStudentBinding::getParentId, parentId)
               .eq(ParentStudentBinding::getStudentId, studentId);
        if (bindingMapper.selectCount(wrapper) > 0) {
            throw new RuntimeException("该绑定申请已存在");
        }
        
        ParentStudentBinding binding = new ParentStudentBinding();
        binding.setParentId(parentId);
        binding.setStudentId(studentId);
        binding.setStatus(0); // 待审核
        bindingMapper.insert(binding);
    }
    
    @Override
    public Page<Map<String, Object>> getPendingBindings(int pageNum, int pageSize) {
        Page<ParentStudentBinding> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<ParentStudentBinding> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ParentStudentBinding::getStatus, 0);
        wrapper.orderByDesc(ParentStudentBinding::getCreateTime);
        
        Page<ParentStudentBinding> result = bindingMapper.selectPage(page, wrapper);
        
        Page<Map<String, Object>> mapPage = new Page<>(result.getCurrent(), result.getSize(), result.getTotal());
        List<Map<String, Object>> records = new ArrayList<>();
        for (ParentStudentBinding binding : result.getRecords()) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", binding.getId());
            map.put("parentId", binding.getParentId());
            map.put("studentId", binding.getStudentId());
            map.put("status", binding.getStatus());
            map.put("createTime", binding.getCreateTime());
            
            // 填充家长信息
            Parent parent = parentMapper.selectById(binding.getParentId());
            if (parent != null) {
                map.put("parentName", parent.getName());
                map.put("parentPhone", parent.getPhone());
            }
            
            // 填充学生信息
            Student student = studentMapper.selectById(binding.getStudentId());
            if (student != null) {
                map.put("studentName", student.getName());
                map.put("studentNo", student.getStudentNo());
            }
            
            records.add(map);
        }
        mapPage.setRecords(records);
        return mapPage;
    }
    
    @Override
    @Transactional
    public void audit(BindingAuditDTO dto, Long auditUserId) {
        ParentStudentBinding binding = bindingMapper.selectById(dto.getBindingId());
        if (binding == null) {
            throw new RuntimeException("绑定记录不存在");
        }
        binding.setStatus(dto.getStatus());
        binding.setAuditTime(LocalDateTime.now());
        binding.setAuditUserId(auditUserId);
        bindingMapper.updateById(binding);
        
        // 如果审核通过，更新学生的家长ID
        if (dto.getStatus() == 1) {
            Student student = studentMapper.selectById(binding.getStudentId());
            if (student != null && student.getParentId() == null) {
                student.setParentId(binding.getParentId());
                studentMapper.updateById(student);
            }
        }
    }
    
    @Override
    public Page<Map<String, Object>> getMyBindings(Long parentId, int pageNum, int pageSize) {
        Page<ParentStudentBinding> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<ParentStudentBinding> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ParentStudentBinding::getParentId, parentId);
        wrapper.orderByDesc(ParentStudentBinding::getCreateTime);
        
        Page<ParentStudentBinding> result = bindingMapper.selectPage(page, wrapper);
        
        Page<Map<String, Object>> mapPage = new Page<>(result.getCurrent(), result.getSize(), result.getTotal());
        List<Map<String, Object>> records = new ArrayList<>();
        for (ParentStudentBinding binding : result.getRecords()) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", binding.getId());
            map.put("studentId", binding.getStudentId());
            map.put("status", binding.getStatus());
            map.put("createTime", binding.getCreateTime());
            map.put("auditTime", binding.getAuditTime());
            
            Student student = studentMapper.selectById(binding.getStudentId());
            if (student != null) {
                map.put("studentName", student.getName());
                map.put("studentNo", student.getStudentNo());
            }
            records.add(map);
        }
        mapPage.setRecords(records);
        return mapPage;
    }
}
