package org.wineeenottt.Model;

import org.wineeenottt.Exception.InvalidParametersException;

import java.math.BigDecimal;
import java.util.Map;

public class ParserParameters {

    public static BigDecimal getX(Map<String, String> params) throws InvalidParametersException {
        if (!params.containsKey("x")) {
            throw new InvalidParametersException("Параметр X отсутствует");
        }

        BigDecimal x;
        try {
            x = new BigDecimal(params.get("x"));
        } catch (NumberFormatException e) {
            throw new InvalidParametersException("Параметр X должен быть числом");
        }

        if (!Validation.checkX(x)) {
            throw new InvalidParametersException("Параметр X вне диапазона [-2;2]");
        }

        return x;
    }

    public static BigDecimal getY(Map<String, String> params) throws InvalidParametersException {
        if (!params.containsKey("y")) {
            throw new InvalidParametersException("Параметр Y отсутствует");
        }

        BigDecimal y;
        try {
            y = new BigDecimal(params.get("y"));
        } catch (NumberFormatException e) {
            throw new InvalidParametersException("Параметр Y должен быть числом");
        }

        if (!Validation.checkY(y)) {
            throw new InvalidParametersException("Параметр Y вне диапазона [-5;5]");
        }

        return y;
    }

    public static BigDecimal getR(Map<String, String> params) throws InvalidParametersException {
        if (!params.containsKey("r")) {
            throw new InvalidParametersException("Параметр R отсутствует");
        }

        BigDecimal r;
        try {
            r = new BigDecimal(params.get("r"));
        } catch (NumberFormatException e) {
            throw new InvalidParametersException("Параметр R должен быть числом");
        }

        if (!Validation.checkR(r)) {
            throw new InvalidParametersException("Параметр R вне диапазона [1;3]");
        }

        return r;
    }
}
