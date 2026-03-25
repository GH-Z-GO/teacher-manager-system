package com.grade.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.grade.common.R;
import com.grade.entity.SysUser;
import com.grade.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class SysUserController {
    
    @Autowired
    private SysUserService sysUserService;
    
    @GetMapping("/page")
    public R<Page<SysUser>> getPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String role) {
        return R.success(sysUserService.getPage(pageNum, pageSize, role));
    }
    
    @GetMapping("/{id}")
    public R<SysUser> getById(@PathVariable Long id) {
        return R.success(sysUserService.getById(id));
    }
    
    @PostMapping
    public R<String> add(@RequestBody SysUser user) {
        sysUserService.add(user);
        return R.success("添加成功");
    }
    
    @PutMapping
    public R<String> update(@RequestBody SysUser user) {
        sysUserService.update(user);
        return R.success("更新成功");
    }
    
    @DeleteMapping("/{id}")
    public R<String> delete(@PathVariable Long id) {
        sysUserService.delete(id);
        return R.success("删除成功");
    }
    
    @GetMapping("/list")
    public R<List<SysUser>> list() {
        return R.success(sysUserService.list());
    }
}
