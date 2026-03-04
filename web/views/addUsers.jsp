<%--
  Created by IntelliJ IDEA.
  User: 39737
  Date: 2025/4/29
  Time: 13:04
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>用户注册</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/addUser.css"> <!-- 引入外部 CSS 文件，需确保路径正确 -->
</head>

<body>
<form id="bookForm" action="addUser" method="post"> <!-- action 需对应后端处理添加逻辑的 Servlet 路径 -->
    <h3>注册用户</h3>
    <input type="hidden" name="typeId" value="0">
    <label for="name">用户名:</label>
    <input type="text" id="name" name="name" required><br>
    <label for="password">密码:</label>
    <input type="text" id="password" name="password" required><br>
    <label for="email">邮件:</label>
    <input type="email" id="email" name="email" step="0.01" required><br>
    <input type="submit" value="注册">
</form>
</body>

</html>
