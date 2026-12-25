// SPDX-FileCopyrightText: 2026 LiQiyeDev
// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0

package com.botmaker.plugin.basics.values;

/**
 * A length of time as the four units a person reads it in. Pure: the Duration picker's spinners and presets
 * go through here, so every carry and every floor is tested without a screen.
 *
 * <p>Held unnormalised on purpose: {@link #with} records what was typed into one box, and
 * {@link #normalised()} is where {@code 90} seconds becomes {@code 1m30s}.
 */
record DurationParts(long hours, long minutes, long seconds, long millis) {

    enum Unit {
        HOURS("h", 3_600_000L), MINUTES("m", 60_000L), SECONDS("s", 1_000L), MILLIS("ms", 1L);

        private final String suffix;
        private final long millis;

        Unit(String suffix, long millis) {
            this.suffix = suffix;
            this.millis = millis;
        }

        String suffix() {
            return suffix;
        }

        long millis() {
            return millis;
        }
    }

    /** {@code total} split largest unit first; a negative length is none. */
    static DurationParts of(long total) {
        long t = Math.max(0L, total);
        return new DurationParts(t / 3_600_000L, t / 60_000L % 60, t / 1_000L % 60, t % 1_000L);
    }

    /** The length in millis, or the longest a {@code long} holds for one past it. */
    long total() {
        try {
            long total = millis;
            total = Math.addExact(total, Math.multiplyExact(seconds, Unit.SECONDS.millis()));
            total = Math.addExact(total, Math.multiplyExact(minutes, Unit.MINUTES.millis()));
            total = Math.addExact(total, Math.multiplyExact(hours, Unit.HOURS.millis()));
            return Math.max(0L, total);
        } catch (ArithmeticException tooLong) {
            return Long.MAX_VALUE;
        }
    }

    DurationParts normalised() {
        return of(total());
    }

    /** One spinner click: the whole length moves by one of {@code unit}, carrying, never below zero or past the longest. */
    DurationParts step(Unit unit, int delta) {
        long moved = total() + delta * unit.millis();
        return of(delta > 0 && moved < 0 ? Long.MAX_VALUE : moved);
    }

    /** What was typed into one box, the others kept; negative is zero. */
    DurationParts with(Unit unit, long value) {
        long v = Math.max(0L, value);
        return switch (unit) {
            case HOURS -> new DurationParts(v, minutes, seconds, millis);
            case MINUTES -> new DurationParts(hours, v, seconds, millis);
            case SECONDS -> new DurationParts(hours, minutes, v, millis);
            case MILLIS -> new DurationParts(hours, minutes, seconds, v);
        };
    }

    long get(Unit unit) {
        return switch (unit) {
            case HOURS -> hours;
            case MINUTES -> minutes;
            case SECONDS -> seconds;
            case MILLIS -> millis;
        };
    }
}
