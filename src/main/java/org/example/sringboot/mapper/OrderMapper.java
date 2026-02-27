package org.example.sringboot.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.sringboot.entity.Order;
import java.util.List;
import java.time.LocalDateTime;

@Mapper
public interface OrderMapper {
    List<Order> selectAll();
    Order selectById(Long id);
    List<Order> selectByUserId(Long userId);
    int insert(Order order);
    int update(Order order);
    int delete(Long id);
    Long countByDateRange(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);
    Double sumRevenueByDateRange(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);
}

