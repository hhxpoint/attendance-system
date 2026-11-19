package com.attendance.service;

import com.attendance.model.Department;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 部门业务接口
 * @author 张伟
 */
public interface DepartmentService extends IService<Department> {
    
    /**
     * 获取所有启用的部门列表
     */
    List<Department> listActive();
    
    /**
     * 根据部门编号查询
     */
    Department getByCode(String deptCode);
}
