package org.example.sringboot.controller;

import org.example.sringboot.common.Result;
import org.example.sringboot.entity.Activity;
import org.example.sringboot.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/activities")
public class ActivityController {
    
    @Autowired
    private ActivityService activityService;
    
    @GetMapping
    public Result<List<Activity>> getAll() {
        return Result.success(activityService.getAll());
    }
    
    @GetMapping("/{id}")
    public Result<Activity> getById(@PathVariable Long id) {
        return Result.success(activityService.getById(id));
    }
    
    @PostMapping
    public Result<String> save(@RequestBody Activity activity) {
        activityService.save(activity);
        return Result.success("保存成功");
    }
    
    @PutMapping
    public Result<String> update(@RequestBody Activity activity) {
        activityService.save(activity);
        return Result.success("更新成功");
    }
    
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        activityService.delete(id);
        return Result.success("删除成功");
    }
}

