package com.attendance.service;

import com.attendance.model.Announcement;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 公告业务接口
 * @author 张伟
 */
public interface AnnouncementService extends IService<Announcement> {
    
    /**
     * 查询已发布公告列表
     */
    List<Announcement> listPublished();
    
    /**
     * 发布公告
     */
    boolean publish(Announcement announcement);
    
    /**
     * 根据ID查询公告详情
     */
    Announcement getDetailById(Integer id);
}
