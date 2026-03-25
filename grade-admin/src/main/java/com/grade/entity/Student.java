package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 学生表
 */
@Data
@TableName("student")
public class Student {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /** 学号 */
    private String studentNo;
    
    private String name;
    
    /** 所属班级ID */
    private Long classId;
    
    /** 性别 */
    private String gender;
    
    /** 出生日期 */
    private LocalDate birthDate;
    
    private String phone;
    
    /** 关联家长ID */
    private Long parentId;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
