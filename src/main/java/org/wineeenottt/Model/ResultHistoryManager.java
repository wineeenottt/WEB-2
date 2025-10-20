package org.wineeenottt.Model;

import jakarta.servlet.ServletContext;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ResultHistoryManager {

    private static final String RESULTS_KEY = "results";

    @SuppressWarnings("unchecked")
    public static List<ResultLine> getHistory(ServletContext context) {
        Object attr = context.getAttribute(RESULTS_KEY);
        if (attr == null) {
            List<ResultLine> list = new CopyOnWriteArrayList<>();
            context.setAttribute(RESULTS_KEY, list);
            return list;
        }
        return (List<ResultLine>) attr;
    }

    public static void addResult(ServletContext context, ResultLine result) {
        getHistory(context).add(result);
    }

    public static void clearHistory(ServletContext context) {
        getHistory(context).clear();
    }
}

