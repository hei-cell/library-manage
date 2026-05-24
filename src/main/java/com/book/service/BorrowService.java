package com.book.service;

import com.book.entity.Borrow;
import com.book.entity.Reserve;
import com.book.mapper.BorrowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;

@Service
public class BorrowService {

    @Autowired
    private BorrowMapper borrowMapper;

    public String handleBorrow(Integer userId, Integer bookId) {
        Borrow borrow = new Borrow();
        borrow.setUserId(userId);
        borrow.setBookId(bookId);

        long thirtyDaysLater = System.currentTimeMillis() + (30L * 24 * 60 * 60 * 1000);
        borrow.setDueTime(new Date(thirtyDaysLater));

        int row = borrowMapper.insertBorrow(borrow);
        return row > 0 ? "【系统提示】借书成功！请在30天内归还。" : "借书失败";
    }

    public String handleReserve(Integer userId, Integer bookId) {
        Reserve reserve = new Reserve();
        reserve.setUserId(userId);
        reserve.setBookId(bookId);

        long threeDaysLater = System.currentTimeMillis() + (3L * 24 * 60 * 60 * 1000);
        reserve.setExpireTime(new Date(threeDaysLater));

        int row = borrowMapper.insertReserve(reserve);
        return row > 0 ? "【系统提示】预约排队成功！图书到馆后将为您保留3天。" : "预约失败";
    }

    public List<Borrow> getUserBorrowList(Integer userId) {
        return borrowMapper.findBorrowByUserId(userId);
    }

    public List<Reserve> getUserReserveList(Integer userId) {
        return borrowMapper.findReserveByUserId(userId);
    }
}