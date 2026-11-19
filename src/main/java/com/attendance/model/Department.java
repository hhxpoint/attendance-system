package com.attendance.model;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.util.Date;

/**
 * 部门实体类
 * @author 陈晨
 */
@Data
@TableName("department")
public class Department {
    
    @TableId(type = IdType.AUTO)
    private Integer id;
    
    /** 部门名称 */
    private String deptName;
    
    /** 部门编号 */
    private String deptCode;
    
    /** 部门负责人 */
    private String manager;
    
    /** 联系电话 */
    private String phone;
    
    /** 部门描述 */
    private String description;
    
    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
    
    /** 更新时间 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
    
    /** 状态：1-启用 0-禁用 */
    private Integer status;
}
