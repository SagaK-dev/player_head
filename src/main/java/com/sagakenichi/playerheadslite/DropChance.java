package com.sagakenichi.playerheadslite;

final class DropChance {
    private DropChance() {}

    static double normalize(double percent) {
        if (!Double.isFinite(percent)) return 0.0;
        return Math.max(0.0, Math.min(100.0, percent));
    }
}
