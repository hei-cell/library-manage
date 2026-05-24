package com.book.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.book.entity.FineRecord;
import com.book.mapper.FineRecordMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class FineService {

    @Autowired
    private FineRecordMapper fineRecordMapper;

    // 查询我的未缴罚金
    public List<FineRecord> getMyUnpaidFines(Long userId) {
        LambdaQueryWrapper<FineRecord> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(FineRecord::getUserId, userId)
                .eq(FineRecord::getPaidStatus, 0);
        return fineRecordMapper.selectList(queryWrapper);
    }

    // 缴纳罚金
    @Transactional
    public String payFine(Long fineId) {
        FineRecord fine = fineRecordMapper.selectById(fineId);
        if (fine == null || fine.getPaidStatus() == 1) {
            return "罚金记录不存在或已缴纳";
        }

        fine.setPaidStatus(1);
        fine.setPaidTime(LocalDateTime.now());
        fineRecordMapper.updateById(fine);
        return "罚金缴纳成功！";
    }

    // 管理员：查询所有未缴罚金总额
    public BigDecimal getTotalUnpaidFine() {
        return fineRecordMapper.getTotalUnpaidFine();
    }

    // 管理员：按用户分组查询未缴罚金
    public List<Map<String, Object>> getUserUnpaidStats() {
        return fineRecordMapper.getUserUnpaidFineStats();
    }
}