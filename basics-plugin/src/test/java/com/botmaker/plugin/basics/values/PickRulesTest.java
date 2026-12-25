// SPDX-FileCopyrightText: 2026 LiQiyeDev
// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0

package com.botmaker.plugin.basics.values;

import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.Month;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalLong;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The rules behind basics' reviewed pickers (picker 6e3), apart from their widgets. */
class PickRulesTest {

    @Test
    void daysAndMonthsAreNamedShortAndLong() {
        assertEquals("Mon", PickRules.shortName(DayOfWeek.MONDAY));
        assertEquals("Sun", PickRules.shortName(DayOfWeek.SUNDAY));
        assertEquals("Sep", PickRules.shortName(Month.SEPTEMBER));
        assertEquals("September", PickRules.longName(Month.SEPTEMBER));
    }

    @Test
    void aWholeNumberStepsByOneOrTenWithShift() {
        assertEquals(OptionalLong.of(4), PickRules.step(3L, 1, false));
        assertEquals(OptionalLong.of(-7), PickRules.step(3L, -1, true));
        assertEquals(OptionalLong.of(9007199254740993L), PickRules.step(9007199254740992L, 1, false));
        assertEquals(OptionalLong.empty(), PickRules.step(Long.MAX_VALUE, 1, false));
    }

    @Test
    void aDecimalStepsByItsLastWrittenPlace() {
        assertEquals(1.26, PickRules.step(1.25, "1.25", 1, false).orElseThrow(), 1e-9);
        assertEquals(1.35, PickRules.step(1.25, "1.25", 1, true).orElseThrow(), 1e-9);
        // One decimal place at least: "2" typed into a decimal field steps by a tenth.
        assertEquals(1.9, PickRules.step(2.0, "2", -1, false).orElseThrow(), 1e-9);
    }

    @Test
    void thereIsNoStepFromAnInfiniteNumberOrFromNone() {
        for (double value : new double[] {Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NaN}) {
            assertEquals(OptionalDouble.empty(), PickRules.step(value, "", 1, false));
        }
    }

    @Test
    void aStepLandsOnTheGridWithoutFloatingPointNoise() {
        assertEquals(OptionalDouble.of(0.3), PickRules.step(0.2, "0.2", 1, false));
        assertEquals(0.30000000000000004, 0.2 + 0.1, "the noise the rounding exists to remove");
    }

    @Test
    void anInvisibleCharacterIsShownByName() {
        assertEquals("space", PickRules.charLabel(' '));
        assertEquals("tab", PickRules.charLabel('\t'));
        assertEquals("newline", PickRules.charLabel('\n'));
        assertEquals("a", PickRules.charLabel('a'));
    }

    @Test
    void aTypedNameOrTheFirstCharacterIsTheCharacter() {
        assertEquals(Optional.of(' '), PickRules.charFrom("space"));
        assertEquals(Optional.of('\t'), PickRules.charFrom("TAB"));
        assertEquals(Optional.of('w'), PickRules.charFrom("word"));
        assertEquals(Optional.empty(), PickRules.charFrom(""));
    }

    @Test
    void theSpecialCharactersComeInThreeNamedGroups() {
        assertEquals(List.of("Invisible", "Separators", "Brackets & quotes"),
                PickRules.SPECIAL.stream().map(PickRules.CharGroup::title).toList());
        assertEquals(List.of(' ', '\t', '\n'), PickRules.SPECIAL.getFirst().characters());
        assertTrue(PickRules.SPECIAL.get(1).characters().contains(','));
        assertTrue(PickRules.SPECIAL.get(2).characters().containsAll(List.of('(', ')', '"', '\'')));
        // Every one of them is shown so it can be told apart, and typing that label gives it back.
        for (PickRules.CharGroup group : PickRules.SPECIAL) {
            for (char c : group.characters()) {
                assertEquals(Optional.of(c), PickRules.charFrom(PickRules.charLabel(c)), "'" + c + "'");
            }
        }
    }

    @Test
    void aSwitchSaysItsStateInWords() {
        assertEquals("On", PickRules.flagLabel(true));
        assertEquals("Off", PickRules.flagLabel(false));
    }
}
