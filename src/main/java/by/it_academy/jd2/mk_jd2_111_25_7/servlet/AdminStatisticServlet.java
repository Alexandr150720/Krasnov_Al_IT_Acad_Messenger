package by.it_academy.jd2.mk_jd2_111_25_7.servlet;

import by.it_academy.jd2.mk_jd2_111_25_7.core.ContextFactory;
import by.it_academy.jd2.mk_jd2_111_25_7.service.StatisticService;
import by.it_academy.jd2.mk_jd2_111_25_7.service.api.IStatisticService;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

//@WebServlet("/api/admin/statistics")
public class AdminStatisticServlet extends HttpServlet {

    private final IStatisticService statisticService = ContextFactory.getBean(StatisticService.class);

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            req.setAttribute("activeUserCount", statisticService.getActiveUserCount());
            req.setAttribute("totalUserCount", statisticService.getTotalUserCount());
            req.setAttribute("totalMessageCount", statisticService.getTotalMessageCount());
            req.getRequestDispatcher("/ui/admin/statistics.jsp").forward(req, resp);
        } catch (Exception e) {
            resp.sendError(500, "Ошибка получения статистики: " + e.getMessage());
        }
    }
}
