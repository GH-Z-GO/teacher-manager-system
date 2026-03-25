package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 系统菜单表
 */
@Data
@TableName("sys_menu")
public class SysMenu {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String menuName;
    
    private String path;
    
    private String component;
    
    private String permission;
    
    /** 父菜单ID */
    private Long parentId;
    
    /** 排序号 */
    private Integer orderNum;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
