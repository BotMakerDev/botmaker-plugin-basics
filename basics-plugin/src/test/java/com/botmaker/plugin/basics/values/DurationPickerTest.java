// SPDX-FileCopyrightText: 2026 LiQiyeDev
// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0

package com.botmaker.plugin.basics.values;

import com.botmaker.plugin.toolkit.testing.TestScreen;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Spinner;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** A box of the Duration window takes a number, and keeps the one it has for anything else. */
class DurationPickerTest {

    private static final long HELD = 90_000;

    @Test
    void a_letter_keeps_the_number_of_the_box() {
        typedInMinutes("x", (picker, box) -> {
            assertEquals(HELD, picker.millis());
            assertFalse(picker.touched());
            assertEquals("1", box.getEditor().getText(), "the box shows what it kept");
        });
        typedInMinutes("99999999999999999999", (picker, box) -> assertEquals(HELD, picker.millis()));
    }

    @Test
    void a_number_typed_replaces_the_unit() {
        typedInMinutes("2", (picker, box) -> {
            assertEquals(150_000, picker.millis());
            assertTrue(picker.touched());
        });
    }

    /** Opens the window's body on 1m30s, types {@code text} in the minutes and leaves the box. */
    private static void typedInMinutes(String text, BiConsumer<DurationPicker, Spinner<?>> then) {
        TestScreen.onFx(() -> {
            DurationPicker picker = new DurationPicker(HELD);
            Button elsewhere = new Button("elsewhere");
            Stage stage = new Stage();
            stage.setScene(new Scene(new VBox(elsewhere, picker.node())));
            stage.show();
            try {
                List<Spinner<?>> boxes = new ArrayList<>();
                collect(picker.node(), boxes);
                Spinner<?> minutes = boxes.get(DurationParts.Unit.MINUTES.ordinal());
                assertEquals("1", minutes.getEditor().getText());
                minutes.getEditor().requestFocus();
                minutes.getEditor().setText(text);
                elsewhere.requestFocus();
                then.accept(picker, minutes);
            } finally {
                stage.close();
            }
            return null;
        });
    }

    private static void collect(Node node, List<Spinner<?>> into) {
        if (node instanceof Spinner<?> spinner) into.add(spinner);
        else if (node instanceof Parent parent) parent.getChildrenUnmodifiable().forEach(child -> collect(child, into));
    }
}
