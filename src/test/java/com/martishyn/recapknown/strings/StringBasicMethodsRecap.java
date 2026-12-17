package com.martishyn.recapknown.strings;

import io.micrometer.common.util.StringUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

import java.util.Arrays;
import java.util.Map;
import java.util.StringJoiner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StringBasicMethodsRecap {

    @TestFactory
    public Stream<DynamicTest> differentSplitTests() {
        var firstValue = "a,b,c";
        var secondValue = "a,b,,c,,";
        var thirdValue = "a,b,,c,,,";
        var forthValue = "key=value=more";
        var fifthValue = "1.2.3";
        var sixthValue = "one   two  \t  " +
                "three";
        DynamicTest split1 = DynamicTest.dynamicTest("split by coma", () -> {
            final String[] split = firstValue.split(",");
            Assertions.assertArrayEquals(new String[]{"a", "b", "c"}, split);
        });
        DynamicTest split2 = DynamicTest.dynamicTest("split by coma without trailing delimiters by default", () -> {
            final String[] split = secondValue.split(",");
            Assertions.assertArrayEquals(new String[]{"a", "b", "", "c"}, split);
        });
        DynamicTest split3 = DynamicTest.dynamicTest("split by coma with limit parameter", () -> {
            final String[] split = thirdValue.split(",", -1);
            Assertions.assertArrayEquals(new String[]{"a", "b", "", "c", "", "", ""}, split);
        });
        DynamicTest split4 = DynamicTest.dynamicTest("split into 2 parts", () -> {
            final String[] split = forthValue.split("=", 2);
            Assertions.assertArrayEquals(new String[]{"key", "value=more"}, split);
        });
        DynamicTest split5 = DynamicTest.dynamicTest("split by dot", () -> {
            final String[] split = fifthValue.split("\\.");
            Assertions.assertArrayEquals(new String[]{"1", "2", "3"}, split);
        });
        DynamicTest split6 = DynamicTest.dynamicTest("split by any whitespace", () -> {
            final String[] split = sixthValue.split("\\s+");
            Assertions.assertArrayEquals(new String[]{"one", "two", "three"}, split);
        });
        return Stream.of(split1, split2, split3, split4, split5, split6);
    }

    @TestFactory
    public Stream<DynamicTest> repeatTests() {
        final Map.Entry<String, Integer> firstPairEntry = Map.entry("ab", 3);
        final Map.Entry<String, Integer> secondPairEntry = Map.entry("-", 0);
        DynamicTest repeat1 = DynamicTest.dynamicTest("repeat() 3 times", () -> {
            final String repeatedResult = firstPairEntry.getKey().repeat(firstPairEntry.getValue());
            Assertions.assertEquals("ababab", repeatedResult);
        });
        DynamicTest repeat2 = DynamicTest.dynamicTest("repeat() 0 times return empty string", () -> {
            final String repeatedResult = secondPairEntry.getKey().repeat(secondPairEntry.getValue());
            Assertions.assertEquals("", repeatedResult);
        });
        DynamicTest repeat3 = DynamicTest.dynamicTest("repeat() < 0  times throws exception", () -> {
            Assertions.assertThrows(IllegalArgumentException.class, () -> {
                secondPairEntry.getKey().repeat(-1);
            });
        });
        return Stream.of(repeat1, repeat2, repeat3);
    }

    @TestFactory
    public Stream<DynamicTest> joiningStringsTests() {
        String[] toJointString = new String[]{"a", "b", "c"};
        DynamicTest joinTest1 = DynamicTest.dynamicTest("join with comma and char sequence", () -> {
            final String repeatedResult = String.join(",", toJointString);
            Assertions.assertEquals("a,b,c", repeatedResult);
        });
        DynamicTest joinTest2 =
                DynamicTest.dynamicTest("join with comma and char sequence and wrap in array", () -> {
                    String join1 = Arrays.stream(toJointString)
                            .collect(Collectors.joining(",", "[", "]"));

                    StringJoiner join2 = new StringJoiner(",", "[", "]");
                    join2.add("a");
                    join2.add("b");
                    join2.add("c");
                    Assertions.assertEquals("[a,b,c]", join1);
                    Assertions.assertEquals("[a,b,c]", join2.toString());
                });
        return Stream.of(joinTest1, joinTest2);
    }

    @TestFactory
    public Stream<DynamicTest> whiteSpacesStringsTests() {
        String string = '\u2001'+"String    with    space"+ '\u2001';
        String emptyString = "";
        String stringWithSpaces = "    ";
        String nullString = null;
        DynamicTest trimVsStripTest = DynamicTest.dynamicTest("Trim doesn't remove unicode space ('u2001' as space)", () -> {
            final String trim = string.trim();
            final String strip = string.strip();
            final String stringTrailing = string.stripTrailing();
            final String stripLeading = string.stripLeading();
            Assertions.assertEquals('\u2001'+"String    with    space"+ '\u2001', trim);
            Assertions.assertEquals("String    with    space", strip);
            Assertions.assertEquals('\u2001'+ "String    with    space", stringTrailing);
            Assertions.assertEquals("String    with    space"+ '\u2001', stripLeading);
        });
        DynamicTest emptyVsBlankTests = DynamicTest.dynamicTest("Empty and Blank recap", () -> {
            Assertions.assertTrue(emptyString.isEmpty());
            Assertions.assertFalse(stringWithSpaces.isEmpty());
            Assertions.assertTrue(emptyString.isBlank());
            Assertions.assertTrue(stringWithSpaces.isBlank());
            Assertions.assertTrue(StringUtils.isBlank(nullString));
        });
        return Stream.of(trimVsStripTest, emptyVsBlankTests);
    }
}
