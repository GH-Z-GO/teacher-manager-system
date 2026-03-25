package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 成绩分析表
 */
@Data
@TableName("score_analysis")
public class ScoreAnalysis {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /** 学生ID或班级ID或考试ID */
    private Long relatedId;
    
    /** 分析类型：student/class/exam */
    private String analysisType;
    
    /** 平均分 */
    private Double avgScore;
    
    /** 及格率 */
    private Double passRate;
    
    /** 优秀率 */
    private Double excellentRate;
    
    /** 分数段分布，JSON格式 */
    private String scoreDistribution;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
