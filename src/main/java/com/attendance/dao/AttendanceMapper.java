package com.attendance.dao;

import com.attendance.model.Attendance;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 考勤记录数据访问接口
 * @author  王芳
 */
@Mapper
public interface AttendanceMapper extends BaseMapper<Attendance> {
    
    /**
     * 查询考勤列表（包含用户姓名和部门）
     */
    @Select("SELECT a.*, u.real_name, d.dept_name FROM attendance a " +
            "LEFT JOIN user u ON a.user_id = u.id " +
            "LEFT JOIN department d ON u.dept_id = d.id " +
            "ORDER BY a.attend_date DESC, a.create_time DESC")
    List<Attendance> selectAttendanceList();
    
    /**
     * 按日期范围查询考勤
     */
    @Select("SELECT a.*, u.real_name, d.dept_name FROM attendance a " +
            "LEFT JOIN user u ON a.user_id = u.id " +
            "LEFT JOIN department d ON u.dept_id = d.id " +
            "WHERE a.attend_date BETWEEN #{startDate} AND #{endDate} " +
            "ORDER BY a.attend_date DESC")
    List<Attendance> selectByDateRange(@Param("startDate") Date startDate, @Param("endDate") Date endDate);
    
    /**
     * 查询用户当月考勤统计
     */
    @Select("SELECT " +
            "COUNT(*) AS totalDays, " +
            "SUM(CASE WHEN a.status = 1 THEN 1 ELSE 0 END) AS normalDays, " +
            "SUM(CASE WHEN a.status IN (2, 4) THEN 1 ELSE 0 END) AS lateDays, " +
            "SUM(CASE WHEN a.status IN (3, 4) THEN 1 ELSE 0 END) AS earlyDays, " +
            "SUM(CASE WHEN a.status = 5 THEN 1 ELSE 0 END) AS absentDays " +
            "FROM attendance a WHERE a.user_id = #{userId} " +
            "AND YEAR(a.attend_date) = #{year} AND MONTH(a.attend_date) = #{month}")
    Map<String, Object> selectMonthlyStats(@Param("userId") Integer userId, 
                                            @Param("year") Integer year, 
                                            @Param("month") Integer month);
    
    /**
     * 查询部门考勤统计
     */
    @Select("SELECT d.dept_name, " +
            "COUNT(*) AS totalRecords, " +
            "SUM(CASE WHEN a.status = 1 THEN 1 ELSE 0 END) AS normalCount, " +
            "SUM(CASE WHEN a.status IN (2, 4) THEN 1 ELSE 0 END) AS lateCount " +
            "FROM attendance a " +
            "LEFT JOIN user u ON a.user_id = u.id " +
            "LEFT JOIN department d ON u.dept_id = d.id " +
            "WHERE a.attend_date BETWEEN #{startDate} AND #{endDate} " +
            "GROUP BY d.id, d.dept_name")
    List<Map<String, Object>> selectDeptStats(@Param("startDate") Date startDate, @Param("endDate") Date endDate);
}
