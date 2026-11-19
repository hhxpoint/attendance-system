package com.attendance.dao;

import com.attendance.model.Announcement;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
 * 公告数据访问接口
 * @author  王芳
 */
@Mapper
public interface AnnouncementMapper extends BaseMapper<Announcement> {
    
    /**
     * 查询公告列表（包含发布人信息）
     */
    @Select("SELECT a.*, u.real_name AS publisher_name FROM announcement a " +
            "LEFT JOIN user u ON a.publisher_id = u.id " +
            "WHERE a.status = 1 " +
            "ORDER BY a.is_top DESC, a.create_time DESC")
    List<Announcement> selectAnnouncementList();
}
