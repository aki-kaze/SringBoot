package org.example.sringboot.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单实体类
 */
@Data
public class Order {
    private Long id;
    private String orderNo;         // 订单号
    private Long userId;            // 用户ID
    private Long attractionId;      // 景点ID
    private String attractionTitle; // 景点名称
    private Integer quantity;       // 数量
    private BigDecimal totalPrice;  // 总价
    private Integer status;         // 状态：0-待支付，1-已支付，2-已使用，3-已取消
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}

