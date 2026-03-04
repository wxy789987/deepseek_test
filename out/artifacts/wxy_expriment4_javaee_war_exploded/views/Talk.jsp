<%@ page import="com.pojo.User" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>DeepSeek AI 聊天助手</title>
</head>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/talk.css"> <!-- 引入外部 CSS 文件，需确保路径正确 -->

<%
    User user = (User) request.getAttribute("user");

    // 从Session中获取对话历史，如果不存在则创建新的列表
    List<String[]> conversationHistory = (List<String[]>) session.getAttribute("conversationHistory");
    if (conversationHistory == null) {
        conversationHistory = new ArrayList<>();
        session.setAttribute("conversationHistory", conversationHistory);
    }

    // 处理新消息并添加到对话历史
    String userContent = request.getParameter("content");
    String aiResponse = (String) request.getAttribute("response");

    if (userContent != null && !userContent.isEmpty() && aiResponse != null && !aiResponse.isEmpty()) {
        // 添加用户消息到对话历史 [角色, 内容]
        conversationHistory.add(new String[]{"user", userContent});
        // 添加AI回复到对话历史
        conversationHistory.add(new String[]{"ai", aiResponse});
    }
%>
<a href="editShow?id=<%= user.getId() %>">编辑</a>
<body>
<div class="container">
    <h2>DeepSeek AI 聊天助手</h2>

    <%-- 错误提示 --%>
    <% if (request.getAttribute("error") != null) { %>
    <div class="error"><%= request.getAttribute("error") %></div>
    <% } %>

    <div class="chat-container">
        <div class="chat-history">
            <%-- 显示完整对话历史 --%>
            <% for (String[] message : conversationHistory) {
                String role = message[0];
                String content = message[1];
            %>
            <div class="message <%= role.equals("user") ? "user-message" : "ai-message" %>">
                <p><%= content %></p>
            </div>
            <% } %>
        </div>

        <form action="${pageContext.request.contextPath}/chat" method="post" class="input-area">

            <input type="text" name="content" placeholder="请输入问题..." required
                   style="width: 400px; height: 40px; padding: 10px;">
            <button type="submit">发送</button>
        </form>
    </div>
</div>
</body>
</html>