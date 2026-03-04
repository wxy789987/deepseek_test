package com.mapper;

import com.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserMapper {
    User getUser(@Param("name") String name, @Param("password") String password);
    void deleteUser(@Param("id") Integer id);
    void updateUser(User user);
    void insertUser(User user);
    User getUserById(@Param("id") Integer id);
    List<User> getUsers();
    boolean getUserBytypeId(User user);
}
