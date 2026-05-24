package com.book.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.book.entity.Category;
import com.book.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController<HttpSession> {

    @Autowired
    private CategoryService categoryService;

    // 公共：分类列表
    @GetMapping("/list")
    public List<Category> list() {
        return categoryService.list(new LambdaQueryWrapper<>());
    }

    // 管理员：新增/修改分类
    @PostMapping("/save")
    public String save(@RequestBody Category category, HttpSession session) {
        String role = (String) session.toString();
        if (!"admin".equals(role)) {
            return "无权限";
        }
        categoryService.saveOrUpdate(category);
        return "操作成功";
    }

    // 管理员：删除分类
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id, HttpSession session) {
        String role = (String) session.toString();
        if (!"admin".equals(role)) {
            return "无权限";
        }
        categoryService.removeById(id);
        return "删除成功";
    }
}