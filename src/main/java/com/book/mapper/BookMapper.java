package com.book.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.*;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import com.book.entity.Book;
import org.apache.ibatis.session.ResultHandler;

@Mapper
public interface BookMapper extends BaseMapper<Book> {

    // ------------ 你已有的搜索相关方法 ------------
    // 关键词搜索
    @Select("SELECT * FROM books WHERE title LIKE CONCAT('%', #{keyword}, '%') OR author LIKE CONCAT('%', #{keyword}, '%')")
    List<Map<String, Object>> searchByKeyword(String keyword);

    // 多条件查询（使用 Provider）
    @SelectProvider(type = BookSqlProvider.class, method = "searchByCondition")
    List<Map<String, Object>> searchByCondition(
            @Param("keyword") String keyword,
            @Param("category") Integer category,
            @Param("author") String author);

    // 热门图书（按借阅次数排序，修正字段名）
    @Select("SELECT b.*, COUNT(br.id) as borrow_count " +
            "FROM books b " +
            "LEFT JOIN borrow_records br ON b.book_id = br.book_id " +
            "GROUP BY b.book_id " +
            "ORDER BY borrow_count DESC " +
            "LIMIT 10")
    List<Map<String, Object>> getHotBooks();

    // 最新图书（兜底推荐）
    @Select("SELECT * FROM books ORDER BY book_id DESC LIMIT 10")
    List<Map<String, Object>> getLatestBooks();

    // 插入搜索历史
    @Insert("INSERT INTO search_history (user_id, keyword) VALUES (#{userId}, #{keyword})")
    void insertSearchHistory(@Param("userId") Integer userId, @Param("keyword") String keyword);

    // 查询用户的搜索历史（最近10条）
    @Select("SELECT keyword, create_time FROM search_history WHERE user_id = #{userId} ORDER BY create_time DESC LIMIT 10")
    List<Map<String, Object>> getSearchHistory(@Param("userId") Integer userId);

    // ------------ 新增的图书基础CRUD方法 ------------
    // 查询所有图书
    @Select("SELECT * FROM books")
    List<Book> selectAllBooks();

    // 根据ID查询单本图书
    @Select("SELECT * FROM books WHERE book_id = #{bookId}")
    Book selectBookById(@Param("bookId") Integer bookId);

    // 新增图书
    @Insert("INSERT INTO books (title, author, stock, category_id, cover, description, publisher, publish_date, isbn, price, status) " +
            "VALUES (#{title}, #{author}, #{stock}, #{categoryId}, #{cover}, #{description}, #{publisher}, #{publishDate}, #{isbn}, #{price}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "bookId")
    int insertBook(Book book);

    // 修改图书
    @Update("UPDATE books SET title = #{title}, author = #{author}, stock = #{stock}, category_id = #{categoryId}, " +
            "cover = #{cover}, description = #{description}, publisher = #{publisher}, publish_date = #{publishDate}, " +
            "isbn = #{isbn}, price = #{price}, status = #{status} WHERE book_id = #{bookId}")
    int updateBook(Book book);

    // 删除图书
    @Delete("DELETE FROM books WHERE book_id = #{bookId}")
    int deleteBookById(@Param("bookId") Integer bookId);

    @Override
    int insert(Book entity);

    @Override
    int deleteById(Serializable id);

    @Override
    int deleteById(Book entity);

    @Override
    int delete(Wrapper<Book> queryWrapper);

    @Override
    int deleteBatchIds(Collection<?> idList);

    @Override
    int updateById(Book entity);

    @Override
    int update(Book entity, Wrapper<Book> updateWrapper);

    @Override
    Book selectById(Serializable id);

    @Override
    List<Book> selectBatchIds(Collection<? extends Serializable> idList);

    @Override
    void selectBatchIds(Collection<? extends Serializable> idList, ResultHandler<Book> resultHandler);

    @Override
    Long selectCount(Wrapper<Book> queryWrapper);

    @Override
    List<Book> selectList(Wrapper<Book> queryWrapper);

    @Override
    void selectList(Wrapper<Book> queryWrapper, ResultHandler<Book> resultHandler);

    @Override
    List<Book> selectList(IPage<Book> page, Wrapper<Book> queryWrapper);

    @Override
    void selectList(IPage<Book> page, Wrapper<Book> queryWrapper, ResultHandler<Book> resultHandler);

    @Override
    List<Map<String, Object>> selectMaps(Wrapper<Book> queryWrapper);

    @Override
    void selectMaps(Wrapper<Book> queryWrapper, ResultHandler<Map<String, Object>> resultHandler);

    @Override
    List<Map<String, Object>> selectMaps(IPage<? extends Map<String, Object>> page, Wrapper<Book> queryWrapper);

    @Override
    void selectMaps(IPage<? extends Map<String, Object>> page, Wrapper<Book> queryWrapper, ResultHandler<Map<String, Object>> resultHandler);

    @Override
    <E> List<E> selectObjs(Wrapper<Book> queryWrapper);

    @Override
    <E> void selectObjs(Wrapper<Book> queryWrapper, ResultHandler<E> resultHandler);
}