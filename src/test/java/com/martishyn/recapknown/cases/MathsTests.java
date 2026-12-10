package com.martishyn.recapknown.cases;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

public class MathsTests {

    @Test
    public void shouldNotSumObviouslyBecauseOfPrecisionAbsence(){
        double a = 0.1;
        double b = 0.2;
        double sumWithoutPrecision = a + b;
        Assertions.assertTrue(sumWithoutPrecision != 0.3);
    }

    @Test
    public void shouldSumFloatingValuesWithoutAnyTrailingBits(){
        double a = 0.2;
        double b = 0.2;
        double sumWithoutPrecision = a + b;
        Assertions.assertTrue(sumWithoutPrecision ==0.4);
    }

    @Test
    public void shouldRoundFloatingNumbers(){
        double a = 0.1;
        double b = 0.2;
        double sumWithoutPrecision = a + b;
        final long round = Math.round(sumWithoutPrecision * 100) / 10;
        Assertions.assertTrue(round == 3);
    }

    @Test
    @DisplayName("Different rounding test on Bigdecimal")
    public void shouldRoundMoneyValueByProvidedValueWithBigDecimal(){
        double transactionA = 3.145;
        double transactionB = 4.44;
        BigDecimal a = new BigDecimal(transactionA);
        BigDecimal b = new BigDecimal(transactionB);
        BigDecimal sum = a.add(b);
         Assertions.assertEquals(BigDecimal.valueOf(7.59), sum.setScale(2, RoundingMode.HALF_UP));
        Assertions.assertEquals(BigDecimal.valueOf(8), sum.setScale(0, RoundingMode.HALF_DOWN));

    }
    
}
