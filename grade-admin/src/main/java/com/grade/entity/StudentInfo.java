package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * 学生信息表
 */
@Data
@TableName("student_info")
@ApiModel(value = "StudentInfo", description = "学生信息")
public class StudentInfo implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    @ApiModelProperty("学号")
    private String studentNo;
    
    @ApiModelProperty("用户ID")
    private Long userId;
    
    @ApiModelProperty("姓名")
    private String name;
    
    @ApiModelProperty("性别")
    private String gender;
    
    @ApiModelProperty("出生日期")
    private LocalDate birthDate;
    
    @ApiModelProperty("班级ID")
    private Long classId;
    
    @ApiModelProperty("班级名称")
    private String className;
    
    @ApiModelProperty("家长联系电话")
    private String parentPhone;
    
    @ApiModelProperty("家庭地址")
    private String address;
    
    @ApiModelProperty("入学年份")
    private Integer enrollmentYear;
    
    @ApiModelProperty("状态 0禁用 1启用")
    private Integer status;
    
    @ApiModelProperty("备注")
    private String remark;
    
    @ApiModelProperty("创建时间")
    @TableField(fill = FieldFill.INSERT)
    private java.time.LocalDateTime createTime;
    
    @ApiModelProperty("更新时间")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private java.time.LocalDateTime updateTime;
    
    @ApiModelProperty("是否删除 0否 1是")
    @TableLogic
    private Integer deleted;
}
