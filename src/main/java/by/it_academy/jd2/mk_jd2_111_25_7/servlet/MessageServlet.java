package by.it_academy.jd2.mk_jd2_111_25_7.servlet;

import by.it_academy.jd2.mk_jd2_111_25_7.core.ContextFactory;
import by.it_academy.jd2.mk_jd2_111_25_7.core.model.Message;
import by.it_academy.jd2.mk_jd2_111_25_7.core.model.User;
import by.it_academy.jd2.mk_jd2_111_25_7.repository.api.IMessageRepository;
import by.it_academy.jd2.mk_jd2_111_25_7.service.MessageService;
import by.it_academy.jd2.mk_jd2_111_25_7.service.api.IMessageService;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

//@WebServlet("/api/message")
public class MessageServlet extends HttpServlet {

    private final IMessageService messageService = ContextFactory.getBean(MessageService.class);

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/ui/signin.jsp");
            return;
        }
        try {
            List<Message> messages = messageService.getForUser(user.getLogin());
            req.setAttribute("messages", messages);
            req.getRequestDispatcher("/ui/user/chats.jsp").forward(req, resp);
        } catch (Exception e) {
            resp.sendError(500, "Ошибка получения сообщений: " + e.getMessage());
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/ui/signin.jsp");
            return;
        }
        try {
            String recipient = req.getParameter("recipient");
            String text = req.getParameter("text");
            Message msg = new Message.Builder()
                    .setSender(user.getLogin())
                    .setRecipient(recipient)
                    .setText(text)
                    .setSentAt(LocalDateTime.now())
                    .build();
            messageService.sendMessage(msg);
            resp.sendRedirect(req.getContextPath() + "/ui/user/message.jsp?success=1");
        } catch (Exception e) {
            resp.sendError(500, "Ошибка отправки сообщения: " + e.getMessage());
        }

    }

}
