package com.attendance.controller;

import com.attendance.model.LeaveApply;
import com.attendance.model.User;
import com.attendance.service.LeaveApplyService;
import com.attendance.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 请假管理控制器
 * @author  李强
 */
@RestController
@RequestMapping("/leave")
public class LeaveController {
    
    @Autowired
    private LeaveApplyService leaveApplyService;
    
    /**
     * 提交请假申请
     */
    @PostMapping("/apply")
    public Result<String> apply(@RequestBody LeaveApply leaveApply, HttpServletRequest request) {
        User user = getCurrentUser(request);
        if (user == null) {
            return Result.unauthorized();
        }
        leaveApply.setUserId(user.getId());
        if (leaveApplyService.submitApply(leaveApply)) {
            return Result.success("请假申请已提交");
        }
        return Result.error("提交失败");
    }
    
    /**
     * 审批请假
     */
    @PostMapping("/approve")
    public Result<String> approve(@RequestParam Integer id,
                                  @RequestParam Integer status,
                                  @RequestParam(required = false) String remark,
                                  HttpServletRequest request) {
        User user = getCurrentUser(request);
        if (user == null) {
            return Result.unauthorized();
        }
        if (leaveApplyService.approve(id, user.getId(), status, remark)) {
            return Result.success(status == 1 ? "审批通过" : "已驳回");
        }
        return Result.error("审批失败");
    }
    
    /**
     * 撤销请假
     */
    @PostMapping("/cancel")
    public Result<String> cancel(@RequestParam Integer id, HttpServletRequest request) {
        User user = getCurrentUser(request);
        if (user == null) {
            return Result.unauthorized();
        }
        if (leaveApplyService.cancel(id, user.getId())) {
            return Result.success("请假已撤销");
        }
        return Result.error("撤销失败");
    }
    
    /**
     * 查询所有请假记录
     */
    @GetMapping("/list")
    public Result<List<LeaveApply>> list() {
        List<LeaveApply> list = leaveApplyService.listAll();
        return Result.success(list, (long) list.size());
    }
    
    /**
     * 查询待审批列表
     */
    @GetMapping("/pending")
    public Result<List<LeaveApply>> pending() {
        List<LeaveApply> list = leaveApplyService.listPending();
        return Result.success(list, (long) list.size());
    }
    
    /**
     * 查询个人请假记录
     */
    @GetMapping("/myList")
    public Result<List<LeaveApply>> myList(HttpServletRequest request) {
        User user = getCurrentUser(request);
        if (user == null) {
            return Result.unauthorized();
        }
        List<LeaveApply> list = leaveApplyService.listByUserId(user.getId());
        return Result.success(list, (long) list.size());
    }
    
    /**
     * 获取请假详情
     */
    @GetMapping("/{id}")
    public Result<LeaveApply> getById(@PathVariable Integer id) {
        LeaveApply leave = leaveApplyService.getById(id);
        if (leave == null) {
            return Result.error("记录不存在");
        }
        return Result.success(leave);
    }
    
    private User getCurrentUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) return null;
        return (User) session.getAttribute("currentUser");
    }
}
