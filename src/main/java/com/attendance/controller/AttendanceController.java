package com.attendance.controller;

import com.attendance.model.Attendance;
import com.attendance.model.User;
import com.attendance.service.AttendanceService;
import com.attendance.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 考勤管理控制器
 * @author 李强
 */
@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    // ===================== 新增：解决404的根接口 =====================
    @GetMapping
    public Result<String> index() {
        return Result.success("考勤系统接口启动成功！可用接口：/clockIn /clockOut /today /list /myList");
    }

    /**
     * 上班打卡
     */
    @PostMapping("/clockIn")
    public Result<Attendance> clockIn(HttpServletRequest request) {
        // 临时注释登录校验，测试用
        // User user = getCurrentUser(request);
        // if (user == null) {
        //     return Result.unauthorized();
        // }
        // 固定用用户ID=1测试
        Attendance attendance = attendanceService.clockIn(1);
        if (attendance.getLateMinutes() > 0) {
            return Result.success("打卡成功（迟到" + attendance.getLateMinutes() + "分钟）", attendance);
        }
        return Result.success("上班打卡成功", attendance);
    }

    /**
     * 下班打卡
     */
    @PostMapping("/clockOut")
    public Result<Attendance> clockOut(HttpServletRequest request) {
        // 临时注释登录校验
        // User user = getCurrentUser(request);
        // if (user == null) {
        //     return Result.unauthorized();
        // }
        Attendance attendance = attendanceService.clockOut(1);
        if (attendance == null) {
            return Result.error("请先打上班卡");
        }
        if (attendance.getEarlyMinutes() > 0) {
            return Result.success("打卡成功（早退" + attendance.getEarlyMinutes() + "分钟）", attendance);
        }
        return Result.success("下班打卡成功", attendance);
    }

    /**
     * 获取今日考勤状态
     */
    @GetMapping("/today")
    public Result<Attendance> getToday(HttpServletRequest request) {
        // 临时注释登录校验
        // User user = getCurrentUser(request);
        // if (user == null) {
        //     return Result.unauthorized();
        // }
        Attendance attendance = attendanceService.getTodayAttendance(1);
        return Result.success(attendance);
    }

    /**
     * 查询考勤记录列表
     */
    @GetMapping("/list")
    public Result<List<Attendance>> list(
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate) {
        List<Attendance> list;
        if (startDate != null && endDate != null) {
            list = attendanceService.listByDateRange(startDate, endDate);
        } else {
            list = attendanceService.listAll();
        }
        return Result.success(list, (long) list.size());
    }

    /**
     * 查询个人考勤记录
     */
    @GetMapping("/myList")
    public Result<List<Attendance>> myList(HttpServletRequest request,
                                           @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
                                           @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate) {
        // 临时注释登录校验
        // User user = getCurrentUser(request);
        // if (user == null) {
        //     return Result.unauthorized();
        // }
        List<Attendance> list = attendanceService.listAll();
        // 过滤当前用户的记录
        list.removeIf(a -> !a.getUserId().equals(1));
        return Result.success(list, (long) list.size());
    }

    /**
     * 查询月度考勤统计
     */
    @GetMapping("/monthlyStats")
    public Result<Map<String, Object>> monthlyStats(
            @RequestParam Integer userId,
            @RequestParam Integer year,
            @RequestParam Integer month) {
        Map<String, Object> stats = attendanceService.getMonthlyStats(userId, year, month);
        return Result.success(stats);
    }

    /**
     * 查询部门考勤统计
     */
    @GetMapping("/deptStats")
    public Result<List<Map<String, Object>>> deptStats(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate) {
        List<Map<String, Object>> stats = attendanceService.getDeptStats(startDate, endDate);
        return Result.success(stats);
    }

    /**
     * 管理员补卡
     */
    @PostMapping("/repair")
    public Result<String> repair(@RequestParam Integer userId,
                                 @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date attendDate,
                                 @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date clockIn,
                                 @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date clockOut,
                                 @RequestParam(required = false) String remark) {
        if (attendanceService.repairAttendance(userId, attendDate, clockIn, clockOut, remark)) {
            return Result.success("补卡成功");
        }
        return Result.error("补卡失败");
    }

    /**
     * 从Session获取当前登录用户
     */
    private User getCurrentUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) return null;
        return (User) session.getAttribute("currentUser");
    }
}