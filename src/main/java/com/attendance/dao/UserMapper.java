package com.attendance.dao;

import com.attendance.model.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
 * 用户数据访问接口
 * @author 王芳
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
    
    /**
     * 查询用户列表（包含部门名称）
     */
    @Select("SELECT u.*, d.dept_name FROM user u " +
            "LEFT JOIN department d ON u.dept_id = d.id " +
            "WHERE u.status = 1 " +
            "ORDER BY u.create_time DESC")
    List<User> selectUserListWithDept();
    
    /**
     * 根据ID查询用户（包含部门名称）
     */
    @Select("SELECT u.*, d.dept_name FROM user u " +
            "LEFT JOIN department d ON u.dept_id = d.id " +
            "WHERE u.id = #{id}")
    User selectUserWithDept(Integer id);
    
    /**
     * 根据部门ID查询用户列表
     */
    @Select("SELECT u.*, d.dept_name FROM user u " +
            "LEFT JOIN department d ON u.dept_id = d.id " +
            "WHERE u.dept_id = #{deptId} AND u.status = 1")
    List<User> selectByDeptId(Integer deptId);
}
