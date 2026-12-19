package com.martishyn.recapknown.strings;

import io.micrometer.common.util.StringUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

import javax.xml.xpath.XPathEvaluationResult;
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
        String string = '\u2001' + "String    with    space" + '\u2001';
        String emptyString = "";
        String stringWithSpaces = "    ";
        String nullString = null;
        DynamicTest trimVsStripTest = DynamicTest.dynamicTest("Trim doesn't remove unicode space ('u2001' as space)", () -> {
            final String trim = string.trim();
            final String strip = string.strip();
            final String stringTrailing = string.stripTrailing();
            final String stripLeading = string.stripLeading();
            Assertions.assertEquals('\u2001' + "String    with    space" + '\u2001', trim);
            Assertions.assertEquals("String    with    space", strip);
            Assertions.assertEquals('\u2001' + "String    with    space", stringTrailing);
            Assertions.assertEquals("String    with    space" + '\u2001', stripLeading);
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

    @TestFactory
    public Stream<DynamicTest> searchAndExtractStringsTests() {
        String toSearchIn = "hello world";
        String extensionInput = "file.tar.gz";
        DynamicTest searchString = DynamicTest.dynamicTest("IndexOf operations on string", () -> {
            Assertions.assertEquals(4, toSearchIn.indexOf("o"));
            Assertions.assertEquals(7, toSearchIn.lastIndexOf("o"));
            Assertions.assertEquals(-1, toSearchIn.indexOf("xyz"));
        });
        DynamicTest substring = DynamicTest.dynamicTest("Should substring a word", () -> {
            Assertions.assertEquals("world", toSearchIn.substring(6, 11));
        });
        DynamicTest substring2 = DynamicTest.dynamicTest("Should substring a word", () -> {
            final int lastDotPosition = extensionInput.lastIndexOf(".");
            Assertions.assertEquals("gz", extensionInput.substring(lastDotPosition + 1));
        });
        return Stream.of(searchString, substring, substring2);
    }

    @TestFactory
    public Stream<DynamicTest> replaceAndTransformStringsTests() {
        String replaceFirst = "a.b.c";
        String replaceDate = "2026-12-15";
        String wordToReverse = "World";
        String wordToFindSymbolsIn = "banana";
        String wordToCapitalize = "java string recap";
        DynamicTest replaceTest = DynamicTest.dynamicTest("Should replaced dots with slash", () -> {
            Assertions.assertEquals("a/b/c", replaceFirst.replace(".", "/"));
        });
        DynamicTest replaceAllTest = DynamicTest.dynamicTest("Should replaced all with slash as per regex", () -> {
            Assertions.assertEquals("/////", replaceFirst.replaceAll(".", "/"));
        });
        DynamicTest reformatWithGroupsTests = DynamicTest.dynamicTest("Should reformat a date for another format", () -> {
            Assertions.assertEquals("2026/12/15", replaceDate.replaceAll("\\-", "/"));
        });
        DynamicTest reverseWithoutLoopTest = DynamicTest.dynamicTest("Should reverse a word without a loop", () -> {
            StringBuilder stringBuilder = new StringBuilder(wordToReverse);
            final StringBuilder reverse = stringBuilder.reverse();
            Assertions.assertEquals("dlroW", reverse.toString());
        });
        DynamicTest shouldCountSymbolsTest = DynamicTest.dynamicTest("Should count 'a' in 'banana' word", () -> {
            final long count = wordToFindSymbolsIn.chars()
                    .filter(c -> c == 'a')
                    .count();
            Assertions.assertEquals(3, count);
        });
        DynamicTest shouldCapitalizeTest = DynamicTest.dynamicTest("Should capitalize word with join/split/substring", () -> {
            final String[] split = wordToCapitalize.split(" ");
            final String capitalizedString = Arrays.stream(split)
                    .map(part -> {
                        final String firstLetter = part.substring(0, 1).toUpperCase();
                        final String secondPart = part.substring(1);
                        return firstLetter.concat(secondPart);
                    }).collect(Collectors.joining(" "));
            Assertions.assertEquals("Java String Recap", capitalizedString);
        });
        return Stream.of(replaceTest, replaceAllTest, reformatWithGroupsTests, reverseWithoutLoopTest, shouldCountSymbolsTest, shouldCapitalizeTest);
    }

    @TestFactory
    public Stream<DynamicTest> compareToTests() {
        DynamicTest compareToSignTest = DynamicTest.dynamicTest("\"apple\".compareTo(\"banana\") < 0 → apple goes first", () -> {
            Assertions.assertTrue("apple".compareTo("banana") < 0);
            Assertions.assertTrue("banana".compareTo("apple") > 0);
            Assertions.assertEquals(0, "apple".compareTo("apple"));
        });
        DynamicTest compareToCharDifferenceTest = DynamicTest.dynamicTest("\"apple\".compareTo(\"banana\") = 'a' - 'b' = -1", () -> {
            Assertions.assertEquals('a' - 'b', "apple".compareTo("banana"));
            Assertions.assertEquals(-1, "apple".compareTo("banana"));
        });
        DynamicTest compareToCaseTest = DynamicTest.dynamicTest("\"b\".compareTo(\"B\") = 'b' - 'B' = 98 - 66 = 32 → uppercase goes first", () -> {
            Assertions.assertTrue("b".compareTo("B") > 0);
            Assertions.assertEquals(32, "b".compareTo("B"));
        });
        DynamicTest compareToPrefixTest = DynamicTest.dynamicTest("\"app\".compareTo(\"apple\") = length difference 3 - 5 = -2", () -> {
            Assertions.assertEquals(-2, "app".compareTo("apple"));
        });
        DynamicTest compareToIgnoreCaseTest = DynamicTest.dynamicTest("\"b\".compareToIgnoreCase(\"B\") = 0", () -> {
            Assertions.assertEquals(0, "b".compareToIgnoreCase("B"));
        });
        return Stream.of(compareToSignTest, compareToCharDifferenceTest, compareToCaseTest, compareToPrefixTest, compareToIgnoreCaseTest);
    }

    @TestFactory
    public Stream<DynamicTest> concatenationOrderTests() {
        DynamicTest stringFirstTest = DynamicTest.dynamicTest("\"a\" + 1 + 2 → a12, string first makes every + a concatenation", () -> {
            Assertions.assertEquals("a12", "a" + 1 + 2);
        });
        DynamicTest numbersFirstTest = DynamicTest.dynamicTest("1 + 2 + \"a\" → 3a, numbers are added until a string appears", () -> {
            Assertions.assertEquals("3a", 1 + 2 + "a");
        });
        DynamicTest parenthesesTest = DynamicTest.dynamicTest("\"a\" + (1 + 2) → a3, parentheses are evaluated first", () -> {
            Assertions.assertEquals("a3", "a" + (1 + 2));
        });
        DynamicTest charsTest = DynamicTest.dynamicTest("'a' + 'b' + \"c\" → 195c, chars are added as numbers", () -> {
            Assertions.assertEquals("195c", 'a' + 'b' + "c");
        });
        return Stream.of(stringFirstTest, numbersFirstTest, parenthesesTest, charsTest);
    }
}
