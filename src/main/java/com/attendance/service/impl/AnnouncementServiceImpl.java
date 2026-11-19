package com.attendance.service.impl;

import com.attendance.dao.AnnouncementMapper;
import com.attendance.model.Announcement;
import com.attendance.service.AnnouncementService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 公告业务实现类
 * @author 张伟
 */
@Service
public class AnnouncementServiceImpl extends ServiceImpl<AnnouncementMapper, Announcement> implements AnnouncementService {
    
    @Autowired
    private AnnouncementMapper announcementMapper;
    
    @Override
    public List<Announcement> listPublished() {
        return announcementMapper.selectAnnouncementList();
    }
    
    @Override
    public boolean publish(Announcement announcement) {
        announcement.setStatus(1);
        return save(announcement);
    }
    
    @Override
    public Announcement getDetailById(Integer id) {
        return getById(id);
    }
}
