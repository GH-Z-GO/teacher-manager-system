package com.grade.dto;

import lombok.Data;

/**
 * 登录DTO
 */
@Data
public class LoginDTO {
    private String username;
    private String password;
    private String role;
}
