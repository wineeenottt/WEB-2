package org.wineeenottt.Model;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class ResultLine {
    private BigDecimal x;
    private BigDecimal y;
    private BigDecimal r;
    private double executionTime;
    private String nowTime;
    private boolean isHit;

    public ResultLine(BigDecimal x, BigDecimal y, BigDecimal r, double executionTime, String nowTime, boolean isHit) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.executionTime = executionTime;
        this.nowTime = nowTime;
        this.isHit = isHit;
    }
}
