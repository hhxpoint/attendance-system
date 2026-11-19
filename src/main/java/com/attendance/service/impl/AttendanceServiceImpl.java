package com.attendance.service.impl;

import com.attendance.dao.AttendanceMapper;
import com.attendance.model.Attendance;
import com.attendance.service.AttendanceService;
import com.attendance.util.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

/**
 * 考勤业务实现类
 * @author 张伟
 */
@Service
public class AttendanceServiceImpl extends ServiceImpl<AttendanceMapper, Attendance> implements AttendanceService {

    @Autowired
    private AttendanceMapper attendanceMapper;

    @Override
    public Attendance clockIn(Integer userId) {
        Date now = new Date();
        Date today = DateUtil.parseDate(DateUtil.formatDate(now));

        // 检查今天是否已打卡
        LambdaQueryWrapper<Attendance> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Attendance::getUserId, userId)
               .eq(Attendance::getAttendDate, today);
        Attendance exist = getOne(wrapper);

        if (exist != null && exist.getClockInTime() != null) {
            return exist; // 已经打过上班卡
        }

        int lateMinutes = DateUtil.getLateMinutes(now);
        int status = lateMinutes > 0 ? 2 : 1; // 迟到或正常

        Attendance attendance;
        if (exist != null) {
            attendance = exist;
        } else {
            attendance = new Attendance();
            attendance.setUserId(userId);
            attendance.setAttendDate(today);
        }

        attendance.setClockInTime(now);
        attendance.setStatus(status);
        attendance.setLateMinutes(lateMinutes);

        if (exist != null) {
            updateById(attendance);
        } else {
            save(attendance);
        }

        return attendance;
    }

    @Override
    public Attendance clockOut(Integer userId) {
        Date now = new Date();
        Date today = DateUtil.parseDate(DateUtil.formatDate(now));

        LambdaQueryWrapper<Attendance> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Attendance::getUserId, userId)
               .eq(Attendance::getAttendDate, today);
        Attendance attendance = getOne(wrapper);

        if (attendance == null || attendance.getClockInTime() == null) {
            return null; // 未打上班卡
        }

        int earlyMinutes = DateUtil.getEarlyMinutes(now);
        attendance.setClockOutTime(now);
        attendance.setEarlyMinutes(earlyMinutes);

        // 更新状态
        if (attendance.getStatus() == 2 && earlyMinutes > 0) {
            attendance.setStatus(4); // 迟到且早退
        } else if (earlyMinutes > 0) {
            attendance.setStatus(3); // 早退
        } else if (attendance.getStatus() != 2) {
            attendance.setStatus(1); // 正常
        }

        updateById(attendance);
        return attendance;
    }

    @Override
    public List<Attendance> listAll() {
        return attendanceMapper.selectAttendanceList();
    }

    @Override
    public List<Attendance> listByDateRange(Date startDate, Date endDate) {
        return attendanceMapper.selectByDateRange(startDate, endDate);
    }

    @Override
    public Map<String, Object> getMonthlyStats(Integer userId, Integer year, Integer month) {
        return attendanceMapper.selectMonthlyStats(userId, year, month);
    }

    @Override
    public List<Map<String, Object>> getDeptStats(Date startDate, Date endDate) {
        return attendanceMapper.selectDeptStats(startDate, endDate);
    }

    @Override
    public Attendance getTodayAttendance(Integer userId) {
        Date today = DateUtil.parseDate(DateUtil.formatDate(new Date()));
        LambdaQueryWrapper<Attendance> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Attendance::getUserId, userId)
               .eq(Attendance::getAttendDate, today);
        return getOne(wrapper);
    }

    @Override
    public boolean repairAttendance(Integer userId, Date attendDate, Date clockIn, Date clockOut, String remark) {
        LambdaQueryWrapper<Attendance> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Attendance::getUserId, userId)
               .eq(Attendance::getAttendDate, attendDate);
        Attendance exist = getOne(wrapper);

        Attendance attendance;
        if (exist != null) {
            attendance = exist;
        } else {
            attendance = new Attendance();
            attendance.setUserId(userId);
            attendance.setAttendDate(attendDate);
        }

        attendance.setClockInTime(clockIn);
        attendance.setClockOutTime(clockOut);
        attendance.setRemark(remark);

        // 计算状态
        int lateMin = DateUtil.getLateMinutes(clockIn);
        int earlyMin = DateUtil.getEarlyMinutes(clockOut);
        attendance.setLateMinutes(lateMin);
        attendance.setEarlyMinutes(earlyMin);

        if (lateMin > 0 && earlyMin > 0) {
            attendance.setStatus(4);
        } else if (lateMin > 0) {
            attendance.setStatus(2);
        } else if (earlyMin > 0) {
            attendance.setStatus(3);
        } else {
            attendance.setStatus(1);
        }

        if (exist != null) {
            return updateById(attendance);
        } else {
            return save(attendance);
        }
    }
}

