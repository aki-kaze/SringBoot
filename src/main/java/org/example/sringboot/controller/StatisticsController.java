package org.example.sringboot.controller;

import org.example.sringboot.common.Result;
import org.example.sringboot.service.OrderService;
import org.example.sringboot.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {
    
    @Autowired
    private OrderService orderService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/dashboard")
    public Result<Map<String, Object>> getDashboard() {
        Map<String, Object> data = new HashMap<>();
        
        // 当日售票数
        Long dailyTicketCount = orderService.getDailyTicketCount();
        data.put("dailyTicketCount", dailyTicketCount != null ? dailyTicketCount : 0);
        
        // 当日营业额
        Double dailyRevenue = orderService.getDailyRevenue();
        data.put("dailyRevenue", dailyRevenue != null ? dailyRevenue : 0.0);
        
        // 当周售票数
        Long weeklyTicketCount = orderService.getWeeklyTicketCount();
        data.put("weeklyTicketCount", weeklyTicketCount != null ? weeklyTicketCount : 0);
        
        // 当周营业额
        Double weeklyRevenue = orderService.getWeeklyRevenue();
        data.put("weeklyRevenue", weeklyRevenue != null ? weeklyRevenue : 0.0);
        
        // 累计售票数
        Long totalTicketCount = orderService.getTotalTicketCount();
        data.put("totalTicketCount", totalTicketCount != null ? totalTicketCount : 0);
        
        // 累计营业额
        Double totalRevenue = orderService.getTotalRevenue();
        data.put("totalRevenue", totalRevenue != null ? totalRevenue : 0.0);
        
        // 总用户数
        Long totalUsers = userService.getTotalCount();
        data.put("totalUsers", totalUsers != null ? totalUsers : 0);
        
        return Result.success(data);
    }
    
    @GetMapping("/revenue-trend")
    public Result<List<Map<String, Object>>> getRevenueTrend(@RequestParam(required = false) Integer days) {
        if (days == null) days = 14;
        // TODO: 实现按日期统计营业额趋势
        return Result.success(Collections.emptyList());
    }
    
    @GetMapping("/sales-trend")
    public Result<List<Map<String, Object>>> getSalesTrend(@RequestParam(required = false) Integer days) {
        if (days == null) days = 14;
        // TODO: 实现按日期统计销售趋势
        return Result.success(Collections.emptyList());
    }
}

