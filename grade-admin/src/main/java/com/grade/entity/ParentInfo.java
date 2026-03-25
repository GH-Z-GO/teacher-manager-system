package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 家长信息表
 */
@Data
@TableName("parent_info")
@ApiModel(value = "ParentInfo", description = "家长信息")
public class ParentInfo implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    @ApiModelProperty("用户ID")
    private Long userId;
    
    @ApiModelProperty("家长姓名")
    private String name;
    
    @ApiModelProperty("手机号")
    private String phone;
    
    @ApiModelProperty("与学生关系")
    private String relation;
    
    @ApiModelProperty("状态 0禁用 1启用")
    private Integer status;
    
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
