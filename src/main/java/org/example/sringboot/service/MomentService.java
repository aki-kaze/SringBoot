package org.example.sringboot.service;

import org.example.sringboot.entity.Moment;
import org.example.sringboot.mapper.MomentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class MomentService {
    
    @Autowired
    private MomentMapper momentMapper;
    
    public List<Moment> getAll() {
        return momentMapper.selectAll();
    }
    
    public Moment getById(Long id) {
        return momentMapper.selectById(id);
    }
    
    public List<Moment> getByUserId(Long userId) {
        return momentMapper.selectByUserId(userId);
    }
    
    public void save(Moment moment) {
        if (moment.getId() == null) {
            moment.setCreateTime(LocalDateTime.now());
            moment.setUpdateTime(LocalDateTime.now());
            momentMapper.insert(moment);
        } else {
            moment.setUpdateTime(LocalDateTime.now());
            momentMapper.update(moment);
        }
    }
    
    public void delete(Long id) {
        momentMapper.delete(id);
    }
}

