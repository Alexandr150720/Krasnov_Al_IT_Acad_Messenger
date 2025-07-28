<%@ page contentType="text/html;charset=UTF-8"
pageEncoding="UTF-8"
language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <meta charset="utf-8">
    <title>Вход</title>
</head>
<body>
<h2>Вход</h2>
<form action="${pageContext.request.contextPath}/api/login" method="post">
    <input type="text" name="login" required placeholder="Логин"/><br/>
    <input type="password" name="password" required placeholder="Пароль"/><br/>
    <button type="submit">Войти</button>
</form>
<a href="${pageContext.request.contextPath}/ui/signup.jsp">Регистрация</a>
</body>
</html>