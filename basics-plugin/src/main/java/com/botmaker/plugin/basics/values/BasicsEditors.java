// SPDX-FileCopyrightText: 2026 LiQiyeDev
// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0

package com.botmaker.plugin.basics.values;

import com.botmaker.plugin.api.slot.ValueContext;
import com.botmaker.plugin.toolkit.Fields;
import com.botmaker.plugin.toolkit.Modals;
import com.botmaker.plugin.toolkit.Pills;
import com.botmaker.plugin.toolkit.Slots;
import com.botmaker.plugin.toolkit.Styles;
import com.botmaker.plugin.toolkit.Values;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.CustomMenuItem;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.awt.Color;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Month;
import java.time.OffsetTime;
import java.time.ZoneOffset;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalLong;

/**
 * The widgets for the types {@link BasicsTypes} lists.
 *
 * <h2>This is not a second toolkit, and the rule that keeps it from becoming one</h2>
 *
 * <p><b>Nothing here is reusable and nothing here is meant to be.</b> Every method is the editor for one
 * type this plugin declares, named after that type, reachable only through it. The generic shapes — a
 * committing field, a bounded number, a pill, a modal — are {@code botmaker-plugin-toolkit}'s and are
 * called from here; the day a method here would be useful to a plugin with no vocabulary of its own, it
 * belongs there instead.
 *
 * <p>They were Studio's own {@code ValueEditors} until 2026-09-22, drawn by the host off a value-type id.
 * That was the host holding one plugin's vocabulary: a switch on {@code "DATE"} in the editor is the thing
 * an open type system exists to remove. Basics declares the type, so basics draws it.
 *
 * <h2>The JDK types are drawn here, and nowhere else but Color</h2>
 *
 * <p>Basics owns the JDK types, so it draws them — the Duration picker and the time-of-day dial included
 * (2026-09-27; the SDK's own Duration editor was a near copy and is deleted). {@link #color} stays a plain
 * swatch: the SDK offers an eyedropper over the capture target through {@code slotEditors()}, which needs
 * screen capture this plugin does not have, and the host asks the user which editor to use.
 *
 * <h2>Reading a box is not parsing Java</h2>
 *
 * <p>The number fields below read what a person typed into them, which is the one kind of parsing a widget
 * cannot avoid and is nothing to do with the rule that no plugin reads Java. The value arrives typed
 * through {@link ValueContext#value} and leaves typed through {@link ValueContext#set(Object)}; the host
 * owns every character of syntax in both directions.
 *
 * <p><b>Building an editor never writes.</b> Not even to normalise what is already there — a project merely
 * opened and closed must come back byte-identical.
 */
public final class BasicsEditors {

    /** What an empty text field says. */
    private static final String TEXT_PROMPT = "text";

    private BasicsEditors() {
    }

    /**
     * Text: a field that commits on Enter and on losing focus, and ⤢, which opens it as a multi-line editor
     * for text too long for a row (picker 6e3). OK writes a changed text; Cancel writes nothing.
     *
     * <p>A text of several lines, or with a tab, is only shown in the row: a one-line field drops both, so an edit
     * there would lose them. ⤢ edits it. An expression the host cannot read is the prompt of both, and Enter in the
     * empty row or OK in the empty window writes an empty text over it.
     */
    public static Node text(ValueContext ctx) {
        TextField[] shownIn = new TextField[1];
        TextField field = Fields.writing("", "", typed -> {
            Optional<String> refused = ctx.set(typed);
            if (refused.isEmpty()) shownIn[0].setPromptText(TEXT_PROMPT);
            return refused;
        });
        shownIn[0] = field;
        Optional<String> held = ctx.value(String.class);
        showText(field, held.orElse(null), held.isPresent() ? TEXT_PROMPT : Slots.sourceOr(ctx, TEXT_PROMPT));
        Button expand = Pills.icon("⤢", () -> {
            boolean readable = ctx.value(String.class).isPresent();
            TextArea area = new TextArea(Values.text(ctx, ""));
            if (!readable) area.setPromptText(Slots.raw(ctx));
            area.setWrapText(true);
            area.setPrefRowCount(8);
            area.setPrefColumnCount(40);
            String before = area.getText();
            Modals.form(ctx, "Text", area, () -> {
                String after = area.getText();
                if (readable && after.equals(before) || ctx.set(after).isPresent()) return;
                showText(field, after, TEXT_PROMPT);
            });
        });
        expand.setTooltip(new Tooltip("Edit as several lines"));
        HBox row = new HBox(4, field, expand);
        row.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(field, Priority.ALWAYS);
        return row;
    }

    /**
     * Shows {@code text}, or {@code null} for one the host cannot read, in the row's field, which can be typed in only
     * when it holds the whole of it.
     */
    private static void showText(TextField field, String text, String prompt) {
        Fields.show(field, text);
        field.setPromptText(prompt);
        boolean whole = text == null || field.getText().equals(text);
        field.setEditable(whole);
        field.setTooltip(whole ? null : new Tooltip("This text has several lines or a tab: ⤢ edits it"));
    }

    /**
     * An on/off switch saying its state in words (picker 6e3) and in colour, red Off and green On — a bare
     * tick box beside a row name reads as unset rather than off. No label of its own: the row already says
     * the field's name.
     */
    public static Node flag(ValueContext ctx) {
        boolean held = Values.flag(ctx, false);
        ToggleButton toggle = new ToggleButton(PickRules.flagLabel(held));
        toggle.setSelected(held);
        toggle.setMinWidth(52);
        toggle.getStyleClass().add(Styles.SWITCH);
        toggle.selectedProperty().addListener((o, was, is) -> {
            toggle.setText(PickRules.flagLabel(is));
            ctx.set(is);
        });
        return toggle;
    }

    /**
     * A day of the week as a row of seven toggles, Monday first (picker 6e3). One is on at most; clicking the
     * one that is on leaves it on, since a day is a value and "no day" is not one.
     */
    public static Node dayOfWeek(ValueContext ctx) {
        DayOfWeek held = ctx.value(DayOfWeek.class).orElse(null);
        ToggleGroup group = new ToggleGroup();
        HBox row = new HBox(2);
        row.setAlignment(Pos.CENTER_LEFT);
        for (DayOfWeek day : DayOfWeek.values()) {
            ToggleButton button = new ToggleButton(PickRules.shortName(day));
            button.setToggleGroup(group);
            button.setUserData(day);
            button.setSelected(day == held);
            button.setOnAction(e -> {
                if (!button.isSelected()) {
                    button.setSelected(true);
                    return;
                }
                if (day != ctx.value(DayOfWeek.class).orElse(null)) ctx.set(day);
            });
            row.getChildren().add(button);
        }
        return row;
    }

    /** A month: a pill naming it that opens the twelve as a three-by-four grid (picker 6e3). */
    public static Node month(ValueContext ctx) {
        Month held = ctx.value(Month.class).orElse(null);
        MenuButton pill = Pills.bare(held == null ? Slots.sourceOr(ctx, "Month…") : PickRules.longName(held));
        GridPane grid = new GridPane();
        grid.setHgap(4);
        grid.setVgap(4);
        for (Month month : Month.values()) {
            Button cell = new Button(PickRules.shortName(month));
            cell.setMinWidth(48);
            cell.setOnAction(e -> {
                pill.hide();
                pill.setText(PickRules.longName(month));
                if (month != ctx.value(Month.class).orElse(null)) ctx.set(month);
            });
            int index = month.ordinal();
            grid.add(cell, index % 4, index / 4);
        }
        CustomMenuItem item = new CustomMenuItem(grid, false);
        pill.getItems().setAll(item);
        return pill;
    }

    /** A whole number, typed. */
    public static Node whole(ValueContext ctx) {
        return number(ctx, true);
    }

    /** A decimal number, typed. */
    public static Node decimal(ValueContext ctx) {
        return number(ctx, false);
    }

    /**
     * A number field that writes as the type the field is declared as.
     *
     * <p>{@link Values#writeNumber(ValueContext, long)} decides the box from {@link ValueContext#type()}, so the
     * same widget serves an {@code int} field and a {@code long} one without either of them writing {@code 3.0},
     * and refuses a number the type cannot hold. A whole number is read, stepped and written as a {@code long},
     * never through a {@code double}, which skips some past 2<sup>53</sup>.
     *
     * <p>Text that is no number, or one that does not fit, stays as typed and is marked wrong: written as zero, or
     * cut to what fits, it would lose what the person meant.
     *
     * <p>An expression the host cannot read is the empty field's prompt, as written, and there is no step from it
     * until a number is typed.
     */
    private static Node number(ValueContext ctx, boolean whole) {
        String shown = Slots.isEmpty(ctx) ? "" : heldNumber(ctx, whole).orElse("");
        String zero = whole ? "0" : "0.0";
        TextField[] shownIn = new TextField[1];
        // No range (2026-10-29): a plain number holds any value; a value with limits is a type of its own.
        TextField field = Fields.writing(shown, unreadNumber(ctx, whole) ? Slots.raw(ctx) : zero, typed -> {
            Optional<String> refused = writeTyped(ctx, whole, typed);
            if (refused.isEmpty()) shownIn[0].setPromptText(zero);
            return refused;
        });
        shownIn[0] = field;
        field.setPrefColumnCount(whole ? 8 : 10);

        // The stepper (picker 6e3): ▲/▼, the arrow keys and the wheel move by one, or by the last decimal place
        // shown; Shift is ×10. Each step writes, like typing a number and pressing Enter.
        BooleanBinding nothingToStep = Bindings.createBooleanBinding(
                () -> field.getText().isBlank() && unreadNumber(ctx, whole), field.textProperty());
        return Fields.stepped(field, (direction, shift) ->
                stepped(field.getText(), whole, direction, shift).ifPresent(next -> {
                    if (Fields.show(field, next, () -> writeTyped(ctx, whole, next)).isEmpty()) {
                        field.setPromptText(zero);
                    }
                }), nothingToStep);
    }

    /** The number the slot holds, as its field shows it, or empty when the host reads none. */
    private static Optional<String> heldNumber(ValueContext ctx, boolean whole) {
        if (whole) return Values.wholeNumber(ctx).stream().mapToObj(Long::toString).findFirst();
        double held = Values.number(ctx, Double.NaN);
        return Double.isNaN(held) ? Optional.empty() : Optional.of(trim(held));
    }

    /** Whether the slot holds an expression the host reads no number from. */
    private static boolean unreadNumber(ValueContext ctx, boolean whole) {
        return heldNumber(ctx, whole).isEmpty() && !Slots.isEmpty(ctx);
    }

    /** Writes the number {@code typed} says, or answers why not. */
    private static Optional<String> writeTyped(ValueContext ctx, boolean whole, String typed) {
        if (whole) {
            OptionalLong number = wholeOf(typed);
            return number.isPresent() ? Values.writeNumber(ctx, number.getAsLong())
                    : Optional.of("Not a whole number, or one too large.");
        }
        OptionalDouble number = decimalOf(typed);
        return number.isPresent() ? Values.writeNumber(ctx, number.getAsDouble()) : Optional.of("Not a number.");
    }

    /** What a step from {@code typed} shows, an empty field counting as zero, or empty when there is no such step. */
    private static Optional<String> stepped(String typed, boolean whole, int direction, boolean shift) {
        String from = typed.isBlank() ? "0" : typed;
        if (whole) {
            return wholeOf(from).stream().mapToObj(number -> PickRules.step(number, direction, shift))
                    .flatMapToLong(OptionalLong::stream).mapToObj(Long::toString).findFirst();
        }
        return decimalOf(from).stream().mapToObj(number -> PickRules.step(number, from, direction, shift))
                .flatMapToDouble(OptionalDouble::stream).mapToObj(BasicsEditors::trim).findFirst();
    }

    private static OptionalLong wholeOf(String typed) {
        try {
            return OptionalLong.of(Long.parseLong(typed.trim()));
        } catch (NumberFormatException notAWholeNumber) {
            return OptionalLong.empty();
        }
    }

    private static OptionalDouble decimalOf(String typed) {
        try {
            return OptionalDouble.of(Double.parseDouble(typed.trim()));
        } catch (NumberFormatException notANumber) {
            return OptionalDouble.empty();
        }
    }

    /**
     * One character.
     *
     * <p>The field takes one and keeps the first of anything longer, which is what a paste of a whole word
     * means: the author wanted its first letter, and refusing the paste outright says less. A character a
     * person cannot see is shown by name — {@code space}, {@code tab} — and typing that name means it
     * (picker 6e3). <b>Special…</b> opens the characters that are hard to type or to see, in three labelled
     * groups ({@link PickRules#SPECIAL}); a click picks one and closes it (feedback 2, 2026-09-27 — it was a ⋯
     * menu of fifteen symbols that read as "other characters" and did not say why they were there).
     *
     * <p>The tooltip says what a character is <em>for</em>, because the question asked was how it differs
     * from a key: a character is text, a key is something pressed.
     */
    public static Node character(ValueContext ctx) {
        String held = ctx.value(Character.class).map(PickRules::charLabel).orElse("");
        TextField field = Fields.writing(held, "a", typed ->
                PickRules.charFrom(typed).map(c -> ctx.set(c)).orElse(Optional.of("Not a character.")));
        field.setPrefColumnCount(6);
        field.setTooltip(new Tooltip("A character is text: one letter of a string, or what OCR reads. "
                + "To press something on the keyboard, use a Key instead.\n"
                + "Type it, or a name: space, tab, newline."));
        Button special = Pills.button("Special…", () -> specialCharacters(ctx, field));
        special.setTooltip(new Tooltip("Spaces, separators, brackets and quotes"));
        HBox row = new HBox(4, field, special);
        row.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(field, Priority.ALWAYS);
        return row;
    }

    /** The Special… grid: one labelled row per group, a button per character; a click is the answer. */
    private static void specialCharacters(ValueContext ctx, TextField field) {
        VBox groups = new VBox(8);
        javafx.stage.Stage[] stage = new javafx.stage.Stage[1];
        for (PickRules.CharGroup group : PickRules.SPECIAL) {
            javafx.scene.layout.FlowPane buttons = new javafx.scene.layout.FlowPane(4, 4);
            buttons.setPrefWrapLength(320);
            for (char c : group.characters()) {
                Button pick = new Button(PickRules.charLabel(c));
                pick.setMinWidth(36);
                pick.setTooltip(new Tooltip(String.format("U+%04X", (int) c)));
                pick.setOnAction(e -> {
                    Fields.show(field, PickRules.charLabel(c), () -> ctx.set(c));
                    if (stage[0] != null) stage[0].close();
                });
                buttons.getChildren().add(pick);
            }
            Label title = Styles.on(new Label(group.title()), Styles.DIALOG_SUBHEADING);
            groups.getChildren().add(new VBox(4, title, buttons));
        }
        stage[0] = Modals.form(ctx, "Special character", groups, null);
    }

    /**
     * A colour swatch.
     *
     * <p>The plain one. The SDK's samples a frozen frame of the capture target and is offered instead
     * wherever the SDK is installed — see this class's note.
     */
    public static Node color(ValueContext ctx) {
        Color held = ctx.value(Color.class).orElse(null);
        ColorPicker picker = Styles.on(new ColorPicker(), Styles.INSET_FIELD_FLAT);
        if (held != null) picker.setValue(fx(held));
        picker.setOnAction(e -> ctx.set(awt(picker.getValue())));
        return picker;
    }

    /** A date, out of the platform's own calendar. */
    public static Node date(ValueContext ctx) {
        DatePicker picker = Styles.on(new DatePicker(), Styles.INSET_FIELD_FLAT);
        ctx.value(LocalDate.class).ifPresent(picker::setValue);
        picker.valueProperty().addListener((obs, was, now) -> {
            if (now != null && !now.equals(was)) ctx.set(now);
        });
        return picker;
    }

    /**
     * A time of day: a pill ({@code 07:30}) that opens a 24h clock dial ({@link TimeDial}). OK writes through
     * {@link #commit}; a slot the host could not read opens on midnight, and a value with nanoseconds opens
     * truncated to the second without writing the truncation back unless something is picked.
     *
     * <p>A dial rather than a text field: a person typing {@code 07:30} into a free field has to be told the
     * format, and every format anybody types is one somebody else's locale spells differently.
     */
    public static Node time(ValueContext ctx) {
        Button[] pill = new Button[1];
        pill[0] = Pills.button(timeLabel(ctx), () -> {
            LocalTime before = ctx.value(LocalTime.class).orElse(null);
            TimeDial dial = new TimeDial(before == null ? LocalTime.MIDNIGHT : before.withNano(0));
            Modals.form(ctx, "Time of day", dial.node(), () -> {
                LocalTime after = dial.time();
                if (commit(ctx, before, after, dial.touched())) pill[0].setText(TimeText.pill(after));
            });
        });
        return pill[0];
    }

    /**
     * A time of day at an offset from UTC (feedback 3): the same dial, with the offset picked under it. A slot
     * the host could not read opens on midnight UTC.
     */
    public static Node offsetTime(ValueContext ctx) {
        Button[] pill = new Button[1];
        pill[0] = Pills.button(offsetTimeLabel(ctx), () -> {
            OffsetTime before = ctx.value(OffsetTime.class).orElse(null);
            OffsetTime start = before == null ? OffsetTime.of(0, 0, 0, 0, ZoneOffset.UTC) : before.withNano(0);
            TimeDial dial = new TimeDial(start.toLocalTime(), start.getOffset());
            Modals.form(ctx, "Time of day", dial.node(), () -> {
                OffsetTime after = dial.offsetTime();
                if (commit(ctx, before, after, dial.touched())) pill[0].setText(TimeText.pill(after));
            });
        });
        return pill[0];
    }

    /** What an offset time pill says: {@code 07:30 UTC}, the source as written, or {@code Time…} when empty. */
    static String offsetTimeLabel(ValueContext ctx) {
        return ctx.value(OffsetTime.class).map(TimeText::pill)
                .orElseGet(() -> Slots.sourceOr(ctx, "Time…"));
    }

    // ---- previews: a value shown, not edited ------------------------------------------------------------
    //
    // Here rather than as lambdas in BasicsTypes: a lambda answering `new Label(…)` where a Node is declared
    // makes the verifier load both classes when BasicsTypes loads, so a host without JavaFX could not read
    // this plugin's type list at all. Declared as Node, and only linked when the host draws.

    /** A time of day, read-only. */
    public static Node timePreview(ValueContext ctx) {
        return new Label(timeLabel(ctx));
    }

    /** A time at an offset from UTC, read-only. */
    public static Node offsetTimePreview(ValueContext ctx) {
        return new Label(offsetTimeLabel(ctx));
    }

    /** A length of time, read-only, in words. */
    public static Node durationPreview(ValueContext ctx) {
        return new Label(durationLabel(ctx, ctx.value(Duration.class).orElse(null)));
    }

    /** A day of the week, read-only, short. */
    public static Node dayOfWeekPreview(ValueContext ctx) {
        return new Label(ctx.value(DayOfWeek.class).map(PickRules::shortName)
                .orElseGet(() -> Slots.sourceOr(ctx, "")));
    }

    /** A month, read-only, in full. */
    public static Node monthPreview(ValueContext ctx) {
        return new Label(ctx.value(Month.class).map(PickRules::longName)
                .orElseGet(() -> Slots.sourceOr(ctx, "")));
    }

    /** An offset from UTC: a pill naming it ({@code UTC+02:00}) that opens every offset clocks keep. */
    public static Node zoneOffset(ValueContext ctx) {
        ZoneOffset held = ctx.value(ZoneOffset.class).orElse(null);
        MenuButton pill = Pills.bare(held == null ? Slots.sourceOr(ctx, "Offset…") : TimeText.offset(held));
        for (ZoneOffset offset : TimeText.offsets()) {
            javafx.scene.control.MenuItem item = new javafx.scene.control.MenuItem(TimeText.offset(offset));
            item.setOnAction(e -> {
                pill.setText(TimeText.offset(offset));
                if (!offset.equals(ctx.value(ZoneOffset.class).orElse(null))) ctx.set(offset);
            });
            pill.getItems().add(item);
        }
        return pill;
    }

    /** What a time pill says: {@code 07:30}, the source as written, or {@code Time…} when empty. */
    static String timeLabel(ValueContext ctx) {
        return ctx.value(LocalTime.class).map(TimeText::pill)
                .orElseGet(() -> Slots.sourceOr(ctx, "Time…"));
    }

    /**
     * A length of time: a pill ({@code 1m30s}) that opens preset chips, one spinner per unit and the length in
     * words ({@link DurationPicker}). OK writes through {@link #commit}; a slot the host could not read opens on
     * one second.
     */
    public static Node duration(ValueContext ctx) {
        Button[] pill = new Button[1];
        pill[0] = Pills.button(durationLabel(ctx, ctx.value(Duration.class).orElse(null)), () -> {
            Duration before = ctx.value(Duration.class).orElse(null);
            DurationPicker picker = new DurationPicker(before == null ? 1_000L : before.toMillis());
            Modals.form(ctx, "Duration", picker.node(), () -> {
                Duration after = Duration.ofMillis(picker.millis());
                if (commit(ctx, before, after, picker.touched())) pill[0].setText(durationLabel(ctx, after));
            });
        });
        return pill[0];
    }

    /**
     * What a duration pill says: {@code 1m30s}, or the expression as written when the grammar could not
     * read it, or {@code Duration…} when the slot is empty.
     *
     * <p>Public because it is the one piece of these editors assertable with no JavaFX toolkit; the spelling
     * is {@link DurationText#spell}.
     */
    public static String durationLabel(ValueContext ctx, Duration value) {
        if (value != null) return DurationText.spell(value.toMillis());
        return Slots.sourceOr(ctx, "Duration…");
    }

    /**
     * The one write rule both time pickers share: only what the person picked, and only when it differs from
     * what was read. So opening a picker and pressing OK leaves the file byte-identical, and a source the host
     * could not read ({@code before == null}) is replaced only once something was chosen.
     *
     * @return whether it wrote
     */
    static <T> boolean commit(ValueContext ctx, T before, T after, boolean touched) {
        if (!touched || after == null || after.equals(before)) return false;
        ctx.set(after);
        return true;
    }

    /** The first whole number after which a {@code double} skips some: from there one is shown as Java writes it. */
    private static final double LAST_WHOLE = 0x1p53;

    /** A whole number reads as one — {@code 3}, not {@code 3.0}. */
    private static String trim(double value) {
        return value == Math.rint(value) && Math.abs(value) < LAST_WHOLE
                ? Long.toString(Math.round(value)) : Double.toString(value);
    }

    private static javafx.scene.paint.Color fx(Color awt) {
        return javafx.scene.paint.Color.rgb(awt.getRed(), awt.getGreen(), awt.getBlue());
    }

    private static Color awt(javafx.scene.paint.Color fx) {
        if (fx == null) return Color.WHITE;
        return new Color((int) Math.round(fx.getRed() * 255), (int) Math.round(fx.getGreen() * 255),
                (int) Math.round(fx.getBlue() * 255));
    }
}
