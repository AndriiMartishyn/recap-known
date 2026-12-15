package com.martishyn.recapknown.strings;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

import java.util.stream.Stream;

public class StringSplitMethodTests {

    @TestFactory
    public Stream<DynamicTest> stringsShouldBeEqual() {
        var firstValue = "a,b,c";
        var secondValue = "a,b,,c,,";
        var thirdValue = "a,b,,c,,,";
        var forthValue = "key=value=more";
        var fifthValue = "1.2.3";
        var sixthValue = "one   two  \t  " +
                "three";
        DynamicTest split1 =  DynamicTest.dynamicTest("split by coma", () -> {
            final String[] split = firstValue.split(",");
            Assertions.assertArrayEquals(new String[]{"a", "b", "c"}, split);
        });
        DynamicTest split2 =  DynamicTest.dynamicTest("split by coma without trailing delimiters by default", () -> {
            final String[] split = secondValue.split(",");
            Assertions.assertArrayEquals(new String[]{"a", "b", "","c"}, split);
        });
        DynamicTest split3 =  DynamicTest.dynamicTest("split by coma with limit parameter", () -> {
            final String[] split = thirdValue.split(",", -1);
            Assertions.assertArrayEquals(new String[]{"a", "b", "","c", "", "", ""}, split);
        });
        DynamicTest split4 =  DynamicTest.dynamicTest("split into 2 parts", () -> {
            final String[] split = forthValue.split("=", 2);
            Assertions.assertArrayEquals(new String[]{"key", "value=more"}, split);
        });
        DynamicTest split5 =  DynamicTest.dynamicTest("split by dot", () -> {
            final String[] split = fifthValue.split("\\.");
            Assertions.assertArrayEquals(new String[]{"1", "2", "3"}, split);
        });
        DynamicTest split6 =  DynamicTest.dynamicTest("split by any whitespace", () -> {
            final String[] split = sixthValue.split("\\s+");
            Assertions.assertArrayEquals(new String[]{"one", "two", "three"}, split);
        });
        return Stream.of(split1, split2, split3, split4, split5, split6);
    }
}
