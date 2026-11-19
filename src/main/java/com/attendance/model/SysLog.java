package com.attendance.model;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.util.Date;

/**
 * 系统日志实体类
 * @author 汪增轩
 */
@Data
@TableName("sys_log")
public class SysLog {
    
    @TableId(type = IdType.AUTO)
    private Integer id;
    
    /** 操作用户ID */
    private Integer userId;
    
    /** 用户名 */
    private String username;
    
    /** 操作描述 */
    private String operation;
    
    /** 请求方法 */
    private String method;
    
    /** 请求参数 */
    private String params;
    
    /** IP地址 */
    private String ip;
    
    /** 执行时长(毫秒) */
    private Long time;
    
    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
}
