package com.book.controller;

import com.book.entity.SysUser;
import com.book.common.Result;
import com.book.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@CrossOrigin
public class UserController {

    @Autowired
    private UserService userService;

    // 访问 http://localhost:8080/user
    @GetMapping
    public Result test() {
        return Result.success("接口正常！图书后端服务已就绪");
    }

    // 登录接口 兼容GET+POST（修改这里）
    @RequestMapping(value = "/login", method = {RequestMethod.GET, RequestMethod.POST})
    public Result login(@RequestParam String username,
                        @RequestParam String password,
                        @RequestParam(required = false, defaultValue = "USER") String role) {
        System.out.println("登录请求 - 用户名: " + username + ", 密码: " + password + ", 角色: " + role);
        return userService.login(username, password);
    }

    // 注册接口
    @PostMapping("/register")
    public Result register(@RequestBody SysUser user) {
        return userService.register(user);
    }
}