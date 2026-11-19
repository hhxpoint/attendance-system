package com.attendance.controller;

import com.attendance.model.Announcement;
import com.attendance.model.User;
import com.attendance.service.AnnouncementService;
import com.attendance.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 公告管理控制器
 * @author 李强
 */
@RestController
@RequestMapping("/announcement")
public class AnnouncementController {
    
    @Autowired
    private AnnouncementService announcementService;
    
    /**
     * 查询公告列表
     */
    @GetMapping("/list")
    public Result<List<Announcement>> list() {
        List<Announcement> list = announcementService.listPublished();
        return Result.success(list, (long) list.size());
    }
    
    /**
     * 查询公告详情
     */
    @GetMapping("/{id}")
    public Result<Announcement> getById(@PathVariable Integer id) {
        Announcement announcement = announcementService.getDetailById(id);
        if (announcement == null) {
            return Result.error("公告不存在");
        }
        return Result.success(announcement);
    }
    
    /**
     * 发布公告
     */
    @PostMapping("/publish")
    public Result<String> publish(@RequestBody Announcement announcement, HttpServletRequest request) {
        User user = getCurrentUser(request);
        if (user == null) {
            return Result.unauthorized();
        }
        announcement.setPublisherId(user.getId());
        if (announcementService.publish(announcement)) {
            return Result.success("公告发布成功");
        }
        return Result.error("发布公告失败");
    }
    
    /**
     * 修改公告
     */
    @PutMapping("/update")
    public Result<String> update(@RequestBody Announcement announcement) {
        if (announcementService.updateById(announcement)) {
            return Result.success("公告修改成功");
        }
        return Result.error("修改公告失败");
    }
    
    /**
     * 删除公告
     */
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        if (announcementService.removeById(id)) {
            return Result.success("公告删除成功");
        }
        return Result.error("删除公告失败");
    }
    
    private User getCurrentUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) return null;
        return (User) session.getAttribute("currentUser");
    }
}
