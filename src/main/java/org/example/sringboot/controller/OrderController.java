package org.example.sringboot.controller;

import org.example.sringboot.common.Result;
import org.example.sringboot.entity.Order;
import org.example.sringboot.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    @GetMapping
    public Result<List<Order>> getAll() {
        return Result.success(orderService.getAll());
    }
    
    @GetMapping("/{id}")
    public Result<Order> getById(@PathVariable Long id) {
        return Result.success(orderService.getById(id));
    }
    
    @GetMapping("/user/{userId}")
    public Result<List<Order>> getByUserId(@PathVariable Long userId) {
        return Result.success(orderService.getByUserId(userId));
    }
    
    @PostMapping
    public Result<String> save(@RequestBody Order order) {
        orderService.save(order);
        return Result.success("保存成功");
    }
    
    @PutMapping
    public Result<String> update(@RequestBody Order order) {
        orderService.save(order);
        return Result.success("更新成功");
    }
    
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        orderService.delete(id);
        return Result.success("删除成功");
    }
}

