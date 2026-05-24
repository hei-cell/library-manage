package com.book.mapper;

import org.apache.ibatis.jdbc.SQL;

public class BookSqlProvider {

    public String searchByCondition(String keyword, Integer category, String author) {
        SQL sql = new SQL();
        sql.SELECT("*");
        sql.FROM("books");

        if (keyword != null && !keyword.isEmpty()) {
            String likeKeyword = "%" + keyword + "%";
            sql.WHERE("title LIKE '" + likeKeyword + "' OR author LIKE '" + likeKeyword + "'");
        }
        if (category != null) {
            sql.WHERE("category_id = " + category);
        }
        if (author != null && !author.isEmpty()) {
            sql.WHERE("author LIKE '%" + author + "%'");
        }

        return sql.toString();
    }
}