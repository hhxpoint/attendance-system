package com.attendance.dao;

import com.attendance.model.SysLog;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 系统日志数据访问接口
 * @author  王芳
 */
@Mapper
public interface SysLogMapper extends BaseMapper<SysLog> {
}
