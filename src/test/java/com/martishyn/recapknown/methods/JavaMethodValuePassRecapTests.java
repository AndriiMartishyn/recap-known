package com.martishyn.recapknown.methods;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class JavaMethodValuePassRecapTests {

    @Test
    public void javaPassPrimitiveMethodByValueShouldLeaveTheOriginValueUntouched() {
        int valueBefore = 5;
        TestClass.modifyValue(valueBefore);
        Assertions.assertEquals(5, valueBefore);
    }

    @Test
    public void javaPassObjectShouldModifyPassedObjectBecauseRefIsCopiedInStack() {
        int valueBefore = 5;
        TestClass testClass = new TestClass(1);

        TestClass.modifyValue(testClass, valueBefore);

        Assertions.assertEquals(5, testClass.getTestAttribute());
    }

    @Test
    @DisplayName("java new() passed by value makes 2 objects instead of changing the original")
    public void javaPassObjectShouldCreateNewObjectWhenCreatingNewInstance() {
        TestClass testClass = new TestClass(1);

        TestClass.modifyValue(testClass);

        Assertions.assertEquals(1, testClass.getTestAttribute());
    }

    @Test
    public void shouldNotSwapVariablesWhenValueIsPassed() {
        int firstValue = 5;
        int secondValue = 6;
        TestClass.swapThatFails(firstValue, secondValue);

        Assertions.assertNotEquals(6, firstValue);
        Assertions.assertNotEquals(5, secondValue);
        Assertions.assertEquals(5, firstValue);
        Assertions.assertEquals(6, secondValue);
    }

    @Test
    public void shouldSwapContentsWhenObjectIsPassed() {
        TestClass classToSwapA = new TestClass(10);
        TestClass classToSwapB = new TestClass(20);
        TestClass originalA = classToSwapA;
        TestClass originalB = classToSwapB;

        TestClass.swapThatWorks(classToSwapA, classToSwapB);

        Assertions.assertEquals(20, classToSwapA.getTestAttribute());
        Assertions.assertEquals(10, classToSwapB.getTestAttribute());
        Assertions.assertSame(originalA, classToSwapA);
        Assertions.assertSame(originalB, classToSwapB);
    }

    @Test
    public void shouldNotSwapReferencesWhenReassignedInsideMethod() {
        TestClass classToSwapA = new TestClass(10);
        TestClass classToSwapB = new TestClass(20);
        TestClass originalA = classToSwapA;
        TestClass originalB = classToSwapB;

        TestClass.swapReferencesThatFails(classToSwapA, classToSwapB);

        Assertions.assertSame(originalA, classToSwapA);
        Assertions.assertSame(originalB, classToSwapB);
        Assertions.assertEquals(10, classToSwapA.getTestAttribute());
        Assertions.assertEquals(20, classToSwapB.getTestAttribute());
    }

    @Test
    public void shouldSwapReferencesInsideContainerWhenContainerIsPassed() {
        TestClass classToSwapA = new TestClass(10);
        TestClass classToSwapB = new TestClass(20);
        TestClass[] holder = {classToSwapA, classToSwapB};

        TestClass.swapReferencesInHolder(holder);

        Assertions.assertSame(classToSwapB, holder[0]);
        Assertions.assertSame(classToSwapA, holder[1]);
        // objects themselves were not modified, only their positions in the holder
        Assertions.assertEquals(10, classToSwapA.getTestAttribute());
        Assertions.assertEquals(20, classToSwapB.getTestAttribute());
    }


    private static class TestClass {
        private int testAttribute;

        public TestClass(int testAttribute) {
            this.testAttribute = testAttribute;
        }

        public int getTestAttribute() {
            return testAttribute;
        }

        public void set(int newValue) {
            this.testAttribute = newValue;
        }

        static void modifyValue(int valuePassed) {
            valuePassed = 10;
        }

        static void modifyValue(TestClass testClass, int valuePassed) {
            testClass.set(valuePassed);
        }

        static void modifyValue(TestClass testClass) {
            System.out.println(System.identityHashCode(testClass));
            testClass = new TestClass(10);
            System.out.println(System.identityHashCode(testClass));
        }

        static void swapThatFails(int a, int b) {
            int temp = a;
            a = b;
            b = temp;
        }

        static void swapThatWorks(TestClass testClassA, TestClass testClassB){
            int testClassAAttribute = testClassA.getTestAttribute();
            int testClassBAttribute = testClassB.getTestAttribute();

            testClassA.set(testClassBAttribute);
            testClassB.set(testClassAAttribute);
        }

        static void swapReferencesThatFails(TestClass testClassA, TestClass testClassB) {
            TestClass temp = testClassA;
            testClassA = testClassB;
            testClassB = temp;
        }

        static void swapReferencesInHolder(TestClass[] holder) {
            TestClass temp = holder[0];
            holder[0] = holder[1];
            holder[1] = temp;
        }

    }
}
