<%@ page contentType="text/html;charset=UTF-8"
pageEncoding="UTF-8"
language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page import="by.it_academy.jd2.mk_jd2_111_25_7.core.model.User" %>

<%
    User user = (User) session.getAttribute("user");
%>
<html>
<head>
    <meta charset="utf-8">
    <title>Главная</title>
</head>
<body>
<h2>Главная страница</h2>
<% if (user == null) { %>
    <a href="${pageContext.request.contextPath}/ui/signin.jsp">Вход</a> |
    <a href="${pageContext.request.contextPath}/ui/signup.jsp">Регистрация</a>
<% } else { %>
    <p>Здравствуйте, <%= user.getFullName() %>!</p>
    <a href="${pageContext.request.contextPath}/ui/user/message.jsp">Отправить сообщение</a> |
    <a href="${pageContext.request.contextPath}/api/message">Мои сообщения</a>
    <% if ("admin".equals(user.getRole().getUserRole())) { %>
        | <a href="${pageContext.request.contextPath}/api/admin/statistics">Статистика</a>
    <% } %>
<% } %>
</body>
</html>