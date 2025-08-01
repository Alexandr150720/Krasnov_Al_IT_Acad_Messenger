<%@ page contentType="text/html;charset=UTF-8"
pageEncoding="UTF-8"
language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page import="by.it_academy.jd2.mk_jd2_111_25_7.core.model.Message" %>
<%@ page import="java.util.List" %>

<html>
<head>
    <meta charset="utf-8">
    <title>Мои сообщения</title>
</head>
<body>
<h2>Мои сообщения</h2>
<table border="1">
    <tr><th>Дата/время</th><th>От кого</th><th>Текст</th></tr>
    <%
        List<Message> messages = (List<Message>) request.getAttribute("messages");
        if (messages != null) {
            for (Message msg : messages) {
    %>
    <tr>
        <td><%= msg.getSentAt() %></td>
        <td><%= msg.getSender() %></td>
        <td><%= msg.getText() %></td>
    </tr>
    <%
            }
        }
    %>
</table>
<a href="${pageContext.request.contextPath}/ui/user/message.jsp">Отправить сообщение</a>
</body>
</html>