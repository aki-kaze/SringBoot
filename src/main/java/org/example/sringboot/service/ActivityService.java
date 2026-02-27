package org.example.sringboot.service;

import org.example.sringboot.entity.Activity;
import org.example.sringboot.mapper.ActivityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ActivityService {
    
    @Autowired
    private ActivityMapper activityMapper;
    
    public List<Activity> getAll() {
        return activityMapper.selectAll();
    }
    
    public Activity getById(Long id) {
        return activityMapper.selectById(id);
    }
    
    public void save(Activity activity) {
        if (activity.getId() == null) {
            activity.setCreateTime(LocalDateTime.now());
            activity.setUpdateTime(LocalDateTime.now());
            activityMapper.insert(activity);
        } else {
            activity.setUpdateTime(LocalDateTime.now());
            activityMapper.update(activity);
        }
    }
    
    public void delete(Long id) {
        activityMapper.delete(id);
    }
}

