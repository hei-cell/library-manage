package com.book.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.book.entity.FineRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Mapper
public interface FineRecordMapper extends BaseMapper<FineRecord> {
    // 查询所有未缴罚金总额（管理员用）
    @Select("SELECT SUM(fine_amount) FROM fine_record WHERE paid_status = 0")
    BigDecimal getTotalUnpaidFine();

    // 按用户分组查询未缴罚金（管理员用）
    @Select("SELECT user_id, SUM(fine_amount) as total FROM fine_record WHERE paid_status = 0 GROUP BY user_id")
    List<Map<String, Object>> getUserUnpaidFineStats();
}