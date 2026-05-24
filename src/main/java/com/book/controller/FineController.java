package com.book.controller;

import com.book.entity.FineRecord;
import com.book.service.FineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/fine")
public class FineController {

    @Autowired
    private FineService fineService;

    // 查询我的未缴罚金
    @GetMapping("/my/unpaid")
    public List<FineRecord> getMyUnpaidFines(@RequestParam Long userId) {
        return fineService.getMyUnpaidFines(userId);
    }

    // 缴纳罚金
    @PostMapping("/pay")
    public String payFine(@RequestParam Long fineId) {
        return fineService.payFine(fineId);
    }

    // 管理员：查询所有未缴罚金总额
    @GetMapping("/admin/total")
    public BigDecimal getTotalUnpaidFine() {
        return fineService.getTotalUnpaidFine();
    }

    // 管理员：按用户统计未缴罚金
    @GetMapping("/admin/stats")
    public List<Map<String, Object>> getUserStats() {
        return fineService.getUserUnpaidStats();
    }
}