package org.example.sringboot.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 微信用户实体类
 */
@Data
public class User {
    private Long id;
    private String openid;          // 微信openid
    private String nickname;        // 昵称
    private String avatar;          // 头像URL
    private String phone;           // 手机号
    private Integer gender;         // 性别：0-未知，1-男，2-女
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}

