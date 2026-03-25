package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 教师信息表
 */
@Data
@TableName("teacher_info")
@ApiModel(value = "TeacherInfo", description = "教师信息")
public class TeacherInfo implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    @ApiModelProperty("工号")
    private String teacherNo;
    
    @ApiModelProperty("用户ID")
    private Long userId;
    
    @ApiModelProperty("姓名")
    private String name;
    
    @ApiModelProperty("性别")
    private String gender;
    
    @ApiModelProperty("出生日期")
    private java.time.LocalDate birthDate;
    
    @ApiModelProperty("科目ID")
    private Long subjectId;
    
    @ApiModelProperty("科目名称")
    private String subjectName;
    
    @ApiModelProperty("职称")
    private String title;
    
    @ApiModelProperty("联系电话")
    private String phone;
    
    @ApiModelProperty("邮箱")
    private String email;
    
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
