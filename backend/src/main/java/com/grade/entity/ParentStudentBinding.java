package com.grade.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("parent_student_binding")
public class ParentStudentBinding {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long parentId;
    private Long studentId;
    private String status;
    private Long auditorId;
    private LocalDateTime auditTime;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
