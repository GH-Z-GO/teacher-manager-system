package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 成绩分析缓存表
 */
@Data
@TableName("grade_analysis")
@ApiModel(value = "GradeAnalysis", description = "成绩分析")
public class GradeAnalysis implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    @ApiModelProperty("分析类型 1个人 2班级 3年级")
    private Integer analysisType;
    
    @ApiModelProperty("学生ID/班级ID/0(年级)")
    private Long targetId;
    
    @ApiModelProperty("考试ID")
    private Long examId;
    
    @ApiModelProperty("科目ID")
    private Long subjectId;
    
    @ApiModelProperty("平均分")
    private BigDecimal avgScore;
    
    @ApiModelProperty("最高分")
    private Integer maxScore;
    
    @ApiModelProperty("最低分")
    private Integer minScore;
    
    @ApiModelProperty("标准差")
    private BigDecimal stdDev;
    
    @ApiModelProperty("及格率")
    private BigDecimal passRate;
    
    @ApiModelProperty("优秀率")
    private BigDecimal excellentRate;
    
    @ApiModelProperty("良好率")
    private BigDecimal goodRate;
    
    @ApiModelProperty("分数段分布 JSON")
    private String scoreDistribution;
    
    @ApiModelProperty("创建时间")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    @ApiModelProperty("更新时间")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
