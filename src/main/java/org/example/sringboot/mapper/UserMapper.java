package org.example.sringboot.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.sringboot.entity.User;
import java.util.List;

@Mapper
public interface UserMapper {
    List<User> selectAll();
    User selectById(Long id);
    User selectByOpenid(String openid);
    int insert(User user);
    int update(User user);
    int delete(Long id);
    Long countAll();
}

