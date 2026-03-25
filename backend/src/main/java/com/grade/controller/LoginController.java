package com.grade.controller;

import com.grade.common.Result;
import com.grade.dto.LoginDTO;
import com.grade.dto.RegisterDTO;
import com.grade.entity.SysUser;
import com.grade.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class LoginController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result<SysUser> login(@RequestBody LoginDTO dto) {
        SysUser user = userService.login(dto.getUsername(), dto.getPassword());
        if (user != null) {
            return Result.success(user);
        }
        return Result.error("用户名或密码错误");
    }

    @PostMapping("/register")
    public Result<SysUser> register(@RequestBody RegisterDTO dto) {
        try {
            SysUser user = userService.register(
                dto.getUsername(),
                dto.getPassword(),
                dto.getName(),
                dto.getRole(),
                dto.getPhone(),
                dto.getEmail()
            );
            return Result.success(user);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/user/info")
    public Result<SysUser> getUserInfo(@RequestParam Long userId) {
        SysUser user = userService.getById(userId);
        if (user != null) {
            user.setPassword(null);
            return Result.success(user);
        }
        return Result.error("用户不存在");
    }
}
