package org.wineeenottt.Servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.wineeenottt.Exception.InvalidParametersException;
import org.wineeenottt.Model.CheckAreaShape;
import org.wineeenottt.Model.ParserParameters;
import org.wineeenottt.Model.ResultHistoryManager;
import org.wineeenottt.Model.ResultLine;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/controller/areacheck")
public class AreaCheckServlet extends HttpServlet {

    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final double NANOS_TO_MILLIS = 1_000_000.0;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Map<String, String> params = new HashMap<>();
        params.put("x", request.getParameter("x"));
        params.put("y", request.getParameter("y"));
        params.put("r", request.getParameter("r"));

        try {
            BigDecimal x = ParserParameters.getX(params);
            BigDecimal y = ParserParameters.getY(params);
            BigDecimal r = ParserParameters.getR(params);

            boolean isHit = CheckAreaShape.areaCheck(x, r, y);

            long startTime = (long) request.getAttribute("startTime");
            long endTime = System.nanoTime();
            double executionTime = (endTime - startTime) / NANOS_TO_MILLIS;

            String nowTime = LocalTime.now().format(TIME_FORMATTER);

            ResultLine resultLine = new ResultLine(x, y, r, executionTime, nowTime, isHit);
            ResultHistoryManager.addResult(getServletContext(), resultLine);

            request.setAttribute("results", ResultHistoryManager.getHistory(getServletContext()));
            request.getRequestDispatcher("/result.jsp").forward(request, response);

        } catch (InvalidParametersException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        } catch (Exception e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        }
    }
}