package org.example.sringboot.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.sringboot.entity.Attraction;
import java.util.List;

@Mapper
public interface AttractionMapper {
    List<Attraction> selectAll();
    Attraction selectById(Long id);
    int insert(Attraction attraction);
    int update(Attraction attraction);
    int delete(Long id);
    List<Attraction> selectByCategory(String category);
}

