package by.it_academy.jd2.mk_jd2_111_25_7.servlet;

import by.it_academy.jd2.mk_jd2_111_25_7.service.StatisticService;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

//@WebServlet("/api/admin/statistics")
public class AdminStatisticServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            req.setAttribute("activeUserCount", StatisticService.getInstance().getActiveUserCount());
            req.setAttribute("totalUserCount", StatisticService.getInstance().getTotalUserCount());
            req.setAttribute("totalMessageCount", StatisticService.getInstance().getTotalMessageCount());
            req.getRequestDispatcher("/ui/admin/statistics.jsp").forward(req, resp);
        } catch (Exception e) {
            resp.sendError(500, "Ошибка получения статистики: " + e.getMessage());
        }
    }
}
