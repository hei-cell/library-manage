package com.book.controller;

import com.book.entity.Borrow;
import com.book.entity.Reserve;
import com.book.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/borrow-sys")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    @PostMapping("/borrow")
    public String borrowBook(@RequestParam Integer userId, @RequestParam Integer bookId) {
        return borrowService.handleBorrow(userId, bookId);
    }

    @PostMapping("/reserve")
    public String reserveBook(@RequestParam Integer userId, @RequestParam Integer bookId) {
        return borrowService.handleReserve(userId, bookId);
    }

    @GetMapping("/borrow-list")
    public List<Borrow> getBorrowList(@RequestParam Integer userId) {
        return borrowService.getUserBorrowList(userId);
    }

    @GetMapping("/reserve-list")
    public List<Reserve> getReserveList(@RequestParam Integer userId) {
        return borrowService.getUserReserveList(userId);
    }
}