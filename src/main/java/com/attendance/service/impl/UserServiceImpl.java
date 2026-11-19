package com.attendance.service.impl;

import com.attendance.dao.UserMapper;
import com.attendance.model.User;
import com.attendance.service.UserService;
import com.attendance.util.MD5Util;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 用户业务实现类
 * @author 张伟
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    
    @Autowired
    private UserMapper userMapper;
    
    @Override
    public User login(String username, String password) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, username)
               .eq(User::getStatus, 1);
        User user = getOne(wrapper);
        if (user != null && MD5Util.verify(password, user.getPassword())) {
            // 登录成功，清除密码后返回
            user.setPassword(null);
            return user;
        }
        return null;
    }
    
    @Override
    public List<User> listWithDept() {
        return userMapper.selectUserListWithDept();
    }
    
    @Override
    public User getByIdWithDept(Integer id) {
        return userMapper.selectUserWithDept(id);
    }
    
    @Override
    public List<User> listByDeptId(Integer deptId) {
        return userMapper.selectByDeptId(deptId);
    }
    
    @Override
    public boolean addUser(User user) {
        // 检查用户名是否已存在
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, user.getUsername());
        if (count(wrapper) > 0) {
            return false;
        }
        // 密码MD5加密
        user.setPassword(MD5Util.md5(user.getPassword()));
        return save(user);
    }
    
    @Override
    public boolean updateUser(User user) {
        // 不更新密码
        user.setPassword(null);
        return updateById(user);
    }
    
    @Override
    public boolean resetPassword(Integer userId, String newPassword) {
        User user = new User();
        user.setId(userId);
        user.setPassword(MD5Util.md5(newPassword));
        return updateById(user);
    }
    
    @Override
    public boolean changePassword(Integer userId, String oldPassword, String newPassword) {
        User user = getById(userId);
        if (user == null) {
            return false;
        }
        if (!MD5Util.verify(oldPassword, user.getPassword())) {
            return false;
        }
        User update = new User();
        update.setId(userId);
        update.setPassword(MD5Util.md5(newPassword));
        return updateById(update);
    }
}
