package com.attendance.service;

import com.attendance.model.SysLog;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 系统日志业务接口
 * @author 张伟
 */
public interface SysLogService extends IService<SysLog> {
    
    /**
     * 记录操作日志
     */
    void saveLog(Integer userId, String username, String operation, String method, String params, String ip, Long time);
}
