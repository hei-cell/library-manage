package com.book.service;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.book.entity.Book;
import java.util.List;
import com.book.entity.Book;
import com.book.mapper.BookMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.extension.service.IService;
@Service
public abstract class BookService {
    @Autowired
    private BookMapper bookMapper;

    // ---------------- 你已有的搜索/推荐相关方法 ----------------
    public List<Map<String, Object>> searchByKeyword(String keyword) {
        return bookMapper.searchByKeyword(keyword);
    }

    public List<Map<String, Object>> searchByCondition(String keyword, Integer category, String author) {
        return bookMapper.searchByCondition(keyword, category, author);
    }

    public List<Map<String, Object>> getHotBooks() {
        return bookMapper.getHotBooks();
    }

    public List<Map<String, Object>> getLatestBooks() {
        return bookMapper.getLatestBooks();
    }

    public void insertSearchHistory(Integer userId, String keyword) {
        bookMapper.insertSearchHistory(userId, keyword);
    }

    public List<Map<String, Object>> getSearchHistory(Integer userId) {
        return bookMapper.getSearchHistory(userId);
    }

    // ---------------- 新增的图书基础CRUD方法（含权限控制） ----------------
    // 所有人都能查询图书列表
    public List<Book> getAllBooks() {
        return bookMapper.selectAllBooks();
    }

    // 所有人都能查询单本图书详情
    public Book getBookById(Integer bookId) {
        return bookMapper.selectBookById(bookId);
    }

    // 仅管理员可新增图书
    public String addBook(Book book, String role) {
        if (!"admin".equals(role)) {
            return "权限不足，仅管理员可添加图书";
        }
        bookMapper.insertBook(book);
        return "添加成功";
    }

    // 仅管理员可修改图书
    public String updateBook(Book book, String role) {
        if (!"admin".equals(role)) {
            return "无权修改图书";
        }
        bookMapper.updateBook(book);
        return "修改成功";
    }

    // 仅管理员可删除图书
    public String deleteBook(Integer bookId, String role) {
        if (!"admin".equals(role)) {
            return "无权删除图书";
        }
        bookMapper.deleteBookById(bookId);
        return "删除成功";
    }

    public Page<Book> page(Page<Object> objectPage, LambdaQueryWrapper<Book> wrapper) {
        return null;
    }

    public Book getById(Integer id) {
        return null;
    }

    public void saveOrUpdate(Book book) {
    }

    public void removeById(Integer id) {
    }

    public interface bookService extends IService<Book> {
        boolean batchImport(List<Book> books);
    }
    public abstract boolean batchImport(List<Book> books);
}