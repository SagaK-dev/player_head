package com.sagakenichi.playerheadslite;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DropChanceTest {
    @Test void nonFiniteConfigurationFailsClosed() {
        assertEquals(0.0, DropChance.normalize(Double.NaN));
        assertEquals(0.0, DropChance.normalize(Double.POSITIVE_INFINITY));
        assertEquals(0.0, DropChance.normalize(Double.NEGATIVE_INFINITY));
    }

    @Test void finiteValuesRetainClamping() {
        assertEquals(0.0, DropChance.normalize(-1));
        assertEquals(0.0, DropChance.normalize(0));
        assertEquals(35.5, DropChance.normalize(35.5));
        assertEquals(100.0, DropChance.normalize(100));
        assertEquals(100.0, DropChance.normalize(101));
    }
}
