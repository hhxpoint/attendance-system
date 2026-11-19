package com.attendance.controller;

import com.attendance.model.Department;
import com.attendance.service.DepartmentService;
import com.attendance.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 部门管理控制器
 * @author 李强
 */
@RestController
@RequestMapping("/dept")
public class DepartmentController {
    
    @Autowired
    private DepartmentService departmentService;
    
    /**
     * 查询部门列表
     */
    @GetMapping("/list")
    public Result<?> list() {
        return Result.success(departmentService.listActive());
    }
    
    /**
     * 查询所有部门（包含禁用）
     */
    @GetMapping("/listAll")
    public Result<?> listAll() {
        return Result.success(departmentService.list());
    }
    
    /**
     * 根据ID查询部门
     */
    @GetMapping("/{id}")
    public Result<Department> getById(@PathVariable Integer id) {
        Department dept = departmentService.getById(id);
        if (dept == null) {
            return Result.error("部门不存在");
        }
        return Result.success(dept);
    }
    
    /**
     * 新增部门
     */
    @PostMapping("/add")
    public Result<String> add(@RequestBody Department dept) {
        if (departmentService.save(dept)) {
            return Result.success("新增部门成功");
        }
        return Result.error("新增部门失败");
    }
    
    /**
     * 修改部门
     */
    @PutMapping("/update")
    public Result<String> update(@RequestBody Department dept) {
        if (departmentService.updateById(dept)) {
            return Result.success("修改部门成功");
        }
        return Result.error("修改部门失败");
    }
    
    /**
     * 删除部门（逻辑删除）
     */
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        Department dept = new Department();
        dept.setId(id);
        dept.setStatus(0);
        if (departmentService.updateById(dept)) {
            return Result.success("删除部门成功");
        }
        return Result.error("删除部门失败");
    }
}
