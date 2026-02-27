package org.example.sringboot.service;

import org.example.sringboot.entity.User;
import org.example.sringboot.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserService {
    
    @Autowired
    private UserMapper userMapper;
    
    public List<User> getAll() {
        return userMapper.selectAll();
    }
    
    public User getById(Long id) {
        return userMapper.selectById(id);
    }
    
    public User getByOpenid(String openid) {
        return userMapper.selectByOpenid(openid);
    }
    
    public void save(User user) {
        if (user.getId() == null) {
            user.setCreateTime(LocalDateTime.now());
            user.setUpdateTime(LocalDateTime.now());
            userMapper.insert(user);
        } else {
            user.setUpdateTime(LocalDateTime.now());
            userMapper.update(user);
        }
    }
    
    public void delete(Long id) {
        userMapper.delete(id);
    }
    
    public Long getTotalCount() {
        return userMapper.countAll();
    }
}

