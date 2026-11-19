package com.attendance.service;

import com.attendance.model.User;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 用户业务接口
 * @author 张伟
 */
public interface UserService extends IService<User> {
    
    /**
     * 用户登录
     * @param username 用户名
     * @param password 密码（明文）
     * @return 登录成功返回用户对象，失败返回null
     */
    User login(String username, String password);
    
    /**
     * 查询用户列表（含部门信息）
     */
    List<User> listWithDept();
    
    /**
     * 根据ID查询用户（含部门信息）
     */
    User getByIdWithDept(Integer id);
    
    /**
     * 根据部门ID查询用户列表
     */
    List<User> listByDeptId(Integer deptId);
    
    /**
     * 新增用户（密码自动MD5加密）
     */
    boolean addUser(User user);
    
    /**
     * 修改用户信息
     */
    boolean updateUser(User user);
    
    /**
     * 重置用户密码
     */
    boolean resetPassword(Integer userId, String newPassword);
    
    /**
     * 修改密码
     */
    boolean changePassword(Integer userId, String oldPassword, String newPassword);
}
