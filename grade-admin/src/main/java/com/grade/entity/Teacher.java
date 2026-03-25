package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 教师表
 */
@Data
@TableName("teacher")
public class Teacher {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /** 工号 */
    private String teacherNo;
    
    private String name;
    
    /** 所教科目的ID */
    private Long subjectId;
    
    /** 职称 */
    private String title;
    
    private String phone;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
