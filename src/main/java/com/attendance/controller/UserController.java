package com.attendance.controller;

import com.attendance.model.User;
import com.attendance.service.UserService;
import com.attendance.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * 用户与登录控制器
 * @author 汪增轩（登录模块）/ 李强（用户管理模块）
 */
@RestController
@RequestMapping("/user")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Result<User> login(@RequestParam String username, 
                              @RequestParam String password,
                              HttpServletRequest request) {
        User user = userService.login(username, password);
        if (user == null) {
            return Result.error("用户名或密码错误");
        }
        // 将用户信息存入Session
        HttpSession session = request.getSession();
        session.setAttribute("currentUser", user);
        session.setMaxInactiveInterval(30 * 60); // 30分钟过期
        return Result.success("登录成功", user);
    }
    
    /**
     * 用户登出
     */
    @PostMapping("/logout")
    public Result<String> logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return Result.success("登出成功");
    }
    
    /**
     * 获取当前登录用户信息
     */
    @GetMapping("/current")
    public Result<User> getCurrentUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return Result.unauthorized();
        }
        User user = (User) session.getAttribute("currentUser");
        if (user == null) {
            return Result.unauthorized();
        }
        return Result.success(user);
    }
    
    /**
     * 查询用户列表
     */
    @GetMapping("/list")
    public Result<?> list(@RequestParam(required = false) Integer deptId,
                          @RequestParam(required = false) String keyword) {
        if (deptId != null) {
            return Result.success(userService.listByDeptId(deptId));
        }
        return Result.success(userService.listWithDept());
    }
    
    /**
     * 根据ID查询用户
     */
    @GetMapping("/{id}")
    public Result<User> getById(@PathVariable Integer id) {
        User user = userService.getByIdWithDept(id);
        if (user == null) {
            return Result.error("用户不存在");
        }
        return Result.success(user);
    }
    
    /**
     * 新增用户
     */
    @PostMapping("/add")
    public Result<String> add(@RequestBody User user) {
        if (userService.addUser(user)) {
            return Result.success("新增用户成功");
        }
        return Result.error("用户名已存在");
    }
    
    /**
     * 修改用户信息
     */
    @PutMapping("/update")
    public Result<String> update(@RequestBody User user) {
        if (userService.updateUser(user)) {
            return Result.success("修改成功");
        }
        return Result.error("修改失败");
    }
    
    /**
     * 删除用户（逻辑删除）
     */
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        User user = new User();
        user.setId(id);
        user.setStatus(0);
        if (userService.updateById(user)) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
    
    /**
     * 重置密码
     */
    @PutMapping("/resetPwd")
    public Result<String> resetPassword(@RequestParam Integer userId,
                                        @RequestParam String newPassword) {
        if (userService.resetPassword(userId, newPassword)) {
            return Result.success("密码重置成功");
        }
        return Result.error("密码重置失败");
    }
    
    /**
     * 修改密码
     */
    @PutMapping("/changePwd")
    public Result<String> changePassword(@RequestParam Integer userId,
                                         @RequestParam String oldPassword,
                                         @RequestParam String newPassword) {
        if (userService.changePassword(userId, oldPassword, newPassword)) {
            return Result.success("密码修改成功");
        }
        return Result.error("原密码错误");
    }
}
