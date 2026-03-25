package com.grade.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.grade.dto.LoginVO;
import com.grade.entity.SysUser;
import com.grade.mapper.SysUserMapper;
import com.grade.service.AuthService;
import com.grade.utils.JwtUtils;
import com.grade.utils.MD5Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    
    @Autowired
    private SysUserMapper sysUserMapper;
    
    @Override
    public LoginVO login(String username, String password, String role) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, username);
        SysUser user = sysUserMapper.selectOne(wrapper);
        
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        if (user.getStatus() == 0) {
            throw new RuntimeException("账号已被禁用");
        }
        
        if (!MD5Utils.verify(password, user.getPassword())) {
            throw new RuntimeException("密码错误");
        }
        
        if (role != null && !role.equals(user.getRole())) {
            throw new RuntimeException("角色不匹配");
        }
        
        String token = JwtUtils.generateToken(user.getId(), user.getUsername(), user.getRole());
        
        return new LoginVO(token, user.getId(), user.getUsername(), user.getRole(), user.getUsername());
    }
}
