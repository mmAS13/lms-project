package com.hitms.lms;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FineCalculatorTest {

    private final FineCalculator calc = new FineCalculator();

    @Test
    void noFineWithinGracePeriod() {
        assertEquals(0.0, calc.calculateFine(0));
        assertEquals(0.0, calc.calculateFine(5));
    }

    @Test
    void fineChargedAfterGracePeriod() {
        assertEquals(0.5, calc.calculateFine(6));
        assertEquals(2.5, calc.calculateFine(10));
    }

    @Test
    void fineIsCappedAtMaximum() {
        assertEquals(20.0, calc.calculateFine(100));
    }
}
