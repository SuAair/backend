package com.myblog.mapper;

import com.myblog.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface UserMapper {
    // 查询单个
    User selectById(@Param("id") Long id);
    
    // 根据用户名查询
    User selectByUsername(@Param("username") String username);
    
    // 查询所有
    List<User> selectAll();
    
    // 插入
    int insert(User user);
    
    // 更新
    int update(User user);
    
    // 删除
    int deleteById(@Param("id") Long id);
    
    // 更新密码
    int updatePassword(@Param("id") Long id, @Param("password") String password);
}
