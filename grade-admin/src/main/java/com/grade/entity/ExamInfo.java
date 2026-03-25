package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 考试信息表
 */
@Data
@TableName("exam_info")
@ApiModel(value = "ExamInfo", description = "考试信息")
public class ExamInfo implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    @ApiModelProperty("考试名称")
    private String examName;
    
    @ApiModelProperty("考试类型 1期中 2期末 3月考 4模拟考")
    private Integer examType;
    
    @ApiModelProperty("考试年份")
    private Integer examYear;
    
    @ApiModelProperty("考试学期 1上学期 2下学期")
    private Integer semester;
    
    @ApiModelProperty("考试开始时间")
    private java.time.LocalDateTime startTime;
    
    @ApiModelProperty("考试结束时间")
    private java.time.LocalDateTime endTime;
    
    @ApiModelProperty("总分")
    private Integer totalScore;
    
    @ApiModelProperty("及格线")
    private Integer passScore;
    
    @ApiModelProperty("状态 0未开始 1进行中 2已结束 3已发布")
    private Integer status;
    
    @ApiModelProperty("备注")
    private String remark;
    
    @ApiModelProperty("创建时间")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    @ApiModelProperty("更新时间")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    
    @ApiModelProperty("是否删除 0否 1是")
    @TableLogic
    private Integer deleted;
}
