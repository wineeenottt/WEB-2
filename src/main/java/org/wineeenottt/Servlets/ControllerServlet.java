package org.wineeenottt.Servlets;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.wineeenottt.Model.ResultHistoryManager;

import java.io.IOException;

@WebServlet("/controller")
public class ControllerServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        String update = request.getParameter("update");
//        if ("true".equals(update)) {
//            request.getRequestDispatcher("/controller/update").forward(request, response);
//            return;
//        }

        long startTime = System.nanoTime();
        request.setAttribute("startTime", startTime);

        String xStr = request.getParameter("x");
        String yStr = request.getParameter("y");
        String rStr = request.getParameter("r");

        if (xStr != null && !xStr.isEmpty() && yStr != null && !yStr.isEmpty() && rStr != null && !rStr.isEmpty()) {
            request.getRequestDispatcher("/controller/areacheck").forward(request, response);
        } else {
            request.setAttribute("results", ResultHistoryManager.getHistory(getServletContext()));
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/controller/clear").forward(request, response);
    }
}
