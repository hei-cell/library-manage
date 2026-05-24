package com.book.controller;

import com.book.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/book")
public class SearchController {

    @Autowired
    private SearchService searchService;

    // 临时固定用户ID（等登录模块好了再替换）
    private static final int TEMP_USER_ID = 1;

    // 搜索（同时保存搜索历史）
    @GetMapping("/search")
    public List<Map<String, Object>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer category,
            @RequestParam(required = false) String author) {

        // 保存搜索历史
        if (keyword != null && !keyword.isEmpty()) {
            searchService.saveSearchHistory(TEMP_USER_ID, keyword);
        }

        // 执行搜索
        if (keyword != null && !keyword.isEmpty()) {
            return searchService.searchBooks(keyword, category, author);
        } else {
            return searchService.getHotBooks();
        }
    }

    // 热门推荐
    @GetMapping("/hot")
    public List<Map<String, Object>> hot() {
        return searchService.getHotBooks();
    }

    // 获取搜索历史
    @GetMapping("/history")
    public List<Map<String, Object>> getHistory() {
        return searchService.getSearchHistory(TEMP_USER_ID);
    }
}