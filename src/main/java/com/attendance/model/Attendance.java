package com.attendance.model;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.util.Date;

/**
 * 考勤记录实体类
 * @author 陈晨
 */
@Data
@TableName("attendance")
public class Attendance {
    
    @TableId(type = IdType.AUTO)
    private Integer id;
    
    /** 用户ID */
    private Integer userId;
    
    /** 考勤日期 */
    private Date attendDate;
    
    /** 上班打卡时间 */
    private Date clockInTime;
    
    /** 下班打卡时间 */
    private Date clockOutTime;
    
    /** 状态：0-未打卡 1-正常 2-迟到 3-早退 4-迟到且早退 5-缺勤 */
    private Integer status;
    
    /** 迟到分钟数 */
    private Integer lateMinutes;
    
    /** 早退分钟数 */
    private Integer earlyMinutes;
    
    /** 备注 */
    private String remark;
    
    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
    
    /** 更新时间 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
    
    /** 用户姓名（非数据库字段） */
    @TableField(exist = false)
    private String realName;
    
    /** 部门名称（非数据库字段） */
    @TableField(exist = false)
    private String deptName;
}
