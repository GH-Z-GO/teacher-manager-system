package com.grade.dto;

import lombok.Data;

/**
 * 绑定审核DTO
 */
@Data
public class BindingAuditDTO {
    private Long bindingId;
    private Integer status; // 1-通过 2-拒绝
}
