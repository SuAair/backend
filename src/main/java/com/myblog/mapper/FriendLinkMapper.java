package com.myblog.mapper;

import com.myblog.entity.FriendLink;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface FriendLinkMapper {
    // 查询所有已审核的友链
    List<FriendLink> selectAll();

    // 查询所有（后台用，包含未审核）
    List<FriendLink> selectAllForAdmin();

    // 插入
    int insert(FriendLink link);

    // 更新
    int update(FriendLink link);

    // 删除
    int deleteById(@Param("id") Long id);
}
