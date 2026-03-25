package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 科目信息表
 */
@Data
@TableName("subject_info")
@ApiModel(value = "SubjectInfo", description = "科目信息")
public class SubjectInfo implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    @ApiModelProperty("科目编码")
    private String subjectCode;
    
    @ApiModelProperty("科目名称")
    private String subjectName;
    
    @ApiModelProperty("学分")
    private BigDecimal credit;
    
    @ApiModelProperty("考核方式 1考试 2考查")
    private Integer examType;
    
    @ApiModelProperty("及格线")
    private Integer passScore;
    
    @ApiModelProperty("满分")
    private Integer totalScore;
    
    @ApiModelProperty("排序")
    private Integer sort;
    
    @ApiModelProperty("状态 0禁用 1启用")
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
