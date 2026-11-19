package com.attendance.service;

import com.attendance.model.Attendance;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 考勤业务接口
 * @author 张伟
 */
public interface AttendanceService extends IService<Attendance> {
    
    /**
     * 上班打卡
     * @param userId 用户ID
     * @return 考勤记录
     */
    Attendance clockIn(Integer userId);
    
    /**
     * 下班打卡
     * @param userId 用户ID
     * @return 考勤记录
     */
    Attendance clockOut(Integer userId);
    
    /**
     * 查询考勤列表（含用户信息）
     */
    List<Attendance> listAll();
    
    /**
     * 按日期范围查询
     */
    List<Attendance> listByDateRange(Date startDate, Date endDate);
    
    /**
     * 查询用户当月考勤统计
     */
    Map<String, Object> getMonthlyStats(Integer userId, Integer year, Integer month);
    
    /**
     * 查询部门考勤统计
     */
    List<Map<String, Object>> getDeptStats(Date startDate, Date endDate);
    
    /**
     * 获取用户今日考勤
     */
    Attendance getTodayAttendance(Integer userId);
    
    /**
     * 管理员补卡
     */
    boolean repairAttendance(Integer userId, Date attendDate, Date clockIn, Date clockOut, String remark);
}
