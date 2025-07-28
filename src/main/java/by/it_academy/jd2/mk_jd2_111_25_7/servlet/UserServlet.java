package by.it_academy.jd2.mk_jd2_111_25_7.servlet;

import by.it_academy.jd2.mk_jd2_111_25_7.model.User;
import by.it_academy.jd2.mk_jd2_111_25_7.model.UserRole;
import by.it_academy.jd2.mk_jd2_111_25_7.service.UserService;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;

//@WebServlet("/api/user")
public class UserServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        try {
            String login = req.getParameter("login");
            String password = req.getParameter("password");
            String fullName = req.getParameter("fullName");
            String birthDateStr = req.getParameter("birthDate");
            LocalDateTime birthDate = LocalDate.parse(birthDateStr).atStartOfDay();

            User user = new User.Builder()
                    .setLogin(login)
                    .setPassword(password)
                    .setFullName(fullName)
                    .setBirthDate(birthDate)
                    .setRegInDate(LocalDateTime.now())
                    .setRole(UserRole.USER)
                    .build();

            boolean success = UserService.getInstance().register(user);
            if (success) {
                resp.sendRedirect(req.getContextPath() + "/ui/signin.jsp");
            } else {
                resp.sendError(400, "Пользователь с таким логином уже существует");
            }
        } catch (Exception e) {
            resp.sendError(500, "Ошибка регистрации" + e.getMessage());
        }
    }
}
