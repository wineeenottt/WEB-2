//package org.wineeenottt.Servlets;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.wineeenottt.Model.CheckAreaShape;
//import org.wineeenottt.Model.ParserParameters;
//
//import java.io.IOException;
//import java.math.BigDecimal;
//import java.util.HashMap;
//import java.util.Map;
//
//@WebServlet("/controller/update")
//public class UpdateGraphServlet extends HttpServlet {
//
//    @Override
//   protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        Map<String, String> params = new HashMap<>();
//        params.put("x", request.getParameter("x"));
//        params.put("y", request.getParameter("y"));
//        params.put("r", request.getParameter("r"));
//
//        try {
//            BigDecimal x = ParserParameters.getX(params);
//            BigDecimal y = ParserParameters.getY(params);
//            BigDecimal r = ParserParameters.getR(params);
//
//            boolean isHit = CheckAreaShape.areaCheck(x, r, y);
//            response.setContentType("application/json");
//            response.getWriter().write("{\"isHit\": " + isHit + "}");
//        } catch (Exception e) {
//            response.sendError(HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
//        }
//    }
//}
