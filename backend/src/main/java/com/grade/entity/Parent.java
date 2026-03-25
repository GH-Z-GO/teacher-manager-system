package com.grade.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("parent")
public class Parent {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String phone;
    private String relation;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
