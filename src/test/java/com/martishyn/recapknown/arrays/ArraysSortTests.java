package com.martishyn.recapknown.arrays;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

import java.util.Arrays;
import java.util.stream.Stream;

public class ArraysSortTests {

    @TestFactory
    public Stream<DynamicTest> arraysSortTests() {
        int[] firstArrayForTest = new int[]{-4, 4, 4, 2, 0, 0, -2};
        int[] emptyArray = new int[]{};
        int[] singleElementArray = new int[]{0};
        int[] arrayForRangeTest = new int[]{7, 2, 4, 3, 6, 1};
        DynamicTest arrayTest1 = DynamicTest.dynamicTest("Sorting array with duplicates and unsorted", () -> {
            Arrays.sort(firstArrayForTest);
            Assertions.assertArrayEquals(new int[]{-4, -2, 0, 0, 2, 4, 4}, firstArrayForTest);
        });
        DynamicTest arrayTest2 = DynamicTest.dynamicTest("Sorting empty array", () -> {
            Arrays.sort(emptyArray);
            Assertions.assertArrayEquals(new int[]{}, emptyArray);
        });
        DynamicTest arrayTest3 = DynamicTest.dynamicTest("Sorting single element array", () -> {
            Arrays.sort(singleElementArray);
            Assertions.assertArrayEquals(new int[]{0}, singleElementArray);
        });
        DynamicTest arrayTest4 = DynamicTest.dynamicTest("Sorting array with range sort", () -> {
            Arrays.sort(arrayForRangeTest, 0, arrayForRangeTest.length - 1);
            Assertions.assertArrayEquals(new int[]{2, 3, 4, 6, 7, 1}, arrayForRangeTest);

            int[] newArrayForRangeTest = new int[]{7, 2, 4, 3, 6, 1};
            Arrays.sort(newArrayForRangeTest, 0, newArrayForRangeTest.length / 2);
            Assertions.assertArrayEquals(new int[]{2, 4, 7, 3, 6, 1}, newArrayForRangeTest);

        });

        return Stream.of(arrayTest1, arrayTest2, arrayTest3, arrayTest4);
    }
}
