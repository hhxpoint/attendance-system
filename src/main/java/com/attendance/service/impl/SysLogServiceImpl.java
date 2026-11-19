package com.attendance.service.impl;

import com.attendance.dao.SysLogMapper;
import com.attendance.model.SysLog;
import com.attendance.service.SysLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 系统日志业务实现类
 * @author 张伟
 */
@Service
public class SysLogServiceImpl extends ServiceImpl<SysLogMapper, SysLog> implements SysLogService {
    
    @Override
    public void saveLog(Integer userId, String username, String operation, 
                        String method, String params, String ip, Long time) {
        SysLog log = new SysLog();
        log.setUserId(userId);
        log.setUsername(username);
        log.setOperation(operation);
        log.setMethod(method);
        log.setParams(params);
        log.setIp(ip);
        log.setTime(time);
        save(log);
    }
}
