package org.example.sringboot.controller;

import org.example.sringboot.common.Result;
import org.example.sringboot.entity.Moment;
import org.example.sringboot.service.MomentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/moments")
public class MomentController {
    
    @Autowired
    private MomentService momentService;
    
    @GetMapping
    public Result<List<Moment>> getAll() {
        return Result.success(momentService.getAll());
    }
    
    @GetMapping("/{id}")
    public Result<Moment> getById(@PathVariable Long id) {
        return Result.success(momentService.getById(id));
    }
    
    @GetMapping("/user/{userId}")
    public Result<List<Moment>> getByUserId(@PathVariable Long userId) {
        return Result.success(momentService.getByUserId(userId));
    }
    
    @PostMapping
    public Result<String> save(@RequestBody Moment moment) {
        momentService.save(moment);
        return Result.success("保存成功");
    }
    
    @PutMapping
    public Result<String> update(@RequestBody Moment moment) {
        momentService.save(moment);
        return Result.success("更新成功");
    }
    
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        momentService.delete(id);
        return Result.success("删除成功");
    }
}

