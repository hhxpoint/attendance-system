package com.attendance.service.impl;

import com.attendance.dao.LeaveApplyMapper;
import com.attendance.model.LeaveApply;
import com.attendance.service.LeaveApplyService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;

/**
 * 请假业务实现类
 * @author 张伟
 */
@Service
public class LeaveApplyServiceImpl extends ServiceImpl<LeaveApplyMapper, LeaveApply> implements LeaveApplyService {
    
    @Autowired
    private LeaveApplyMapper leaveApplyMapper;
    
    @Override
    public boolean submitApply(LeaveApply leaveApply) {
        leaveApply.setStatus(0); // 待审批
        return save(leaveApply);
    }
    
    @Override
    public boolean approve(Integer id, Integer approverId, Integer status, String remark) {
        LeaveApply leaveApply = getById(id);
        if (leaveApply == null || leaveApply.getStatus() != 0) {
            return false; // 不存在或已审批
        }
        
        leaveApply.setStatus(status);
        leaveApply.setApproverId(approverId);
        leaveApply.setApproveTime(new Date());
        leaveApply.setApproveRemark(remark);
        
        return updateById(leaveApply);
    }
    
    @Override
    public boolean cancel(Integer id, Integer userId) {
        LeaveApply leaveApply = getById(id);
        if (leaveApply == null || !leaveApply.getUserId().equals(userId)) {
            return false;
        }
        if (leaveApply.getStatus() != 0) {
            return false; // 只有待审批状态才能撤销
        }
        
        leaveApply.setStatus(3); // 已撤销
        return updateById(leaveApply);
    }
    
    @Override
    public List<LeaveApply> listAll() {
        return leaveApplyMapper.selectLeaveList();
    }
    
    @Override
    public List<LeaveApply> listPending() {
        return leaveApplyMapper.selectPendingList();
    }
    
    @Override
    public List<LeaveApply> listByUserId(Integer userId) {
        LambdaQueryWrapper<LeaveApply> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(LeaveApply::getUserId, userId)
               .orderByDesc(LeaveApply::getCreateTime);
        return list(wrapper);
    }
}
