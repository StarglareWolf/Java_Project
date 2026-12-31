package org.example.ecommerce.controller;

import jakarta.servlet.http.HttpSession;
import org.example.ecommerce.ResultJs;
import org.example.ecommerce.SelfDefineException.InformationException;
import org.example.ecommerce.dto.ApiRequests;
import org.example.ecommerce.entity.Todo;
import org.example.ecommerce.mapper.TodoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/todo")  // https://localhost:8080/api/todo
@ResponseBody
public class TodoController {
    @Autowired
    private TodoMapper todoMapper;

    @PostMapping("/add")        // https://localhost:8080/api/todo/add?
    public ResultJs<String> add(@RequestBody ApiRequests.TodoAdd req, HttpSession session){
        Integer userId = (Integer) session.getAttribute("LOGIN_USER_ID");
        if(userId == null){
            throw new InformationException("请登录后查询!");
        }
        if(req.content() == null){
            throw new InformationException("缺少内容!");
        }
        todoMapper.createTodo(userId, req.title(), req.content());
        return new ResultJs<>("待办添加成功!");
    }

    @PostMapping("/list")     // https://localhost:8080/api/todo/list?
    public ResultJs<List<Todo>> list(HttpSession session){
        Integer userId = (Integer) session.getAttribute("LOGIN_USER_ID");
        if(userId == null) throw new InformationException("请登录后访问!");
        System.out.println(todoMapper.listTodo(userId));
        return new ResultJs<>(todoMapper.listTodo(userId));
    }

    // 选择查看信息
    @PostMapping("/select")
    public ResultJs<Todo> select(@RequestBody ApiRequests.TodoId todoId, HttpSession session){
        Integer id = todoId.id();
        if(id == null) throw new InformationException("请填入查询序号!");
        if(id <= 0) throw new InformationException("查询序号必须大于 0!");

        Integer userId = (Integer) session.getAttribute("LOGIN_USER_ID");
        if(userId == null) throw new InformationException("请登录后查询!");

        Todo todo = todoMapper.selectTodo(id);
        if(todo == null) throw new InformationException("查询失败：该待办不存在!");
        if(!todo.getUserId().equals(userId)) throw new InformationException("只能访问自己的待办信息!");

        return new ResultJs<>(todo);
    }

    @PostMapping("/finish")     // https://localhost:8080/api/finish?
    public ResultJs<String> finish(@RequestBody ApiRequests.TodoId todoId, HttpSession session){
        Integer id = todoId.id();
        if(id == null) throw new InformationException("请填入查询序号!");
        if(id <= 0) throw new InformationException("查询序号必须大于 0!");

        Integer userId = (Integer) session.getAttribute("LOGIN_USER_ID");
        if(userId == null) throw new InformationException("请登录后操作!");

        Todo todo = todoMapper.selectTodo(id);
        if(!todo.getUserId().equals(userId)) throw new InformationException("只能访问自己的待办信息!");

        todoMapper.finishTodo(id);
        return new ResultJs<>("待办已完成!");
    }

    @PostMapping("/delete")    // https://localhost:8080/api/delete?
    public ResultJs<String> delete(@RequestBody ApiRequests.TodoId todoId, HttpSession session){

        Integer id = todoId.id();
        Integer userId = (Integer) session.getAttribute("LOGIN_USER_ID");
        if(userId == null) throw new InformationException("请登录后操作!");

        Todo todo = todoMapper.selectTodo(id);
        if(!todo.getUserId().equals(userId)) throw new InformationException("只能修改自己的待办信息!");

        todoMapper.deleteTodo(id);
        return new ResultJs<>("待办已删除!");
    }

    @PostMapping("/update/title")
    public ResultJs<String> updateTitle(@RequestBody ApiRequests.TodoTitle todoId, HttpSession session){

        Integer id = todoId.id();
        Integer userId = (Integer) session.getAttribute("LOGIN_USER_ID");

        Todo todo = todoMapper.selectTodo(id);
        if(!todo.getUserId().equals(userId)) throw new InformationException("只能修改自己的待办信息!");

        todoMapper.updateTitle(id, todoId.title());
        return new ResultJs<>("标题更改完成!");
    }

    @PostMapping("/update/content")
    public ResultJs<String> updateContent(@RequestBody ApiRequests.TodoContent todoId, HttpSession session){
        Integer id = todoId.id();
        if(id.getClass() != Integer.class){throw new InformationException("输入类型不匹配!");}
        if(id == null) throw new InformationException("请输入查询序号!");

        Integer userId = (Integer) session.getAttribute("LOGIN_USER_ID");
        if(userId == null) throw new InformationException("请登录后操作!");

        Todo todo = todoMapper.selectTodo(id);
        if(!todo.getUserId().equals(userId)) throw new InformationException("只能修改自己的待办信息!");

        todoMapper.updateContent(id, todoId.content());
        return new ResultJs<>("内容修改完成!");
    }
}
