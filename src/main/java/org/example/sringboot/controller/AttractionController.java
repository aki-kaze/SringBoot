package org.example.sringboot.controller;

import org.example.sringboot.common.Result;
import org.example.sringboot.entity.Attraction;
import org.example.sringboot.service.AttractionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/attractions")
public class AttractionController {
    
    @Autowired
    private AttractionService attractionService;
    
    @GetMapping
    public Result<List<Attraction>> getAll() {
        return Result.success(attractionService.getAll());
    }
    
    @GetMapping("/{id}")
    public Result<Attraction> getById(@PathVariable Long id) {
        return Result.success(attractionService.getById(id));
    }
    
    @GetMapping("/category/{category}")
    public Result<List<Attraction>> getByCategory(@PathVariable String category) {
        return Result.success(attractionService.getByCategory(category));
    }
    
    @PostMapping
    public Result<String> save(@RequestBody Attraction attraction) {
        attractionService.save(attraction);
        return Result.success("保存成功");
    }
    
    @PutMapping
    public Result<String> update(@RequestBody Attraction attraction) {
        attractionService.save(attraction);
        return Result.success("更新成功");
    }
    
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        attractionService.delete(id);
        return Result.success("删除成功");
    }
}

