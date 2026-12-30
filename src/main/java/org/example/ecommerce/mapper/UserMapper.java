package org.example.ecommerce.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.example.ecommerce.entity.User;
import org.springframework.util.DigestUtils;

public interface UserMapper extends BaseMapper<User> {

    default User getUserByUsername(String username) {
        return selectOne(Wrappers.<User>lambdaQuery().eq(User::getUsername, username));
    }

    // 注册
    default int registerUser(String username, String password){
        User user = new User();
        user.setUsername(username);
        user.setPassword(md5(password));
        return insert(user);
    }

    default User logIn(String username, String password){
        return selectOne(Wrappers.<User>lambdaQuery()
                .eq(User::getUsername, username)
                .eq(User::getPassword, md5(password)));
    }

    default int updatePassword(String username, String newpassword){
        return update(null, Wrappers.<User>lambdaUpdate()
                .set(User::getPassword, md5(newpassword))
                .eq(User::getUsername, username));
    }

    private static String md5(String raw){
        return DigestUtils.md5DigestAsHex(raw.getBytes());
    }
}
