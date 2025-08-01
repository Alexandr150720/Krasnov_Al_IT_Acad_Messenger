package by.it_academy.jd2.mk_jd2_111_25_7.servlet;

import by.it_academy.jd2.mk_jd2_111_25_7.core.ContextFactory;
import by.it_academy.jd2.mk_jd2_111_25_7.core.model.User;
import by.it_academy.jd2.mk_jd2_111_25_7.service.UserService;
import by.it_academy.jd2.mk_jd2_111_25_7.service.api.IUserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

//@WebServlet("/api/login")
public class LoginServlet extends HttpServlet {

    private final IUserService userService = ContextFactory.getBean(UserService.class);

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            String login = req.getParameter("login");
            String password = req.getParameter("password");
            User user = userService.authenticate(login, password);
            if (user != null) {
                req.getSession().setAttribute("user", user);
                resp.sendRedirect(req.getContextPath());
            } else {
                resp.sendError(401, "Неверный логин или пароль");
            }
        } catch (Exception e) {
            resp.sendError(500, "Ошибка входа: " + e.getMessage());
        }
    }
}
