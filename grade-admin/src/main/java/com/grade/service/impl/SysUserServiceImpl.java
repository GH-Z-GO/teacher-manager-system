package com.grade.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.entity.SysUser;
import com.grade.mapper.SysUserMapper;
import com.grade.service.SysUserService;
import com.grade.utils.MD5Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SysUserServiceImpl implements SysUserService {
    
    @Autowired
    private SysUserMapper sysUserMapper;
    
    @Override
    public Page<SysUser> getPage(int pageNum, int pageSize, String role) {
        Page<SysUser> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        if (role != null && !role.isEmpty()) {
            wrapper.eq(SysUser::getRole, role);
        }
        wrapper.orderByDesc(SysUser::getCreateTime);
        return sysUserMapper.selectPage(page, wrapper);
    }
    
    @Override
    public SysUser getById(Long id) {
        return sysUserMapper.selectById(id);
    }
    
    @Override
    public void add(SysUser user) {
        // 默认密码123456
        user.setPassword(MD5Utils.encrypt("123456"));
        sysUserMapper.insert(user);
    }
    
    @Override
    public void update(SysUser user) {
        sysUserMapper.updateById(user);
    }
    
    @Override
    public void delete(Long id) {
        sysUserMapper.deleteById(id);
    }
    
    @Override
    public List<SysUser> list() {
        return sysUserMapper.selectList(null);
    }
}
