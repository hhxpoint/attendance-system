package com.attendance.controller;

import com.attendance.model.SysLog;
import com.attendance.service.SysLogService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.attendance.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 系统日志控制器
 * @author 李强
 */
@RestController
@RequestMapping("/log")
public class SysLogController {
    
    @Autowired
    private SysLogService sysLogService;
    
    /**
     * 分页查询日志
     */
    @GetMapping("/list")
    public Result<?> list(@RequestParam(defaultValue = "1") Integer page,
                          @RequestParam(defaultValue = "20") Integer size) {
        Page<SysLog> pageParam = new Page<>(page, size);
        LambdaQueryWrapper<SysLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(SysLog::getCreateTime);
        Page<SysLog> result = sysLogService.page(pageParam, wrapper);
        return Result.success(result.getRecords(), result.getTotal());
    }
}
