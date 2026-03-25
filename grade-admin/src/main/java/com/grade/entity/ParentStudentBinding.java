package com.grade.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 家长-学生绑定关系表
 */
@Data
@TableName("parent_student_binding")
public class ParentStudentBinding {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /** 家长ID */
    private Long parentId;
    
    /** 学生ID */
    private Long studentId;
    
    /** 审核状态：0-待审核 1-已通过 2-已拒绝 */
    private Integer status;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    /** 审核时间 */
    private LocalDateTime auditTime;
    
    /** 审核人ID */
    private Long auditUserId;
}
