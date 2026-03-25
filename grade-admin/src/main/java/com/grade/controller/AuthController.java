package com.grade.controller;

import com.grade.common.R;
import com.grade.dto.LoginDTO;
import com.grade.dto.LoginVO;
import com.grade.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    @PostMapping("/login")
    public R<LoginVO> login(@RequestBody LoginDTO dto) {
        LoginVO vo = authService.login(dto.getUsername(), dto.getPassword(), dto.getRole());
        return R.success(vo);
    }
    
    @GetMapping("/logout")
    public R<String> logout() {
        return R.success("退出成功");
    }
}
