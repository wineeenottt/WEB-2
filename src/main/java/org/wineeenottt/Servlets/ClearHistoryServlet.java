package org.wineeenottt.Servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.wineeenottt.Model.ResultHistoryManager;

import java.io.IOException;


@WebServlet("/controller/clear")
public class ClearHistoryServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        ResultHistoryManager.clearHistory(getServletContext());
        request.getRequestDispatcher("/result.jsp").forward(request, response);
    }
}
