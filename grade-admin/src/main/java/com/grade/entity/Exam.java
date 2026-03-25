package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 考试表
 */
@Data
@TableName("exam")
public class Exam {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String examName;
    
    /** 考试类型：期中/期末/月考 */
    private String examType;
    
    /** 考试日期 */
    private LocalDate examDate;
    
    /** 总分 */
    private Double totalScore;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
