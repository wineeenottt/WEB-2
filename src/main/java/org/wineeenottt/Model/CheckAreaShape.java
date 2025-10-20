package org.wineeenottt.Model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CheckAreaShape {

    private static final BigDecimal HALF = BigDecimal.valueOf(2);
    private static final BigDecimal ZERO = BigDecimal.ZERO;

    public static boolean areaRectangle(BigDecimal x, BigDecimal r, BigDecimal y) {
        //( x >= 0 ) && ( y >= 0 ) && ( x <= r  ) && (y <= r/2);
        BigDecimal halfR = r.divide(HALF, 10, RoundingMode.HALF_UP);
        return x.compareTo(ZERO) >= 0 &&
                x.compareTo(r) <= 0 &&
                y.compareTo(ZERO) >= 0 &&
                y.compareTo(halfR) <= 0;
    }

    public static boolean areaCircle(BigDecimal x, BigDecimal r, BigDecimal y) {
        //(x <= 0 && y >= 0) && (Math.pow(x, 2) + Math.pow(y,2) <= Math.pow(r, 2));
        if (x.compareTo(ZERO) <= 0 && y.compareTo(ZERO) >= 0) {
            BigDecimal xSquared = x.pow(2);
            BigDecimal ySquared = y.pow(2);
            BigDecimal sumSquared = xSquared.add(ySquared);
            return sumSquared.compareTo(r.pow(2)) <= 0;
        }
        return false;
    }

    public static boolean areaTriangle(BigDecimal x, BigDecimal r, BigDecimal y) {
        // (x <= 0 && y <= 0) && ( y >= -x - r/2);
        if (x.compareTo(BigDecimal.ZERO) <= 0 && y.compareTo(BigDecimal.ZERO) <= 0) {
            BigDecimal halfR = r.divide(BigDecimal.valueOf(2), 10, RoundingMode.HALF_UP);
            BigDecimal boundary = x.negate().subtract(halfR);
            return y.compareTo(boundary) >= 0;
        }
        return false;
    }

    public static boolean areaCheck(BigDecimal x, BigDecimal r, BigDecimal y) {
        return areaRectangle(x, r, y) || areaCircle(x, r, y) || areaTriangle(x, r, y);
    }
}