package ru.kaysiodl.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ru.kaysiodl.bean.ResultsBean;

import java.io.IOException;

@WebServlet(value = "/clear")
public class ClearServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();

        ResultsBean resultsBean = (ResultsBean) session.getAttribute("resultsBean");
        if (resultsBean != null) {
            resultsBean.clear();
        }

        resp.setStatus(HttpServletResponse.SC_OK);    }
}
