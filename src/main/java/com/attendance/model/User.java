package com.attendance.model;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.util.Date;

/**
 * 用户实体类
 * @author 陈晨
 */
@Data
@TableName("user")
public class User {
    
    @TableId(type = IdType.AUTO)
    private Integer id;
    
    /** 用户名 */
    private String username;
    
    /** 密码(MD5加密) */
    private String password;
    
    /** 真实姓名 */
    private String realName;
    
    /** 性别：1-男 2-女 */
    private Integer gender;
    
    /** 手机号 */
    private String phone;
    
    /** 邮箱 */
    private String email;
    
    /** 所属部门ID */
    private Integer deptId;
    
    /** 职位 */
    private String position;
    
    /** 角色：1-普通员工 2-部门经理 3-管理员 */
    private Integer role;
    
    /** 头像路径 */
    private String avatar;
    
    /** 入职日期 */
    private Date entryDate;
    
    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
    
    /** 更新时间 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
    
    /** 状态：1-启用 0-禁用 */
    private Integer status;
    
    /** 部门名称（非数据库字段） */
    @TableField(exist = false)
    private String deptName;
}
