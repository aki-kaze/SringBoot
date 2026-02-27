package org.example.sringboot.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.sringboot.entity.Moment;
import java.util.List;

@Mapper
public interface MomentMapper {
    List<Moment> selectAll();
    Moment selectById(Long id);
    List<Moment> selectByUserId(Long userId);
    int insert(Moment moment);
    int update(Moment moment);
    int delete(Long id);
}

