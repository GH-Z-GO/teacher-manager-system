package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 成绩表
 */
@Data
@TableName("score")
public class Score {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /** 学生ID */
    private Long studentId;
    
    /** 考试ID */
    private Long examId;
    
    /** 科目ID */
    private Long subjectId;
    
    /** 分数 */
    private Double score;
    
    /** 排名 */
    private Integer rank;
    
    /** 是否预警：0-否 1-是（分数低于60分） */
    private Integer isWarning;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
