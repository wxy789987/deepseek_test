package com.service;

import com.pojo.User;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface UserService {
    User getUser(@Param("name") String name, @Param("password") String password);
    void deleteUser(@Param("id") Integer id);
    void updateUser(User user);
    void insertUser(User user);
    User getUserById(@Param("id") Integer id);
    List<User> getUsers();
    boolean getUserBytypeId(User user);
}
