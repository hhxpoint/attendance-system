package com.attendance.service;

import com.attendance.model.LeaveApply;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 请假业务接口
 * @author 张伟
 */
public interface LeaveApplyService extends IService<LeaveApply> {
    
    /**
     * 提交请假申请
     */
    boolean submitApply(LeaveApply leaveApply);
    
    /**
     * 审批请假
     * @param id 请假ID
     * @param approverId 审批人ID
     * @param status 审批结果：1-通过 2-驳回
     * @param remark 审批备注
     */
    boolean approve(Integer id, Integer approverId, Integer status, String remark);
    
    /**
     * 撤销请假
     */
    boolean cancel(Integer id, Integer userId);
    
    /**
     * 查询请假列表（含用户信息）
     */
    List<LeaveApply> listAll();
    
    /**
     * 查询待审批列表
     */
    List<LeaveApply> listPending();
    
    /**
     * 查询用户的请假记录
     */
    List<LeaveApply> listByUserId(Integer userId);
}
