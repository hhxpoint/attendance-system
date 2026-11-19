package com.attendance;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 职工考勤管理系统 - 启动类
 * @author 张伟
 */
@SpringBootApplication
@MapperScan("com.attendance.dao")
public class AttendanceApplication {
    public static void main(String[] args) {
        SpringApplication.run(AttendanceApplication.class, args);
        System.out.println("====================================");
        System.out.println("  职工考勤管理系统启动成功！");
        System.out.println("  访问地址: http://localhost:8081/attendance");
        System.out.println("====================================");
    }
}
