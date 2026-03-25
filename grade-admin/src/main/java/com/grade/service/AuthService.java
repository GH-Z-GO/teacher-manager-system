package com.grade.service;

import com.grade.dto.LoginVO;

public interface AuthService {
    LoginVO login(String username, String password, String role);
}
