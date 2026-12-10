package com.martishyn.recapknown.boxing;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class BoxingTests {

    @Test
    @DisplayName("Wrapper.intValue() called actually")
    public void shouldThrowNpeWhenAssignBoxingANull() {
        Assertions.assertThrows(NullPointerException.class, () -> {
            Integer something = null;
            int newValue = something;
        });
    }
}
