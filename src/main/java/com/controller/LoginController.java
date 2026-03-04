package com.controller;

import com.pojo.User;
import com.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class LoginController {
@Autowired
UserService userService;
    @RequestMapping("/login") // 明确指定完整路径
    public String login(@ModelAttribute User user, Model model, HttpServletRequest request) {
        // 验证用户
        User authenticatedUser = userService.getUser(user.getName(), user.getPassword());

        if (authenticatedUser == null) {
            model.addAttribute("error", "用户名或密码错误");
            return "/views/index"; // 返回登录页面
        }

        // 将用户信息存入session
        HttpSession session = request.getSession();
        session.setAttribute("user", authenticatedUser);

        // 判断用户类型
        if(authenticatedUser.getTypeId() == 1){ // 假设1是管理员
            List<User> users = userService.getUsers();
            model.addAttribute("users", users);
            return "views/UserList"; // 管理员页面
        } else {
            model.addAttribute("user", authenticatedUser);
            return "views/Talk"; // 普通用户页面
        }
    }
    @PostMapping("*/addUser")
    public String addUser(User user,Model model) {
        userService.insertUser(user);
        return "/views/index";
    }
    @PostMapping("delete")
    public String deleteUser(@RequestParam("id") Integer id,Model model) {
        userService.deleteUser(id);
        List<User> users = userService.getUsers();
        model.addAttribute("users", users);
        return "views/UserList";
    }
    @PostMapping("edit")
    public String editUser(User user, Model model) {
        userService.updateUser(user);
        model.addAttribute("user", user);
        return "views/Talk";
    }
    @GetMapping("editShow")
    public String editShow(@RequestParam("id") Integer id, Model model) {
        User user = userService.getUserById(id);
        model.addAttribute("user", user);
        return "views/editUser";
    }
}
