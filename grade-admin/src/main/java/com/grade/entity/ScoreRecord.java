package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 成绩记录表
 */
@Data
@TableName("score_record")
@ApiModel(value = "ScoreRecord", description = "成绩记录")
public class ScoreRecord implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    @ApiModelProperty("学生ID")
    private Long studentId;
    
    @ApiModelProperty("学号")
    private String studentNo;
    
    @ApiModelProperty("学生姓名")
    private String studentName;
    
    @ApiModelProperty("班级ID")
    private Long classId;
    
    @ApiModelProperty("班级名称")
    private String className;
    
    @ApiModelProperty("考试ID")
    private Long examId;
    
    @ApiModelProperty("考试名称")
    private String examName;
    
    @ApiModelProperty("科目ID")
    private Long subjectId;
    
    @ApiModelProperty("科目名称")
    private String subjectName;
    
    @ApiModelProperty("成绩")
    private Integer score;
    
    @ApiModelProperty("是否及格 0不及格 1及格")
    private Integer isPass;
    
    @ApiModelProperty("是否预警 0否 1是")
    private Integer isWarning;
    
    @ApiModelProperty("成绩状态 0待审核 1已确认 2已发布")
    private Integer status;
    
    @ApiModelProperty("录入教师ID")
    private Long teacherId;
    
    @ApiModelProperty("录入教师姓名")
    private String teacherName;
    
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
