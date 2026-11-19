package com.attendance.dao;

import com.attendance.model.Department;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 部门数据访问接口
 * @author 王芳
 */
@Mapper
public interface DepartmentMapper extends BaseMapper<Department> {
}
