package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 班级信息表
 */
@Data
@TableName("class_info")
@ApiModel(value = "ClassInfo", description = "班级信息")
public class ClassInfo implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    @ApiModelProperty("班级编号")
    private String classNo;
    
    @ApiModelProperty("班级名称")
    private String className;
    
    @ApiModelProperty("年级")
    private Integer gradeLevel;
    
    @ApiModelProperty("年级名称")
    private String gradeName;
    
    @ApiModelProperty("班主任ID")
    private Long headTeacherId;
    
    @ApiModelProperty("班主任姓名")
    private String headTeacherName;
    
    @ApiModelProperty("教室")
    private String room;
    
    @ApiModelProperty("学生人数")
    private Integer studentCount;
    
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
