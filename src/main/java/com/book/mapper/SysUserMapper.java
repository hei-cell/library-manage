package com.book.mapper;

import com.book.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SysUserMapper {
    // 根据用户名查询
    SysUser selectByUsername(String username);
    // 新增用户
    int insertUser(SysUser user);
}