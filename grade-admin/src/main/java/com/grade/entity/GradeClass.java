package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 班级表
 */
@Data
@TableName("grade_class")
public class GradeClass {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /** 班级名称 */
    private String className;
    
    /** 年级 */
    private String grade;
    
    /** 班主任ID */
    private Long teacherId;
    
    /** 学生人数 */
    private Integer studentCount;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
