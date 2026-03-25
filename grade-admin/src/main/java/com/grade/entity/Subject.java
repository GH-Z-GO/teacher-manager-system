package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 科目表
 */
@Data
@TableName("subject")
public class Subject {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String name;
    
    /** 学分 */
    private Double credit;
    
    /** 考核方式 */
    private String type;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
