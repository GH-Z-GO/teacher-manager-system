package com.grade.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.entity.SysUser;
import java.util.List;

public interface SysUserService {
    Page<SysUser> getPage(int pageNum, int pageSize, String role);
    SysUser getById(Long id);
    void add(SysUser user);
    void update(SysUser user);
    void delete(Long id);
    List<SysUser> list();
}
