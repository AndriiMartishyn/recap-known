package com.martishyn.recapknown.primitives;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class IntegerTests {

    @Test
    public void shouldOverflowMaxIntegerNumber(){
        int baseValue = Integer.MAX_VALUE + 1;
        Assertions.assertEquals(Integer.MIN_VALUE, baseValue);
    }

    @Test
    public void shouldOverflowMinIntegerNumber(){
        int baseValue = Integer.MIN_VALUE - 1;
        Assertions.assertEquals(Integer.MAX_VALUE, baseValue);
    }


    @Test
    public void shouldOverflowMaxIntegerNumberByParticularNumber(){
        int baseValue = Integer.MAX_VALUE;
        int valueToAdd = 100;
        int expectedValue = -2147483549;
        int actualValue = baseValue + valueToAdd; //2147483648 + 99
        Assertions.assertEquals(expectedValue, actualValue);
    }

    @Test
    @DisplayName("Integer cache -128 to +127 when comparing by reference")
    public void shouldCacheIntegerValueInAPool(){
        Integer valueInCache1 =  127;
        Integer valueInCache2 =  127;
        Assertions.assertTrue(valueInCache1 == valueInCache2);
    }

    @Test
    @DisplayName("Values outside int cache")
    public void shouldNotCacheIntegerValueInAPool(){
        Integer valueInCache1 =  128;
        Integer valueInCache2 =  128;
        Assertions.assertTrue(valueInCache1 != valueInCache2);
    }

}
