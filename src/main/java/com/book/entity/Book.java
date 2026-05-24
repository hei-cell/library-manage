package com.book.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("books")
public class Book {
    @TableId(type = IdType.AUTO)
    private Integer id;

    private String title;
    private String author;
    private Integer categoryId;
    private Integer stock;
    private String cover;
    private String description;
    private LocalDateTime createTime;
}