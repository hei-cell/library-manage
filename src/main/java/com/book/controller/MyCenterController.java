package com.book.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.*;

@RestController
@RequestMapping("/api/mycenter")
@CrossOrigin(origins = "*")
public class MyCenterController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // 个人借阅统计
    @GetMapping("/stats/{userId}")
    public Map<String, Object> getStats(@PathVariable Integer userId) {
        Map<String, Object> result = new HashMap<>();
        try {
            Integer total = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM borrow WHERE user_id = ?", Integer.class, userId);
            Integer current = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM borrow WHERE user_id = ? AND status IN ('借阅中', '逾期')", Integer.class, userId);
            Integer returned = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM borrow WHERE user_id = ? AND status = '已归还'", Integer.class, userId);
            Integer overdue = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM borrow WHERE user_id = ? AND status = '逾期'", Integer.class, userId);
            Map<String, Object> data = new HashMap<>();
            data.put("totalBorrow", total != null ? total : 0);
            data.put("currentBorrow", current != null ? current : 0);
            data.put("returnedCount", returned != null ? returned : 0);
            data.put("overdueCount", overdue != null ? overdue : 0);
            result.put("code", 200);
            result.put("success", true);
            result.put("data", data);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("success", false);
            result.put("message", e.getMessage());
        }
        return result;
    }

    // 个人借阅历史
    @GetMapping("/history/{userId}")
    public Map<String, Object> getHistory(@PathVariable Integer userId) {
        Map<String, Object> result = new HashMap<>();
        try {
            String sql = "SELECT b.*, bk.title as book_name, bk.author FROM borrow b LEFT JOIN books bk ON b.book_id = bk.id WHERE b.user_id = ? ORDER BY b.borrow_time DESC";
            List<Map<String, Object>> history = jdbcTemplate.queryForList(sql, userId);
            for (Map<String, Object> record : history) {
                if (record.get("borrow_time") != null) {
                    String str = record.get("borrow_time").toString();
                    record.put("borrow_date", str.length() >= 10 ? str.substring(0, 10) : str);
                } else record.put("borrow_date", "-");
                if (record.get("due_time") != null) {
                    String str = record.get("due_time").toString();
                    record.put("due_date", str.length() >= 10 ? str.substring(0, 10) : str);
                } else record.put("due_date", "-");
                if (record.get("book_name") == null) record.put("book_name", "图书ID: " + record.get("book_id"));
                if (record.get("author") == null) record.put("author", "暂无");
            }
            result.put("code", 200);
            result.put("success", true);
            result.put("data", history);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("success", false);
            result.put("message", e.getMessage());
            result.put("data", new ArrayList<>());
        }
        return result;
    }

    // 个人阅读趋势
    @GetMapping("/trend/{userId}")
    public Map<String, Object> getTrend(@PathVariable Integer userId) {
        Map<String, Object> result = new HashMap<>();
        try {
            String sql = "SELECT DATE_FORMAT(borrow_time, '%Y-%m') as month, COUNT(*) as borrow_count FROM borrow WHERE user_id = ? AND borrow_time >= DATE_SUB(NOW(), INTERVAL 6 MONTH) GROUP BY DATE_FORMAT(borrow_time, '%Y-%m') ORDER BY month ASC";
            List<Map<String, Object>> trend = jdbcTemplate.queryForList(sql, userId);
            result.put("code", 200);
            result.put("success", true);
            result.put("data", trend);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("success", false);
            result.put("message", e.getMessage());
            result.put("data", new ArrayList<>());
        }
        return result;
    }

    // ---------- 管理员接口 ----------
    @GetMapping("/admin/total-users")
    public Map<String, Object> getTotalUsers() {
        Map<String, Object> result = new HashMap<>();
        try {
            Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM sys_user", Integer.class);
            result.put("code", 200);
            result.put("count", count != null ? count : 0);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @GetMapping("/admin/total-books")
    public Map<String, Object> getTotalBooks() {
        Map<String, Object> result = new HashMap<>();
        try {
            Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM books", Integer.class);
            result.put("code", 200);
            result.put("count", count != null ? count : 0);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @GetMapping("/admin/total-borrows")
    public Map<String, Object> getTotalBorrows() {
        Map<String, Object> result = new HashMap<>();
        try {
            Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM borrow", Integer.class);
            result.put("code", 200);
            result.put("count", count != null ? count : 0);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @GetMapping("/admin/total-overdue")
    public Map<String, Object> getTotalOverdue() {
        Map<String, Object> result = new HashMap<>();
        try {
            Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM borrow WHERE status = '逾期'", Integer.class);
            result.put("code", 200);
            result.put("count", count != null ? count : 0);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @GetMapping("/admin/trend")
    public Map<String, Object> getAdminTrend() {
        Map<String, Object> result = new HashMap<>();
        try {
            String sql = "SELECT DATE_FORMAT(borrow_time, '%Y-%m') as month, COUNT(*) as borrow_count FROM borrow WHERE borrow_time >= DATE_SUB(NOW(), INTERVAL 6 MONTH) GROUP BY DATE_FORMAT(borrow_time, '%Y-%m') ORDER BY month ASC";
            List<Map<String, Object>> trend = jdbcTemplate.queryForList(sql);
            result.put("code", 200);
            result.put("success", true);
            result.put("data", trend);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("success", false);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @GetMapping("/admin/hot-books")
    public Map<String, Object> getHotBooks() {
        Map<String, Object> result = new HashMap<>();
        try {
            String sql = "SELECT bk.id, bk.title, bk.author, COUNT(b.id) as borrow_count FROM books bk LEFT JOIN borrow b ON bk.id = b.book_id GROUP BY bk.id, bk.title, bk.author ORDER BY borrow_count DESC LIMIT 10";
            List<Map<String, Object>> hotBooks = jdbcTemplate.queryForList(sql);
            result.put("code", 200);
            result.put("success", true);
            result.put("data", hotBooks);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("success", false);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @GetMapping("/admin/all-borrows")
    public Map<String, Object> getAllBorrows() {
        Map<String, Object> result = new HashMap<>();
        try {
            String sql = "SELECT b.*, u.username, bk.title as book_name FROM borrow b LEFT JOIN sys_user u ON b.user_id = u.id LEFT JOIN books bk ON b.book_id = bk.id ORDER BY b.borrow_time DESC";
            List<Map<String, Object>> list = jdbcTemplate.queryForList(sql);
            for (Map<String, Object> record : list) {
                if (record.get("borrow_time") != null) {
                    String str = record.get("borrow_time").toString();
                    record.put("borrow_date", str.length() >= 10 ? str.substring(0, 10) : str);
                } else record.put("borrow_date", "-");
                if (record.get("due_time") != null) {
                    String str = record.get("due_time").toString();
                    record.put("due_date", str.length() >= 10 ? str.substring(0, 10) : str);
                } else record.put("due_date", "-");
                if (record.get("book_name") == null) record.put("book_name", "图书ID: " + record.get("book_id"));
            }
            result.put("code", 200);
            result.put("success", true);
            result.put("data", list);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("success", false);
            result.put("message", e.getMessage());
        }
        return result;
    }
}