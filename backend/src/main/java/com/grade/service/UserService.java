package com.grade.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.grade.entity.SysUser;

public interface UserService extends IService<SysUser> {
    SysUser login(String username, String password);
    SysUser register(String username, String password, String name, String role, String phone, String email);
}
