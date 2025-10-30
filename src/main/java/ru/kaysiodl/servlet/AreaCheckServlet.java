package ru.kaysiodl.servlet;

import com.google.gson.Gson;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import ru.kaysiodl.check.HitChecker;
import ru.kaysiodl.response.Result;
import ru.kaysiodl.bean.ResultsBean;

import java.io.IOException;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/check")
public class AreaCheckServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession();
        ResultsBean resultsBean = (ResultsBean) session.getAttribute("resultsBean");
        if (resultsBean == null) {
            resultsBean = new ResultsBean();
            session.setAttribute("resultsBean", resultsBean);
        }
        try {
            double x = Double.parseDouble(req.getParameter("x"));
            double y = Double.parseDouble(req.getParameter("y"));
            String[] rValues = req.getParameterValues("r");

            List<Result> results = new ArrayList<>();
            for (String rValue : rValues) {
                double r = Double.parseDouble(rValue);
                Long startTime = System.nanoTime();
                boolean hit = HitChecker.checkHit(x, y, r);
                Long endTime = System.nanoTime();

                results.add(Result
                        .builder()
                        .x(x)
                        .y(y)
                        .r(r)
                        .hit(hit)
                        .currentTime(String.valueOf(LocalTime.now(ZoneId.of("Europe/Moscow"))
                                .withNano(0)))
                        .time(String.format("%.3f ms", (endTime - startTime) / 1_000_000.0)).build());
            }
            for(Result result : results) {
                resultsBean.addResult(result);
                session.setAttribute("resultsBean", resultsBean);
            }

            resp.setContentType("application/json");
            resp.setCharacterEncoding("UTF-8");
            resp.getWriter().write(new Gson().toJson(results));
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,  e.getMessage());
        }
    }
}
