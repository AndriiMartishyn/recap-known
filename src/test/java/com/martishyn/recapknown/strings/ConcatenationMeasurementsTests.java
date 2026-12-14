package com.martishyn.recapknown.strings;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;
import java.util.Map;
import java.util.stream.Stream;

public class ConcatenationMeasurementsTests {

    private static final int EXPECTED_NUMBER_OF_LINES = 100_000;

    private static ConcatVsStringBuilderLogic concatVsStringBuilderLogic = new ConcatVsStringBuilderLogic();
    private static Map<Object, Long> concatValues;
    private static Map<Object, Long> stringBuilderValues;

    @BeforeAll
    public static void setUp(){
        concatVsStringBuilderLogic.setInitialLineToAggregate("TestLine");
        concatValues = concatVsStringBuilderLogic.measureConcatStringTimeAppendFor100KLines();
        stringBuilderValues = concatVsStringBuilderLogic.measureStringBuilderTimeAppendFor100KLines();
    }

    @TestFactory
    public Stream<DynamicTest> dynamicTests() {
        Map.Entry<Object, Long> singlePairFromConcat = concatValues.entrySet().iterator().next();
        Map.Entry<Object, Long> singlePairFromSb = stringBuilderValues.entrySet().iterator().next();
        final Object concatContent = singlePairFromConcat.getKey();
        final Object sbContent = singlePairFromSb.getKey();
        final long concatTime = singlePairFromConcat.getValue();
        final long sbTime = singlePairFromSb.getValue();
        long numberOfLinesWithConcat = concatContent.toString().lines().count();
        long numberOfLinesWithSb = sbContent.toString().lines().count();
        final DynamicTest dynamicTestForContent =
                verifyContentEquality(concatContent, sbContent);
        final DynamicTest dynamicTestForNumberOfLines =
                verifyNumberOfLines(numberOfLinesWithConcat, numberOfLinesWithSb);
        final DynamicTest dynamicTestForExecutionTime =
                verifyConcatIsSlower(concatTime, sbTime);
        return Stream.of(dynamicTestForContent, dynamicTestForNumberOfLines, dynamicTestForExecutionTime);
    }

    private static DynamicTest verifyContentEquality(Object concatContent, Object sbContent) {
        return DynamicTest.dynamicTest("Concat and StringBuilder produce equal content", () -> {
            Assertions.assertEquals(concatContent, sbContent.toString());
        });
    }

    private static DynamicTest verifyNumberOfLines(long numberOfLinesWithConcat, long numberOfLinesWithSb) {
        final String displayName = String.format("Line count | Concat %d lines | StringBuilder %d lines",
                numberOfLinesWithConcat, numberOfLinesWithSb);
        return DynamicTest.dynamicTest(displayName, () -> {
            Assertions.assertEquals(EXPECTED_NUMBER_OF_LINES, numberOfLinesWithConcat);
            Assertions.assertEquals(numberOfLinesWithConcat, numberOfLinesWithSb);
        });
    }

    private static DynamicTest verifyConcatIsSlower(long concatTime, long sbTime) {
        final String displayName = String.format("Concat is slower | Concat %d ms | StringBuilder %d ms",
                concatTime, sbTime);
        return DynamicTest.dynamicTest(displayName, () -> {
            Assertions.assertTrue(concatTime > sbTime);
        });
    }
}
