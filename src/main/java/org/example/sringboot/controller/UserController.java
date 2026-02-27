package org.example.sringboot.controller;

import org.example.sringboot.common.Result;
import org.example.sringboot.entity.User;
import org.example.sringboot.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping
    public Result<List<User>> getAll() {
        return Result.success(userService.getAll());
    }
    
    @GetMapping("/{id}")
    public Result<User> getById(@PathVariable Long id) {
        return Result.success(userService.getById(id));
    }
    
    @GetMapping("/openid/{openid}")
    public Result<User> getByOpenid(@PathVariable String openid) {
        return Result.success(userService.getByOpenid(openid));
    }
    
    @PostMapping
    public Result<String> save(@RequestBody User user) {
        userService.save(user);
        return Result.success("保存成功");
    }
    
    @PutMapping
    public Result<String> update(@RequestBody User user) {
        userService.save(user);
        return Result.success("更新成功");
    }
    
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        userService.delete(id);
        return Result.success("删除成功");
    }
}

