package org.example.sringboot.service;

import org.example.sringboot.entity.Order;
import org.example.sringboot.mapper.OrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.List;

@Service
public class OrderService {
    
    @Autowired
    private OrderMapper orderMapper;
    
    public List<Order> getAll() {
        return orderMapper.selectAll();
    }
    
    public Order getById(Long id) {
        return orderMapper.selectById(id);
    }
    
    public List<Order> getByUserId(Long userId) {
        return orderMapper.selectByUserId(userId);
    }
    
    public void save(Order order) {
        if (order.getId() == null) {
            order.setCreateTime(LocalDateTime.now());
            order.setUpdateTime(LocalDateTime.now());
            if (order.getOrderNo() == null) {
                order.setOrderNo("ORD" + System.currentTimeMillis());
            }
            orderMapper.insert(order);
        } else {
            order.setUpdateTime(LocalDateTime.now());
            orderMapper.update(order);
        }
    }
    
    public void delete(Long id) {
        orderMapper.delete(id);
    }
    
    public Long getDailyTicketCount() {
        LocalDateTime start = LocalDate.now().atStartOfDay();
        LocalDateTime end = start.plusDays(1);
        return orderMapper.countByDateRange(start, end);
    }
    
    public Double getDailyRevenue() {
        LocalDateTime start = LocalDate.now().atStartOfDay();
        LocalDateTime end = start.plusDays(1);
        return orderMapper.sumRevenueByDateRange(start, end);
    }
    
    public Long getWeeklyTicketCount() {
        LocalDateTime start = LocalDate.now().minusDays(7).atStartOfDay();
        LocalDateTime end = LocalDateTime.now();
        return orderMapper.countByDateRange(start, end);
    }
    
    public Double getWeeklyRevenue() {
        LocalDateTime start = LocalDate.now().minusDays(7).atStartOfDay();
        LocalDateTime end = LocalDateTime.now();
        return orderMapper.sumRevenueByDateRange(start, end);
    }
    
    public Long getTotalTicketCount() {
        LocalDateTime start = LocalDateTime.of(2000, 1, 1, 0, 0);
        LocalDateTime end = LocalDateTime.now();
        return orderMapper.countByDateRange(start, end);
    }
    
    public Double getTotalRevenue() {
        LocalDateTime start = LocalDateTime.of(2000, 1, 1, 0, 0);
        LocalDateTime end = LocalDateTime.now();
        return orderMapper.sumRevenueByDateRange(start, end);
    }
}

