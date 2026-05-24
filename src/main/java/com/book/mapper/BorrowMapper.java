package com.book.mapper;

import com.book.entity.Borrow;
import com.book.entity.Reserve;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.List;

@Mapper
public interface BorrowMapper {

    @Insert("INSERT INTO borrow(user_id, book_id, due_time, status) VALUES(#{userId}, #{bookId}, #{dueTime}, '借阅中')")
    int insertBorrow(Borrow borrow);

    @Select("SELECT * FROM borrow WHERE user_id = #{userId} ORDER BY borrow_time DESC")
    List<Borrow> findBorrowByUserId(Integer userId);

    @Update("UPDATE borrow SET actual_return_time = NOW(), status = '已归还' WHERE id = #{id}")
    int returnBook(Integer id);

    @Insert("INSERT INTO reserve(user_id, book_id, expire_time, status) VALUES(#{userId}, #{bookId}, #{expireTime}, '排队中')")
    int insertReserve(Reserve reserve);

    @Select("SELECT * FROM reserve WHERE user_id = #{userId} ORDER BY reserve_time DESC")
    List<Reserve> findReserveByUserId(Integer userId);

    @Update("UPDATE reserve SET status = #{status} WHERE id = #{id}")
    int updateReserveStatus(Integer id, String status);
}