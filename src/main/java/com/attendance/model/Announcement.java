package com.attendance.model;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.util.Date;

/**
 * 公告实体类
 * @author 陈晨
 */
@Data
@TableName("announcement")
public class Announcement {
    
    @TableId(type = IdType.AUTO)
    private Integer id;
    
    /** 公告标题 */
    private String title;
    
    /** 公告内容 */
    private String content;
    
    /** 发布人ID */
    private Integer publisherId;
    
    /** 类型：1-通知 2-公告 3-制度 */
    private Integer type;
    
    /** 是否置顶：0-否 1-是 */
    private Integer isTop;
    
    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
    
    /** 更新时间 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
    
    /** 状态：1-发布 0-草稿 */
    private Integer status;
    
    /** 发布人姓名（非数据库字段） */
    @TableField(exist = false)
    private String publisherName;
    
    /**
     * 获取类型文本
     */
    public String getTypeText() {
        switch (type) {
            case 1: return "通知";
            case 2: return "公告";
            case 3: return "制度";
            default: return "其他";
        }
    }
}
