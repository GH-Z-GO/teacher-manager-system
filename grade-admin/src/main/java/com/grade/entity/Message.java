package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 消息表
 */
@Data
@TableName("message")
public class Message {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /** 接收者ID */
    private Long receiverId;
    
    /** 接收者类型：teacher/student/parent */
    private String receiverType;
    
    private String title;
    
    private String content;
    
    /** 是否已读：0-未读 1-已读 */
    private Integer isRead;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
