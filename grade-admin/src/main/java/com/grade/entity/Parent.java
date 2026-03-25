package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 家长表
 */
@Data
@TableName("parent")
public class Parent {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String phone;
    
    private String name;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
