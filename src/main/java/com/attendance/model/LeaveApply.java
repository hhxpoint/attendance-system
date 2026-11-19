package com.attendance.model;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.util.Date;
import java.math.BigDecimal;

/**
 * 请假申请实体类
 * @author 陈晨
 */
@Data
@TableName("leave_apply")
public class LeaveApply {
    
    @TableId(type = IdType.AUTO)
    private Integer id;
    
    /** 申请人ID */
    private Integer userId;
    
    /** 请假类型：1-事假 2-病假 3-年假 4-婚假 5-产假 6-其他 */
    private Integer leaveType;
    
    /** 开始时间 */
    private Date startTime;
    
    /** 结束时间 */
    private Date endTime;
    
    /** 请假天数 */
    private BigDecimal days;
    
    /** 请假原因 */
    private String reason;
    
    /** 状态：0-待审批 1-已通过 2-已驳回 3-已撤销 */
    private Integer status;
    
    /** 审批人ID */
    private Integer approverId;
    
    /** 审批时间 */
    private Date approveTime;
    
    /** 审批备注 */
    private String approveRemark;
    
    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
    
    /** 更新时间 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
    
    /** 申请人姓名（非数据库字段） */
    @TableField(exist = false)
    private String realName;
    
    /** 部门名称（非数据库字段） */
    @TableField(exist = false)
    private String deptName;
    
    /** 审批人姓名（非数据库字段） */
    @TableField(exist = false)
    private String approverName;
    
    /**
     * 获取请假类型文本
     */
    public String getLeaveTypeText() {
        switch (leaveType) {
            case 1: return "事假";
            case 2: return "病假";
            case 3: return "年假";
            case 4: return "婚假";
            case 5: return "产假";
            case 6: return "其他";
            default: return "未知";
        }
    }
    
    /**
     * 获取状态文本
     */
    public String getStatusText() {
        switch (status) {
            case 0: return "待审批";
            case 1: return "已通过";
            case 2: return "已驳回";
            case 3: return "已撤销";
            default: return "未知";
        }
    }
}
