package com.book.service;

import com.book.mapper.BookMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class SearchService {

    @Autowired
    private BookMapper bookMapper;

    // 简单关键词搜索
    public List<Map<String, Object>> searchBooksSimple(String keyword) {
        return bookMapper.searchByKeyword("%" + keyword + "%");
    }

    // 多条件搜索
    public List<Map<String, Object>> searchBooks(String keyword, Integer category, String author) {
        return bookMapper.searchByCondition(keyword, category, author);
    }

    // 热门推荐
    public List<Map<String, Object>> getHotBooks() {
        List<Map<String, Object>> hotBooks = bookMapper.getHotBooks();
        if (hotBooks == null || hotBooks.isEmpty()) {
            return bookMapper.getLatestBooks();
        }
        return hotBooks;
    }
    // 保存搜索记录
    public void saveSearchHistory(Integer userId, String keyword) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            try {
                bookMapper.insertSearchHistory(userId, keyword);
            } catch (Exception e) {
                System.err.println("保存搜索历史失败: " + e.getMessage());
            }
        }
    }

    // 获取用户的搜索历史
    public List<Map<String, Object>> getSearchHistory(Integer userId) {
        return bookMapper.getSearchHistory(userId);
    }
}