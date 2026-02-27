package org.example.sringboot.service;

import org.example.sringboot.entity.Attraction;
import org.example.sringboot.mapper.AttractionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AttractionService {
    
    @Autowired
    private AttractionMapper attractionMapper;
    
    public List<Attraction> getAll() {
        return attractionMapper.selectAll();
    }
    
    public Attraction getById(Long id) {
        return attractionMapper.selectById(id);
    }
    
    public void save(Attraction attraction) {
        if (attraction.getId() == null) {
            attraction.setCreateTime(LocalDateTime.now());
            attraction.setUpdateTime(LocalDateTime.now());
            attractionMapper.insert(attraction);
        } else {
            attraction.setUpdateTime(LocalDateTime.now());
            attractionMapper.update(attraction);
        }
    }
    
    public void delete(Long id) {
        attractionMapper.delete(id);
    }
    
    public List<Attraction> getByCategory(String category) {
        return attractionMapper.selectByCategory(category);
    }
}

