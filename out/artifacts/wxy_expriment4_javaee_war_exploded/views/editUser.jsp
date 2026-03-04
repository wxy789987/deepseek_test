<%@ page import="com.pojo.User" %>
<%@ page import="com.service.UserService" %>
<%@ page import="com.service.UserServiceImpl" %><%--
  Created by IntelliJ IDEA.
  User: 39737
  Date: 2025/4/29
  Time: 13:05
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Edit User</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/editUser.css"> <!-- 引入外部CSS文件，需保证路径正确 -->
</head>
<body>
<form id="editBookForm" action="edit" method="post">
  <input type="hidden" name="id" value=${user.id}>
  <input type="hidden" name="typeId" value=${user.typeId}>
  <h3>编辑用户信息</h3>
  <label for="name">用户名:</label>
  <input type="text" id="name" name="name" value=${user.name} required><br>
  <label for="password">密码:</label>
  <input type="password" id="password" name="password" value="${user.password}">
  <label for="email">邮箱</label>
  <input type="email" id="email" name="email" value=${user.email} required><br>
  <input type="submit" value="更新信息">
</form>
</body>

</html>
