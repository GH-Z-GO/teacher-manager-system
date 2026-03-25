package com.grade.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.grade.entity.ParentStudentBinding;
import com.grade.entity.Student;
import com.grade.mapper.ParentStudentBindingMapper;
import com.grade.mapper.StudentMapper;
import com.grade.service.ParentBindingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ParentBindingServiceImpl extends ServiceImpl<ParentStudentBindingMapper, ParentStudentBinding> 
    implements ParentBindingService {

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public List<Map<String, Object>> getBindingList() {
        List<ParentStudentBinding> bindings = this.list();
        List<Map<String, Object>> result = new ArrayList<>();
        for (ParentStudentBinding binding : bindings) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", binding.getId());
            map.put("parentId", binding.getParentId());
            map.put("studentId", binding.getStudentId());
            map.put("status", binding.getStatus());
            map.put("auditTime", binding.getAuditTime());
            map.put("remark", binding.getRemark());
            
            Student student = studentMapper.selectById(binding.getStudentId());
            if (student != null) {
                map.put("studentName", student.getName());
                map.put("studentNo", student.getStudentNo());
            }
            result.add(map);
        }
        return result;
    }

    @Override
    public List<Map<String, Object>> getStudentBindings(Long studentId) {
        QueryWrapper<ParentStudentBinding> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("student_id", studentId);
        queryWrapper.eq("status", "approved");
        List<ParentStudentBinding> bindings = this.list(queryWrapper);
        List<Map<String, Object>> result = new ArrayList<>();
        for (ParentStudentBinding binding : bindings) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", binding.getId());
            map.put("studentId", binding.getStudentId());
            result.add(map);
        }
        return result;
    }

    @Override
    public boolean applyBinding(Long parentId, Long studentId) {
        ParentStudentBinding binding = new ParentStudentBinding();
        binding.setParentId(parentId);
        binding.setStudentId(studentId);
        binding.setStatus("pending");
        binding.setCreateTime(LocalDateTime.now());
        binding.setUpdateTime(LocalDateTime.now());
        return this.save(binding);
    }

    @Override
    public boolean auditBinding(Long bindingId, String status, Long auditorId) {
        ParentStudentBinding binding = this.getById(bindingId);
        if (binding != null) {
            binding.setStatus(status);
            binding.setAuditorId(auditorId);
            binding.setAuditTime(LocalDateTime.now());
            binding.setUpdateTime(LocalDateTime.now());
            return this.updateById(binding);
        }
        return false;
    }
}
