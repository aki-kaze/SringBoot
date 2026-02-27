package org.example.sringboot.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 活动实体类
 */
@Data
public class Activity {
    private Long id;
    private String title;           // 活动标题
    private String description;     // 活动描述
    private String image;           // 活动图片
    private LocalDateTime startTime;// 开始时间
    private LocalDateTime endTime;  // 结束时间
    private String location;        // 活动地点
    private Integer status;         // 状态：0-未开始，1-进行中，2-已结束
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}

