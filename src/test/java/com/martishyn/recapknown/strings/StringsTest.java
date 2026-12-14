package com.martishyn.recapknown.strings;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class StringsTest {
//Question? implementation + size + actual meaning of the pool

    @Test
    @DisplayName("1. Cached string have same reference")
    public void testStringAreEqualsWhenInCachedInPool(){
        String testString1 = "testString1";
        String testString2 = "testString1";
        Assertions.assertTrue(testString1 == testString2);
        Assertions.assertEquals(testString1, testString2);
    }

    @Test
    @DisplayName("2. Cached vs new operator same string literal with ==")
    public void testStringAreEqualsByMethodCallWhenInCachedInPool(){
        String testString1 = "testString1";
        String testString2 = new String("testString1");
        Assertions.assertFalse(testString1 == testString2);
    }

    @Test
    @DisplayName("3. Cached vs new operator same string literal with equals")
    public void testStringAreEqualsWithNewOperator(){
        String testString1 = "testString1";
        String testString2 = new String("testString1");
        Assertions.assertEquals(testString1, testString2);
    }

    @Test
    @DisplayName("4. Cached vs new operator with intern shoud be equals")
    public void testStringAreEqualsWithNewOperatorWhenInternedInPool(){
        String testString1 = "testString1";
        String testString2 = new String("testString1").intern();
        Assertions.assertTrue(testString1 == testString2);
    }

    @Test
    @DisplayName("5. Compiler should intern string on fly when joins them in 1 place")
    public void shouldInternStringWhenCompilerJoinsInConstantWhenJoinedInALiteral(){
        String testString1 = "testString1";
        Assertions.assertTrue("test" + "String1" == testString1);
    }

    @Test
    @DisplayName("6. Compiler should intern strings when join with final variable")
    public void shouldInternFinalConstantStringOnFly(){
        String testStringLiteral = "testString1";
        final String finalStringPart = "test";
        Assertions.assertTrue( finalStringPart + "String1" == testStringLiteral);
    }

    @Test
    @DisplayName("7. New object is created when runtime join")
    public void shouldNotInternNotFinalConstantStringOnFly(){
        String testStringLiteral = "testString1";
        String nonFinalStringPart = "test";
        Assertions.assertFalse( nonFinalStringPart + "String1" == testStringLiteral);
        Assertions.assertTrue( new String(nonFinalStringPart + "String1").intern() == testStringLiteral);
    }
}
