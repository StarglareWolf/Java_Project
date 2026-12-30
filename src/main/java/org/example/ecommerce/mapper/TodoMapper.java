package org.example.ecommerce.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.example.ecommerce.SelfDefineException.InformationException;
import org.example.ecommerce.entity.Todo;

import java.util.List;

public interface TodoMapper extends BaseMapper<Todo> {
    // 创建待办
    default int createTodo(Integer userId, String title, String content){
        Todo todo = new Todo();
        todo.setUserId(userId);
        todo.setTitle(title);
        todo.setContent(content);
        todo.setIsDone(false);
        return insert(todo);
    }

    // 罗列待办
    default List<Todo> listTodo(Integer userId){
        return selectList(Wrappers.<Todo>lambdaQuery().eq(Todo::getUserId, userId));
    }

    // 查询待办
    default Todo selectTodo(Integer id){
       if(id == null){
           throw new InformationException("不可访问他人信息!");
       }
       Todo todo = selectById(id);
       if(todo == null){
           throw new InformationException("不可访问他人信息!");
       }
       return todo;
    }

    // 查询待办状态
    default int finishTodo(Integer id){
        return update(null, Wrappers.<Todo>lambdaUpdate()
                .set(Todo::getIsDone, true)
                .eq(Todo::getId, id));
    }

    // 删除待办
    default int deleteTodo(Integer id){
       return id == null ? 0 : deleteById(id);
    }

    default int updateTitle(Integer id, String title){
       return update(null, Wrappers.<Todo>lambdaUpdate()
               .set(Todo::getTitle, title)
               .eq(Todo::getId, id));
    }

    default int updateContent(Integer id, String content){
        return update(null, Wrappers.<Todo>lambdaUpdate()
                .set(Todo::getContent, content)
                .eq(Todo::getId, id));
    }
}
