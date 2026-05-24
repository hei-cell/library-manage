package com.book.controller;

import com.book.entity.Book;
import com.book.mapper.BookMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/book")
public class BookController {

    @Autowired
    private BookMapper bookMapper;

    // 1. 查询所有图书
    @GetMapping("/listAll")
    public List<Book> listAll() {
        return bookMapper.selectList(null);
    }

    // 2. 新增/修改图书（单条）
    @PostMapping("/save")
    public String save(@RequestBody Book book) {
        if (book.getId() == null) {
            // 新增
            bookMapper.insert(book);
            return "新增成功";
        } else {
            // 修改
            bookMapper.updateById(book);
            return "修改成功";
        }
    }

    // 3. 删除单条图书
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        bookMapper.deleteById(id);
        return "删除成功";
    }

    // 4. 批量删除图书
    @DeleteMapping("/deleteBatch")
    public String deleteBatch(@RequestBody List<Integer> ids) {
        bookMapper.deleteBatchIds(ids);
        return "批量删除成功";
    }

    // 5. 批量添加图书
    @PostMapping("/addBatch")
    public String addBatch(@RequestBody List<Book> books) {
        for (Book book : books) {
            bookMapper.insert(book);
        }
        return "批量添加成功";
    }
}