package org.example.sringboot.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 游记实体类
 */
@Data
public class Moment {
    private Long id;
    private Long userId;            // 用户ID
    private String nickname;        // 用户昵称
    private String avatar;          // 用户头像
    private String content;         // 内容
    private String images;          // 图片列表（JSON格式）
    private Integer likeCount;      // 点赞数
    private Integer commentCount;   // 评论数
    private Integer status;         // 状态：0-待审核，1-已发布，2-已删除
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}

