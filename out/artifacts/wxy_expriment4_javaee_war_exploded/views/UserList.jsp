<%@ page import="com.pojo.User" %>
<%@ page import="java.util.List" %>
<%@ page import="com.pojo.User" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <title>用户管理</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/UserList.css">
</head>
<body>
<h2>用户管理</h2>
<table>
  <tr>
    <th>ID</th>
    <th>用户名</th>
    <th>email</th>
    <th>操作</th>
  </tr>
  <!-- 这里图书数据存储在名为books的List集合中，通过EL表达式和JSTL标签遍历展示 -->
  <%
    // 获取请求属性
    List<User> users = (List<User>) request.getAttribute("users");
    if (users != null) {
      for (User user : users) {
  %>
  <tr>
  <td><%=user.getId()%></td>
  <td><%=user.getName()%></td>
  <td><%=user.getEmail()%></td>
    <td>
      <form action="delete" method="post" style="display: inline;">
        <input type="hidden" name="id" value="<%= user.getId() %>">
        <button type="submit" style="background: none; border: none; color: #007BFF; text-decoration: underline; cursor: pointer;">
          删除
        </button>
      </form>
  </td>
  </tr>
  <%
      }
    }
  %>
    </tr>
</table>
</body>

</html>