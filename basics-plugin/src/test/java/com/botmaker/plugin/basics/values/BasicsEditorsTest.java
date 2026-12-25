// SPDX-FileCopyrightText: 2026 LiQiyeDev
// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0

package com.botmaker.plugin.basics.values;

import com.botmaker.plugin.toolkit.testing.TestContexts;
import com.botmaker.plugin.toolkit.testing.TestScreen;
import javafx.css.PseudoClass;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Window;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalTime;
import java.time.Month;
import java.util.List;
import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The editors' pills and their one write rule, and what a visit to a field writes. */
class BasicsEditorsTest {

    @Test
    void a_text_of_several_lines_is_shown_and_kept() {
        String held = "a\nb\tc";
        var slot = TestContexts.typedSlot(String.class, "\"a\\nb\\tc\"").withValue(held);
        TestScreen.visit(() -> BasicsEditors.text(slot), field -> {
            assertFalse(field.isEditable());
            field.fireEvent(new ActionEvent());
        });
        assertEquals(0, slot.writes());
        assertEquals(held, slot.value());
    }

    @Test
    void an_unreadable_text_is_the_prompt_until_something_is_typed() {
        var slot = TestContexts.typedSlot(String.class, "File.separator");
        TestScreen.visit(() -> BasicsEditors.text(slot),
                field -> assertEquals("File.separator", field.getPromptText()));
        assertEquals(0, slot.writes());
        TestScreen.visit(() -> BasicsEditors.text(slot), field -> field.setText("x"));
        assertEquals("x", slot.value());
    }

    @Test
    void ok_in_the_window_of_several_lines_is_what_the_row_shows() {
        var slot = TestContexts.typedSlot(String.class, "\"old\"").withValue("old");
        TestScreen.visit(() -> BasicsEditors.text(slot), field -> {
            okInTheWindow(field, "new");
            assertEquals("new", field.getText());
            assertTrue(field.isEditable());
        });
        assertEquals("new", slot.value());
        assertEquals(1, slot.writes());

        TestScreen.visit(() -> BasicsEditors.text(slot), field -> {
            okInTheWindow(field, "two\nlines");
            assertFalse(field.isEditable());
        });
        assertEquals("two\nlines", slot.value());
        assertEquals(2, slot.writes());
    }

    @Test
    void ok_on_an_unchanged_text_writes_nothing() {
        var slot = TestContexts.typedSlot(String.class, "\"old\"").withValue("old");
        TestScreen.visit(() -> BasicsEditors.text(slot), field -> okInTheWindow(field, "old"));
        assertEquals(0, slot.writes());
    }

    /** Enter in the empty row, or OK in the empty window, is the person's word for an empty text. */
    @Test
    void an_empty_text_can_replace_an_unreadable_one() {
        var row = TestContexts.typedSlot(String.class, "File.separator");
        TestScreen.visit(() -> BasicsEditors.text(row), field -> field.fireEvent(new ActionEvent()));
        assertEquals("", row.value());
        assertEquals(1, row.writes());

        var window = TestContexts.typedSlot(String.class, "File.separator");
        TestScreen.visit(() -> BasicsEditors.text(window), field -> {
            okInTheWindow(field, "");
            assertEquals("text", field.getPromptText());
        });
        assertEquals("", window.value());
        assertEquals(1, window.writes());
    }

    /** A refused text, number or character is tried again by the next Enter. */
    @Test
    void a_refused_value_is_tried_again() {
        var text = TestContexts.typedSlot(String.class, "\"old\"").withValue("old").withRefusal("no");
        var number = TestContexts.typedSlot(int.class, "4").withValue(4).withRefusal("no");
        var character = TestContexts.typedSlot(char.class, "'a'").withValue('a').withRefusal("no");
        TestScreen.visit(() -> BasicsEditors.text(text), field -> enterTwice(field, "new", text));
        TestScreen.visit(() -> BasicsEditors.whole(number), field -> enterTwice(field, "7", number));
        TestScreen.visit(() -> BasicsEditors.character(character), field -> enterTwice(field, "b", character));
        assertEquals("new", text.value());
        assertEquals(7, number.value());
        assertEquals('b', character.value());
    }

    /** What the host refused is not shown as if written: the field is as it was. */
    @Test
    void a_refused_step_or_special_character_leaves_the_field() {
        var number = TestContexts.typedSlot(int.class, "4").withValue(4).withRefusal("no");
        TestScreen.visit(() -> BasicsEditors.whole(number), field -> {
            up(field);
            assertEquals("4", field.getText());
            field.setText("8");
            up(field);
            assertEquals("8", field.getText());
            number.withRefusal(null);
        });
        assertEquals(8, number.value());

        var character = TestContexts.typedSlot(char.class, "'a'").withValue('a').withRefusal("no");
        TestScreen.visit(() -> BasicsEditors.character(character), field -> {
            pickInTheWindow(field, "Special…", "space");
            assertEquals("a", field.getText());
            character.withRefusal(null);
            pickInTheWindow(field, "Special…", "space");
            assertEquals("space", field.getText());
        });
        assertEquals(' ', character.value());
    }

    @Test
    void a_number_only_visited_keeps_its_spelling() {
        var slot = TestContexts.typedSlot(int.class, "1_000").withValue(1000);
        TestScreen.visit(() -> BasicsEditors.whole(slot), field -> assertEquals("1000", field.getText()));
        assertEquals(0, slot.writes());
    }

    @Test
    void an_unreadable_number_is_the_prompt_and_takes_no_step() {
        var slot = TestContexts.typedSlot(int.class, "Integer.MAX_VALUE");
        TestScreen.visit(() -> BasicsEditors.whole(slot), field -> {
            assertEquals("", field.getText());
            assertEquals("Integer.MAX_VALUE", field.getPromptText());
            assertTrue(button(field, "▲").isDisabled());
            up(field);
        });
        assertEquals(0, slot.writes());
        TestScreen.visit(() -> BasicsEditors.whole(slot), field -> {
            field.setText("5");
            assertFalse(button(field, "▲").isDisabled());
            up(field);
        });
        assertEquals(6, slot.value());
        assertEquals(1, slot.writes());
    }

    /** Once a number or a text is written, the expression it replaced is shown no more. */
    @Test
    void a_replaced_expression_leaves_the_prompt() {
        var number = TestContexts.typedSlot(int.class, "Integer.MAX_VALUE");
        TestScreen.visit(() -> BasicsEditors.whole(number), field -> {
            field.setText("5");
            field.fireEvent(new ActionEvent());
            field.setText("");
            assertEquals("0", field.getPromptText());
            assertFalse(button(field, "▲").isDisabled());
        });
        assertEquals(5, number.value());
        var text = TestContexts.typedSlot(String.class, "File.separator");
        TestScreen.visit(() -> BasicsEditors.text(text), field -> {
            field.setText("x");
            field.fireEvent(new ActionEvent());
            assertEquals("text", field.getPromptText());
        });
    }

    /** A number the type cannot hold stays as typed, marked, and the bot keeps the one it had. */
    @Test
    void a_number_that_does_not_fit_is_not_written() {
        var whole = TestContexts.typedSlot(int.class, "4").withValue(4);
        TestScreen.visit(() -> BasicsEditors.whole(whole), field -> {
            for (String wrong : List.of("2147483648", "9223372036854775808", "2.6", "x")) {
                field.setText(wrong);
                field.fireEvent(new ActionEvent());
                assertEquals(wrong, field.getText());
                assertTrue(field.getPseudoClassStates().contains(PseudoClass.getPseudoClass("error")), wrong);
            }
        });
        assertEquals(0, whole.writes());
        assertEquals(4, whole.value());
    }

    @Test
    void a_large_whole_number_is_shown_written_and_stepped_exactly() {
        var slot = TestContexts.typedSlot(long.class, "9007199254740993L").withValue(9007199254740993L);
        TestScreen.visit(() -> BasicsEditors.whole(slot), field -> {
            assertEquals("9007199254740993", field.getText());
            up(field);
            assertEquals("9007199254740994", field.getText());
            field.setText("9007199254740995");
        });
        assertEquals(9007199254740995L, slot.value());
    }

    /** No step past the last number of a type, from an infinite one, or from a text that is no number. */
    @Test
    void a_step_with_nowhere_to_go_writes_nothing() {
        var whole = TestContexts.typedSlot(int.class, "2147483647").withValue(Integer.MAX_VALUE);
        TestScreen.visit(() -> BasicsEditors.whole(whole), field -> {
            up(field);
            assertEquals("2147483647", field.getText());
        });
        assertEquals(0, whole.writes());
        var counted = TestContexts.typedSlot(long.class, "Long.MAX_VALUE").withValue(Long.MAX_VALUE);
        TestScreen.visit(() -> BasicsEditors.whole(counted), BasicsEditorsTest::up);
        assertEquals(0, counted.writes());

        var decimal = TestContexts.typedSlot(double.class, "1.0 / 0").withValue(Double.POSITIVE_INFINITY);
        TestScreen.visit(() -> BasicsEditors.decimal(decimal), field -> {
            assertEquals("Infinity", field.getText());
            up(field);
        });
        assertEquals(0, decimal.writes());

        var typed = TestContexts.typedSlot(int.class, "4").withValue(4);
        TestScreen.visit(() -> BasicsEditors.whole(typed), field -> {
            field.setText("12a");
            up(field);
            assertEquals("12a", field.getText());
        });
        assertEquals(0, typed.writes());
    }

    @Test
    void a_very_large_decimal_keeps_its_spelling() {
        var slot = TestContexts.typedSlot(double.class, "1e300").withValue(1e300);
        TestScreen.visit(() -> BasicsEditors.decimal(slot), field -> assertEquals("1.0E300", field.getText()));
        assertEquals(0, slot.writes());
    }

    @Test
    void a_preview_shows_what_it_cannot_read_as_written() {
        TestScreen.onFx(() -> {
            assertEquals("today.getDayOfWeek()", ((Label) BasicsEditors.dayOfWeekPreview(
                    TestContexts.typedSlot(DayOfWeek.class, "today.getDayOfWeek()"))).getText());
            assertEquals("today.getMonth()", ((Label) BasicsEditors.monthPreview(
                    TestContexts.typedSlot(Month.class, "today.getMonth()"))).getText());
            assertEquals("", ((Label) BasicsEditors.monthPreview(TestContexts.typedSlot(Month.class, ""))).getText());
            return null;
        });
    }

    private static void up(TextField field) {
        field.fireEvent(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.UP, false, false, false, false));
    }

    /** {@code typed} and Enter while {@code slot} refuses, then Enter alone once it accepts. */
    private static void enterTwice(TextField field, String typed, TestContexts.Recording slot) {
        field.setText(typed);
        field.fireEvent(new ActionEvent());
        assertEquals(0, slot.writes());
        slot.withRefusal(null);
        field.fireEvent(new ActionEvent());
        assertEquals(1, slot.writes());
    }

    /** ⤢, {@code text} typed in its window, OK. */
    private static void okInTheWindow(TextField field, String text) {
        Parent window = opened(field, "⤢");
        ((TextArea) find(window, TextArea.class::isInstance)).setText(text);
        ((Button) find(window, each -> each instanceof Button button && button.isDefaultButton())).fire();
    }

    /** The button {@code opens} beside the field, then the one saying {@code pick} in its window. */
    private static void pickInTheWindow(TextField field, String opens, String pick) {
        button(opened(field, opens), pick).fire();
    }

    /** The window the button {@code opens} beside the field opened. */
    private static Parent opened(TextField field, String opens) {
        List<Window> before = List.copyOf(Window.getWindows());
        button(field, opens).fire();
        return Window.getWindows().stream().filter(each -> !before.contains(each)).findFirst().orElseThrow()
                .getScene().getRoot();
    }

    private static Button button(TextField field, String label) {
        return button(field.getParent(), label);
    }

    private static Button button(Parent parent, String label) {
        return (Button) find(parent, each -> each instanceof Button one && label.equals(one.getText()));
    }

    private static Node find(Node from, Predicate<Node> wanted) {
        if (wanted.test(from)) return from;
        if (from instanceof Parent parent) {
            for (Node child : parent.getChildrenUnmodifiable()) {
                Node found = find(child, wanted);
                if (found != null) return found;
            }
        }
        return null;
    }

    @Test
    void a_duration_pill_says_the_length_the_source_or_an_invitation() {
        var readable = TestContexts.typedSlot(Duration.class, "Duration.ofMillis(90000L)")
                .withValue(Duration.ofMillis(90_000));
        assertEquals("1m30s", BasicsEditors.durationLabel(readable, Duration.ofMillis(90_000)));
        var unreadable = TestContexts.typedSlot(Duration.class, "Duration.ofSeconds(3)");
        assertEquals("Duration.ofSeconds(3)", BasicsEditors.durationLabel(unreadable, null));
        assertEquals("Duration…", BasicsEditors.durationLabel(TestContexts.typedSlot(Duration.class, ""), null));
    }

    @Test
    void ok_with_nothing_picked_writes_nothing() {
        var slot = TestContexts.typedSlot(Duration.class, "Duration.ofMillis(1500L)").withValue(Duration.ofMillis(1500));
        assertFalse(BasicsEditors.commit(slot, Duration.ofMillis(1500), Duration.ofMillis(1500), false));
        assertFalse(BasicsEditors.commit(slot, Duration.ofMillis(1500), Duration.ofMillis(1500), true));
        assertEquals(0, slot.writes());
    }

    @Test
    void an_unreadable_source_is_written_only_once_something_is_picked() {
        var slot = TestContexts.typedSlot(Duration.class, "Duration.ofSeconds(3)");
        assertFalse(BasicsEditors.commit(slot, null, Duration.ofMillis(1000), false));
        assertEquals(0, slot.writes());
        assertTrue(BasicsEditors.commit(slot, null, Duration.ofMillis(1000), true));
        assertEquals(Duration.ofMillis(1000), slot.value());
    }

    @Test
    void a_changed_value_is_written() {
        var slot = TestContexts.typedSlot(Duration.class, "Duration.ofMillis(1500L)").withValue(Duration.ofMillis(1500));
        assertTrue(BasicsEditors.commit(slot, Duration.ofMillis(1500), Duration.ofMillis(800), true));
        assertEquals(Duration.ofMillis(800), slot.value());
        assertEquals(1, slot.writes());
    }

    @Test
    void a_time_pill_says_the_time_the_source_or_an_invitation() {
        assertEquals("07:30", BasicsEditors.timeLabel(
                TestContexts.typedSlot(LocalTime.class, "LocalTime.of(7, 30, 0)").withValue(LocalTime.of(7, 30))));
        assertEquals("LocalTime.now()", BasicsEditors.timeLabel(TestContexts.typedSlot(LocalTime.class, "LocalTime.now()")));
        assertEquals("Time…", BasicsEditors.timeLabel(TestContexts.typedSlot(LocalTime.class, "")));
    }

    /** A value with nanoseconds opens truncated; OK untouched must not write the truncation back. */
    @Test
    void nanoseconds_survive_an_untouched_ok() {
        LocalTime held = LocalTime.of(7, 30, 0, 500);
        var slot = TestContexts.typedSlot(LocalTime.class, "LocalTime.of(7, 30, 0, 500)").withValue(held);
        assertFalse(BasicsEditors.commit(slot, held, held.withNano(0), false));
        assertEquals(0, slot.writes());
    }
}
