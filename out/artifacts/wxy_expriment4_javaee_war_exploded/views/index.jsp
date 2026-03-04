<%--
  Created by IntelliJ IDEA.
  User: 39737
  Date: 2025/6/3
  Time: 11:41
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>用户登录</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/index.css"> <!-- 引入外部 CSS 文件，需确保路径正确 -->
</head>
<body>
<div class="container">
    <h2>用户登录</h2>

    <form action="${pageContext.request.contextPath}/login" method="post">
        <div class="form-group">
            <label>用户名:</label>
            <input type="text" name="name" required>
        </div>

        <div class="form-group">
            <label>密码:</label>
            <input type="password" name="password" required>
        </div>

        <div class="form-group">
            <label>用户类型:</label>
            <select name="typeId">
                <option value="0">普通用户</option>
                <option value="1">管理员</option>
            </select>
        </div>

        <button type="submit">登录</button>
        <div class="register-link">
            还没有账号？<a href="views/addUsers.jsp">立即注册</a>>
        </div>
    </form>
</div>
</body>
</html>
