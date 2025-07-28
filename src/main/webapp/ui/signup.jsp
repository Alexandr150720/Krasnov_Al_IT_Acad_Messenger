<%@ page contentType="text/html;charset=UTF-8"
pageEncoding="UTF-8"
language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <meta charset="utf-8">
    <title>Регистрация</title>
</head>
<body>
<h2>Регистрация</h2>
<form action="${pageContext.request.contextPath}/api/user" method="post">
    <input type="text" name="login" required placeholder="Логин"/><br/>
    <input type="password" name="password" required placeholder="Пароль"/><br/>
    <input type="text" name="fullName" required placeholder="ФИО"/><br/>
    <input type="date" name="birthDate" required placeholder="Дата рождения"/><br/>
    <button type="submit">Зарегистрироваться</button>
</form>
<a href="${pageContext.request.contextPath}/ui/signin.jsp">Вход</a>
</body>
</html>