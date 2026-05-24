package com.book.service;

import com.book.common.Result;
import com.book.entity.SysUser;
import com.book.mapper.SysUserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;


@Service
public class UserService {


    @Autowired
    private SysUserMapper userMapper;

    // 普通用户注册
    public Result register(SysUser user){
        // 用户名查重
        SysUser exist = userMapper.selectByUsername(user.getUsername());
        if(exist != null){
            return Result.error("用户名已经被占用");
        }

        user.setStatus(1);
        user.setRole("USER"); // 普通注册固定为普通用户
        if(user.getRealName() == null) user.setRealName("");
        if(user.getPhone() == null) user.setPhone("");

        int i = userMapper.insertUser(user);
        if(i > 0){
            return Result.success("注册成功");
        }else{
            return Result.error("注册失败");
        }
    }

    // 账号登录（区分管理员/普通用户）
    public Result login(String username,String password){
        SysUser user = userMapper.selectByUsername(username);

        if(user == null){
            return Result.error("账号不存在");
        }
        if(!user.getPassword().equals(password)){
            return Result.error("密码错误");
        }
        if(user.getStatus() != 1){
            return Result.error("账号已被禁用");
        }


        // 封装返回角色信息
        Map<String,Object> info = new HashMap<>();
        info.put("id",user.getId());
        info.put("username",user.getUsername());
        info.put("role",user.getRole());

        return Result.success("登录成功",info);
    }
}