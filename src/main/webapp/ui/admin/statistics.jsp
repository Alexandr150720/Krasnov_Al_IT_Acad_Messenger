<%@ page contentType="text/html;charset=UTF-8"
pageEncoding="UTF-8"
language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <meta charset="utf-8">
    <title>Статистика</title>
</head>
<body>
<h2>Статистика</h2>
<ul>
    <li>Активных пользователей: ${activeUserCount}</li>
    <li>Всего пользователей: ${totalUserCount}</li>
    <li>Всего сообщений: ${totalMessageCount}</li>
</ul>
<a href="${pageContext.request.contextPath}/">Главная</a>
</body>
</html>