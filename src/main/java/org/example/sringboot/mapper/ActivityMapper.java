package org.example.sringboot.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.sringboot.entity.Activity;
import java.util.List;

@Mapper
public interface ActivityMapper {
    List<Activity> selectAll();
    Activity selectById(Long id);
    int insert(Activity activity);
    int update(Activity activity);
    int delete(Long id);
}

