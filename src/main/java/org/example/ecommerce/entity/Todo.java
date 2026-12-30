package org.example.ecommerce.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("todolist")
public class Todo {
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    @TableField("user_id")
    private Integer userId;    // 改回驼峰命名法
    @TableField("title")
    private String title;
    @TableField("content")
    private String content;
    @TableField("is_done")
    private Boolean isDone;
}
