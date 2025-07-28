<%@ page contentType="text/html;charset=UTF-8"
pageEncoding="UTF-8"
language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <meta charset="utf-8">
    <title>Отправить сообщение</title>
</head>
<body>
<h2>Отправить сообщение</h2>
<form action="${pageContext.request.contextPath}/api/message" method="post">
    <input type="text" name="recipient" required placeholder="Кому (логин)"/><br/>
    <textarea name="text" required placeholder="Текст сообщения"></textarea><br/>
    <button type="submit">Отправить</button>
</form>
<a href="${pageContext.request.contextPath}/ui/user/chats.jsp">Мои сообщения</a>
</body>
</html>