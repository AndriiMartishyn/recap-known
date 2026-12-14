package com.martishyn.recapknown.strings;

import javax.sound.midi.SysexMessage;
import java.util.Map;
import java.util.Objects;
import java.util.Timer;
import java.util.concurrent.TimeoutException;
import java.util.stream.Stream;

public class ConcatVsStringBuilderLogic {

    public String initialLineToAggregate;

    private static final int NUMBER_OF_LINES = 100_000;

    public Map<Object, Long> measureConcatStringTimeAppendFor100KLines() {
        String result = this.initialLineToAggregate;
        long start = System.currentTimeMillis();
        result = result + System.lineSeparator();
        for (int i = 1; i < NUMBER_OF_LINES; i = i + 1) {
            result += initialLineToAggregate + System.lineSeparator();
        }
        return Map.of(result, System.currentTimeMillis() - start);
    }

    public Map<Object, Long> measureStringBuilderTimeAppendFor100KLines() {
        String startingPoint = initialLineToAggregate;
        StringBuilder result = new StringBuilder(this.initialLineToAggregate);
        long start = System.currentTimeMillis();
        result.append(System.lineSeparator());
        for (int i = 1; i < NUMBER_OF_LINES; i = i + 1) {
            result.append(startingPoint).append(System.lineSeparator());
        }
        return Map.of(result, System.currentTimeMillis() - start);
    }

    public void setInitialLineToAggregate(String initialLineToAggregate) {
        this.initialLineToAggregate = initialLineToAggregate;
    }
}
