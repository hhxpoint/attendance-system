package com.attendance.dao;

import com.attendance.model.LeaveApply;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
 * 请假申请数据访问接口
 * @author  王芳
 */
@Mapper
public interface LeaveApplyMapper extends BaseMapper<LeaveApply> {
    
    /**
     * 查询请假列表（包含申请人和审批人信息）
     */
    @Select("SELECT l.*, u.real_name, d.dept_name, " +
            "(SELECT u2.real_name FROM user u2 WHERE u2.id = l.approver_id) AS approver_name " +
            "FROM leave_apply l " +
            "LEFT JOIN user u ON l.user_id = u.id " +
            "LEFT JOIN department d ON u.dept_id = d.id " +
            "ORDER BY l.create_time DESC")
    List<LeaveApply> selectLeaveList();
    
    /**
     * 查询待审批的请假申请
     */
    @Select("SELECT l.*, u.real_name, d.dept_name " +
            "FROM leave_apply l " +
            "LEFT JOIN user u ON l.user_id = u.id " +
            "LEFT JOIN department d ON u.dept_id = d.id " +
            "WHERE l.status = 0 " +
            "ORDER BY l.create_time ASC")
    List<LeaveApply> selectPendingList();
}
