package org.example.sringboot.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 景点实体类
 */
@Data
public class Attraction {
    private Long id;
    private String title;           // 景点名称
    private BigDecimal price;       // 价格
    private String image;           // 图片URL
    private String intro;           // 简介
    private String openingHours;    // 开放时间
    private String address;         // 地址
    private String category;        // 分类：hot, holiday, niche
    private String badge;           // 标签：如"象宝推荐"
    private Integer status;         // 状态：0-下架，1-上架
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}

