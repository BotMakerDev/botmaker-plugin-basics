# Changelog

All notable changes to `botmaker-plugin-basics` are documented here.

The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and the versions are the git
tags the umbrella's `release.sh` cuts. Write under `## [Unreleased]`: the version number is not knowable
while the prose is being written — it is what the decide pass computes — and the release stamps it onto the
heading in that module's own release commit.

## [Unreleased]

### Changed

- The pom says the plugin has no library to compare (`botmaker.library` is `none`), so `botmaker plugin check` passes.

### Fixed

- **A text or number field only visited keeps what the bot wrote** (2026-12-25): line breaks and tabs, `1_000`, and an
  expression that is not a plain value, which the field now shows as its prompt. The steps of such a number wait until
  a number is typed.
- A text of several lines, or with a tab, is only shown in its row; ⤢ edits it. After OK there the row shows the new
  text, and OK on an unchanged text writes nothing.
- An empty text can replace an expression that is not a plain text: Enter in the empty row, or OK in ⤢'s empty window,
  which shows the expression as its prompt.
- A text, number or character the host refuses is tried again by the next Enter or on leaving the field, and a refused
  step or Special… character leaves the field as it was.
- **A number that does not fit is not written** (2026-12-25): `2147483648` in an `int` stays as typed, marked wrong, with
  the reason as its tooltip, as does `2.6` in a whole number's field, which was rounded. Large whole numbers are kept to the
  last digit, and a step past the last number, or from a text that is no number, does nothing.
- A letter in a box of the Duration window keeps the number the box had; it was read as `0`.
- A day or a month shown read-only shows its expression when it is not a plain value; it was blank.
- A negative duration's pill shows its length with the sign, `-5s`; it said `0s`. In the Duration window, a length past
  the longest one is the longest; it became `0s` (2026-12-25).

## [0.15.1] — 2026-12-23

### Changed

- Built against botmaker-plugin-parent 0.10.1 (was 0.10.0).

## [0.15.0] — 2026-12-21

### Changed

- **The plugin is the module `basics-plugin`** (2026-12-19, the naming standard): its coordinate is
  `com.github.BotMakerDev.botmaker-plugin-basics:basics-plugin`, under the repository's aggregator pom, which keeps
  the version. Its pom names the former coordinate, `com.github.BotMakerDev:botmaker-plugin-basics`, as
  `botmaker.plugin.formerly`, so Studio's upgrade moves a bot that declared it.
- Built against botmaker-plugin-parent 0.10.0 (was 0.9.1).

## [0.14.1] — 2026-12-15

### Changed

- Built against botmaker-plugin-parent 0.9.1 (was 0.9.0).

## [0.14.0] — 2026-12-14

### Changed

- Built against botmaker-plugin-parent 0.9.0 (was 0.8.0).

## [0.13.0] — 2026-11-30

### Changed

- `ParamAnnotationTest` reads `Param` from `botmaker-bot-api`, where the contract moved it (2026-11-29); the plugin's
  own code is unchanged.
- Built against botmaker-plugin-parent 0.8.0 (was 0.7.0).

## [0.12.0] — 2026-11-27

### Changed

- Built against botmaker-plugin-parent 0.7.0 (was 0.6.2).

## [0.11.2] — 2026-11-24

### Changed

- `ParamAnnotationTest` no longer tests a parameter's visibility, which botmaker-studio-api 0.20.0 removes; the
  plugin itself is unchanged.
- Built against botmaker-plugin-parent 0.6.2 (was 0.6.1).

## [0.11.1] — 2026-11-22

### Changed

- Built against botmaker-plugin-parent 0.6.1 (was 0.6.0).

## [0.11.0] — 2026-11-21

### Changed

- Every file states its license and copyright by REUSE (`REUSE.toml`, `LICENSES/`), every Java source starts with
  its SPDX header, and the `reuse` workflow checks both on each push.
- Licensed under PolyForm Noncommercial 1.0.0, copyright LiQiyeDev: free for any noncommercial use, commercial use
  needs a license from LiQiyeDev. Releases up to v0.10.0 stay CC0 1.0.
- Built against botmaker-plugin-parent 0.6.0 (was 0.5.0).

## [0.10.0] — 2026-11-16

### Changed

- Built against botmaker-plugin-parent 0.5.0 (was 0.4.1).

## [0.9.1] — 2026-11-13

### Changed

- Built against botmaker-plugin-parent 0.4.1 (was 0.4.0).

## [0.9.0] — 2026-11-10

- `Duration.ofSeconds(n)`, `ofMinutes(n)` and `ofHours(n)` read as the durations they are (2026-11-09), so a
  hand-written `.takes(Duration.ofSeconds(40))` shows as a value instead of read-only text. A duration is still
  written as `Duration.ofMillis(n)`.

### Changed

- Built against botmaker-plugin-parent 0.4.0 (was 0.2.1).

## [0.8.1] — 2026-11-01

No source changes since v0.8.0; re-released for updated upstream pins.

### Changed

- A number's field has no range any more (2026-10-29): `@Param` lost `min`/`max`, so typed and stepped values are
  written as they are. `PickRules.within` and `rangeLabel` are removed.

## [0.8.0] — 2026-11-01

### Changed

- A number's field has no range any more (2026-10-29): `@Param` lost `min`/`max`, so typed and stepped values are
  written as they are. `PickRules.within` and `rangeLabel` are removed.

## [0.7.0] — 2026-10-28

### Changed

- The pom names `botmaker-plugin-parent` as its `<parent>` (2026-10-28), like every plugin: the contract, the
  toolkit and JavaFX come at the parent's pins, and the compiler, surefire and flatten settings are the parent's.
  The published pom is the same shape (flattened, no parent), and the jar now carries this changelog as
  `META-INF/botmaker/changelog.md`, which Studio shows on upgrade.
- `BasicsTypes` is a `TypeHolder` whose `types()` lists the fourteen types in the picker's order (contract
  0.13.0: a holder says what it gives, nothing reads its fields). `BasicsPluginTest` runs the toolkit's
  `PluginTests.assertDeclared` and `assertListsEveryField`.
- The plugin is declared in its pom (`botmaker.plugin`, kept by flatten in the published pom), not in a
  `META-INF/services` file; its id is its coordinate and its name the pom's `<name>`, now *BotMaker Basics*.
  `BasicsPlugin.ID` and `BasicsPlugin.NAME` are gone.

## [0.6.0] — 2026-10-25

No source changes since v0.5.0; re-released for updated upstream pins.

### Changed

- **The types are named by their class**: `.types(BasicsTypes.class)`, and `BasicsTypes.ALL` is gone. The host
  takes each type field in field order, the picker's order, which is unchanged. Needs the contract's next release.

## [0.5.0] — 2026-10-23

### Changed

- **The types are named by their class**: `.types(BasicsTypes.class)`, and `BasicsTypes.ALL` is gone. The host
  takes each type field in field order, the picker's order, which is unchanged. Needs the contract's next release.

## [0.4.0] — 2026-10-18

No source changes since v0.3.5; re-released for updated upstream pins.

No source changes since v0.3.4; re-released for updated upstream pins.

No source changes since v0.3.3, which never built on JitPack. Its builder (kernel 4.14) refuses the `statx`
syscall that Java 22+ stats every file with, so java could open no jar; `jitpack.yml` now detects that and
preloads `.jitpack/statx.c`, which answers `statx` from `fstatat`.

### Build

- **JitPack builds with `.jitpack/build.sh`**, the umbrella's `tools/jitpack/build.sh`: Maven 3.9.9 and every
  dependency from Google's mirror of Maven Central first, with backoff and Maven's 429 retry, so Central's
  `429 Too Many Requests` no longer loses a tag. The statx shim moved into it.
- **JavaFX 27** (2026-10-18), from 25.0.4, the contract's version; still `provided`.

## [0.3.5] — 2026-10-12

No source changes since v0.3.4; re-released for updated upstream pins.

No source changes since v0.3.3, which never built on JitPack. Its builder (kernel 4.14) refuses the `statx`
syscall that Java 22+ stats every file with, so java could open no jar; `jitpack.yml` now detects that and
preloads `.jitpack/statx.c`, which answers `statx` from `fstatat`.

### Build

- **JitPack builds with `.jitpack/build.sh`**, the umbrella's `tools/jitpack/build.sh`: Maven 3.9.9 and every
  dependency from Google's mirror of Maven Central first, with backoff and Maven's 429 retry, so Central's
  `429 Too Many Requests` no longer loses a tag. The statx shim moved into it.

## [0.3.4] — 2026-10-10

No source changes since v0.3.3, which never built on JitPack. Its builder (kernel 4.14) refuses the `statx`
syscall that Java 22+ stats every file with, so java could open no jar; `jitpack.yml` now detects that and
preloads `.jitpack/statx.c`, which answers `statx` from `fstatat`.

## [0.3.3] — 2026-10-10

No source changes since v0.3.2; re-released for updated upstream pins.

No source changes since v0.3.0. v0.3.1 landed on a broken JitPack builder too (the same tree built by commit
hash passed minutes later), and a tag that built `Error` stays broken.

## [0.3.2] — 2026-10-10

No source changes since v0.3.0. v0.3.1 landed on a broken JitPack builder too (the same tree built by commit
hash passed minutes later), and a tag that built `Error` stays broken.

## [0.3.1] — 2026-10-10

No source changes since v0.3.0, which never built on JitPack: the builder's Maven could not start, and a tag
that built `Error` stays broken. This is v0.3.0 as it was meant to resolve.

### Changed

- JitPack builds with a Temurin 25 and a Maven 3.9.9 the build downloads itself, not the builder's.

## [0.3.0] — 2026-10-10

### Changed

- The pom carries a real version and names the contract's and the toolkit's versions, so a tag's pom says
  what it was built against; `.deps.env` is gone and JitPack runs a plain `mvn install` (umbrella
  `docs/refactor/43-real-versions.md`).
- Published as `com.github.BotMakerDev:botmaker-plugin-basics` (was `com.github.LiQiyeDev`). Tags already
  built under the old groupId still resolve under it.

No source changes since v0.2.0; re-released for updated upstream pins.

No source changes since v0.1.1; re-released for updated upstream pins.

No source changes since v0.1.0; re-released for updated upstream pins.

### Added

- **A time at an offset from UTC.** `OffsetTime` is a basics type, written
  `OffsetTime.of(7, 30, 0, 0, ZoneOffset.UTC)`: the same dial, with the offset picked under it (every offset
  clocks keep, UTC first to hand), and a game's daily reset at 00:00 UTC is one value. `ZoneOffset` is a type
  of its own too, a pill listing the offsets; UTC is written `ZoneOffset.UTC`, any other
  `ZoneOffset.ofHoursMinutes(2, 0)`.
- **`DayOfWeek` and `Month` are basics' types.** A day is a row of seven toggles (Mon–Sun); a month is a pill
  opening the twelve as a grid. They replace the host's generic enum dropdown.
- **`long` is a basics type**, drawn by the whole-number field. A `long` slot, such as an SDK timeout in
  milliseconds, was shown read-only and stayed at the `0` it was dropped with.

### Changed

- **A new `Duration` starts at one second**, not zero. A duration somebody drops is nearly always a wait or a
  timeout, and at zero the wait did nothing and the timeout gave up before looking once.

- **The number field's stepper is the toolkit's `Fields.stepped`**: ▲/▼ and the wheel as before, and now the
  ↑/↓ keys too. Pill labels for an unread value go through `Slots.sourceOr`.
- **Declared through the contract's steps, with no toolkit class.** `BasicsPlugin` is one
  `StudioPlugin.id(ID).named(NAME).types(() -> BasicsTypes.ALL)` on `DeclaredPlugin`; each type is
  `PluginType.value(…)`, its factory a method reference (`LocalDate::of`, `Color::new`) and its parts accessors,
  so no method is named by string. **A value a file writes out of range** — `new Color(300, 0, 0)`,
  `LocalDate.of(2026, 13, 1)` — now builds nothing and is shown as written, where it was pulled in or replaced
  by the fresh value.
- **`BasicsTypes` declares each type as one constant** (`TEXT`, `FLAG`, …, `MONTH`) built with the toolkit's
  `Types`; the thirteen nested `…Type` classes and the private `method` helper are gone. `ALL` is unchanged
  in content and order. Breaking for code that named a nested class; nothing outside this module did.

### Fixed

- **`botmaker plugin validate` checks this plugin's types headless.** A preview written `new Label(…)` made
  the verifier load JavaFX when the type list loaded, so on the registry's CI the value-type, record and
  managed checks were skipped as "could not be linked". The previews are `BasicsEditors` methods declared as
  `Node`; `BasicsPluginHeadlessTest` reads the list with no JavaFX on the classpath.

- **The time dial's hand drags**, and hours, minutes and seconds are three boxes you can type in. Clicking the
  hours or minutes box shows that ring; a letter or an out-of-range number is refused and the box keeps its
  value (it threw). The words say "on this computer's clock" for a local time, and the offset for the other.
- **The character picker explains itself.** The ⋯ menu is gone: **Special…** opens the hard-to-type
  characters in three labelled groups (Invisible, Separators, Brackets & quotes), and the field's tooltip says
  a character is text, where a `Key` is something pressed. `PickRules.SPECIAL` holds the groups.
- **A number keeps to its declared range.** The stepper stops at `@Param(min, max)`, a typed value outside
  is pulled to the nearest end (a whole number to the nearest whole one inside), and the empty field and its
  tooltip say the range ("0 – 1", "at most 10").
- **The on/off switch is red Off, green On**, as well as saying so.
- **All eleven types implement `EditableType`** (contract 0.3.0): basics draws every type it declares.
- **Numbers step.** ▲/▼ and the scroll wheel move a whole number by one and a decimal by its last written
  place (a tenth at least); Shift is ×10.
- **A flag is an On/Off switch**, its state in words.
- **Text opens as several lines** with ⤢. **A character** shows `space`, `tab`, `newline` by name, reads
  them back when typed, and ⋯ offers common separators.
- **A time of day is picked on a clock.** A `LocalTime` slot is a pill (`07:30`, `07:30:15` when the seconds
  are not zero) opening a 24h clock dial — outer ring 1–12, inner 13–00, then the minutes — with a seconds
  box, quick times (`00:00`, `06:00`, `12:00`, `18:00`), Now (written as a fixed time, never
  `LocalTime.now()`) and the time in words (`= 7:30 in the morning`). It replaces the three inline boxes, so
  the block gets narrower. The same write rule as Duration below; a time with nanoseconds keeps them unless
  something is picked.
- **Duration is picked, not typed.** A Duration slot is a pill (`1m30s`) that opens preset chips
  (`100ms` … `1h`), one spinner per unit that carries into the next (`59s` ▴ is `1m0s`, never below zero) and
  the length in words (`= 1 minute 30 seconds`). OK writes only what was picked and only when it changed, so
  opening it and pressing OK leaves the file as it was. It is the only Duration editor now: the SDK's copy is
  deleted. A Choices row shows the same pill text.

### Removed

- **`managed.ManagedValues`** — the `@Managed` runtime is the contract's (`com.botmaker.plugin.api.managed`),
  typed by the plugin's `ManagedValue<T>`.
- **`store.PluginData` and `store.Settings`**, with the Jackson dependency they needed. Nothing called them:
  a plugin's values are Java in the bot. `BasicsPlugin.ID` is its own constant. Nothing here runs in a bot any
  more, so `BasicsIsBotSafeTest` is gone too.

## [0.2.0] — 2026-10-05

No source changes since v0.1.1; re-released for updated upstream pins.

No source changes since v0.1.0; re-released for updated upstream pins.

### Added

- **A time at an offset from UTC.** `OffsetTime` is a basics type, written
  `OffsetTime.of(7, 30, 0, 0, ZoneOffset.UTC)`: the same dial, with the offset picked under it (every offset
  clocks keep, UTC first to hand), and a game's daily reset at 00:00 UTC is one value. `ZoneOffset` is a type
  of its own too, a pill listing the offsets; UTC is written `ZoneOffset.UTC`, any other
  `ZoneOffset.ofHoursMinutes(2, 0)`.
- **`DayOfWeek` and `Month` are basics' types.** A day is a row of seven toggles (Mon–Sun); a month is a pill
  opening the twelve as a grid. They replace the host's generic enum dropdown.
- **`long` is a basics type**, drawn by the whole-number field. A `long` slot, such as an SDK timeout in
  milliseconds, was shown read-only and stayed at the `0` it was dropped with.

### Changed

- **A new `Duration` starts at one second**, not zero. A duration somebody drops is nearly always a wait or a
  timeout, and at zero the wait did nothing and the timeout gave up before looking once.

- **The number field's stepper is the toolkit's `Fields.stepped`**: ▲/▼ and the wheel as before, and now the
  ↑/↓ keys too. Pill labels for an unread value go through `Slots.sourceOr`.
- **Declared through the contract's steps, with no toolkit class.** `BasicsPlugin` is one
  `StudioPlugin.id(ID).named(NAME).types(() -> BasicsTypes.ALL)` on `DeclaredPlugin`; each type is
  `PluginType.value(…)`, its factory a method reference (`LocalDate::of`, `Color::new`) and its parts accessors,
  so no method is named by string. **A value a file writes out of range** — `new Color(300, 0, 0)`,
  `LocalDate.of(2026, 13, 1)` — now builds nothing and is shown as written, where it was pulled in or replaced
  by the fresh value.
- **`BasicsTypes` declares each type as one constant** (`TEXT`, `FLAG`, …, `MONTH`) built with the toolkit's
  `Types`; the thirteen nested `…Type` classes and the private `method` helper are gone. `ALL` is unchanged
  in content and order. Breaking for code that named a nested class; nothing outside this module did.

### Fixed

- **`botmaker plugin validate` checks this plugin's types headless.** A preview written `new Label(…)` made
  the verifier load JavaFX when the type list loaded, so on the registry's CI the value-type, record and
  managed checks were skipped as "could not be linked". The previews are `BasicsEditors` methods declared as
  `Node`; `BasicsPluginHeadlessTest` reads the list with no JavaFX on the classpath.

- **The time dial's hand drags**, and hours, minutes and seconds are three boxes you can type in. Clicking the
  hours or minutes box shows that ring; a letter or an out-of-range number is refused and the box keeps its
  value (it threw). The words say "on this computer's clock" for a local time, and the offset for the other.
- **The character picker explains itself.** The ⋯ menu is gone: **Special…** opens the hard-to-type
  characters in three labelled groups (Invisible, Separators, Brackets & quotes), and the field's tooltip says
  a character is text, where a `Key` is something pressed. `PickRules.SPECIAL` holds the groups.
- **A number keeps to its declared range.** The stepper stops at `@Param(min, max)`, a typed value outside
  is pulled to the nearest end (a whole number to the nearest whole one inside), and the empty field and its
  tooltip say the range ("0 – 1", "at most 10").
- **The on/off switch is red Off, green On**, as well as saying so.
- **All eleven types implement `EditableType`** (contract 0.3.0): basics draws every type it declares.
- **Numbers step.** ▲/▼ and the scroll wheel move a whole number by one and a decimal by its last written
  place (a tenth at least); Shift is ×10.
- **A flag is an On/Off switch**, its state in words.
- **Text opens as several lines** with ⤢. **A character** shows `space`, `tab`, `newline` by name, reads
  them back when typed, and ⋯ offers common separators.
- **A time of day is picked on a clock.** A `LocalTime` slot is a pill (`07:30`, `07:30:15` when the seconds
  are not zero) opening a 24h clock dial — outer ring 1–12, inner 13–00, then the minutes — with a seconds
  box, quick times (`00:00`, `06:00`, `12:00`, `18:00`), Now (written as a fixed time, never
  `LocalTime.now()`) and the time in words (`= 7:30 in the morning`). It replaces the three inline boxes, so
  the block gets narrower. The same write rule as Duration below; a time with nanoseconds keeps them unless
  something is picked.
- **Duration is picked, not typed.** A Duration slot is a pill (`1m30s`) that opens preset chips
  (`100ms` … `1h`), one spinner per unit that carries into the next (`59s` ▴ is `1m0s`, never below zero) and
  the length in words (`= 1 minute 30 seconds`). OK writes only what was picked and only when it changed, so
  opening it and pressing OK leaves the file as it was. It is the only Duration editor now: the SDK's copy is
  deleted. A Choices row shows the same pill text.

### Removed

- **`managed.ManagedValues`** — the `@Managed` runtime is the contract's (`com.botmaker.plugin.api.managed`),
  typed by the plugin's `ManagedValue<T>`.
- **`store.PluginData` and `store.Settings`**, with the Jackson dependency they needed. Nothing called them:
  a plugin's values are Java in the bot. `BasicsPlugin.ID` is its own constant. Nothing here runs in a bot any
  more, so `BasicsIsBotSafeTest` is gone too.

## [0.1.1] — 2026-10-01

No source changes since v0.1.0; re-released for updated upstream pins.

### Added

- **A time at an offset from UTC.** `OffsetTime` is a basics type, written
  `OffsetTime.of(7, 30, 0, 0, ZoneOffset.UTC)`: the same dial, with the offset picked under it (every offset
  clocks keep, UTC first to hand), and a game's daily reset at 00:00 UTC is one value. `ZoneOffset` is a type
  of its own too, a pill listing the offsets; UTC is written `ZoneOffset.UTC`, any other
  `ZoneOffset.ofHoursMinutes(2, 0)`.
- **`DayOfWeek` and `Month` are basics' types.** A day is a row of seven toggles (Mon–Sun); a month is a pill
  opening the twelve as a grid. They replace the host's generic enum dropdown.
- **`long` is a basics type**, drawn by the whole-number field. A `long` slot, such as an SDK timeout in
  milliseconds, was shown read-only and stayed at the `0` it was dropped with.

### Changed

- **A new `Duration` starts at one second**, not zero. A duration somebody drops is nearly always a wait or a
  timeout, and at zero the wait did nothing and the timeout gave up before looking once.

- **The number field's stepper is the toolkit's `Fields.stepped`**: ▲/▼ and the wheel as before, and now the
  ↑/↓ keys too. Pill labels for an unread value go through `Slots.sourceOr`.
- **Declared through the contract's steps, with no toolkit class.** `BasicsPlugin` is one
  `StudioPlugin.id(ID).named(NAME).types(() -> BasicsTypes.ALL)` on `DeclaredPlugin`; each type is
  `PluginType.value(…)`, its factory a method reference (`LocalDate::of`, `Color::new`) and its parts accessors,
  so no method is named by string. **A value a file writes out of range** — `new Color(300, 0, 0)`,
  `LocalDate.of(2026, 13, 1)` — now builds nothing and is shown as written, where it was pulled in or replaced
  by the fresh value.
- **`BasicsTypes` declares each type as one constant** (`TEXT`, `FLAG`, …, `MONTH`) built with the toolkit's
  `Types`; the thirteen nested `…Type` classes and the private `method` helper are gone. `ALL` is unchanged
  in content and order. Breaking for code that named a nested class; nothing outside this module did.

### Fixed

- **`botmaker plugin validate` checks this plugin's types headless.** A preview written `new Label(…)` made
  the verifier load JavaFX when the type list loaded, so on the registry's CI the value-type, record and
  managed checks were skipped as "could not be linked". The previews are `BasicsEditors` methods declared as
  `Node`; `BasicsPluginHeadlessTest` reads the list with no JavaFX on the classpath.

- **The time dial's hand drags**, and hours, minutes and seconds are three boxes you can type in. Clicking the
  hours or minutes box shows that ring; a letter or an out-of-range number is refused and the box keeps its
  value (it threw). The words say "on this computer's clock" for a local time, and the offset for the other.
- **The character picker explains itself.** The ⋯ menu is gone: **Special…** opens the hard-to-type
  characters in three labelled groups (Invisible, Separators, Brackets & quotes), and the field's tooltip says
  a character is text, where a `Key` is something pressed. `PickRules.SPECIAL` holds the groups.
- **A number keeps to its declared range.** The stepper stops at `@Param(min, max)`, a typed value outside
  is pulled to the nearest end (a whole number to the nearest whole one inside), and the empty field and its
  tooltip say the range ("0 – 1", "at most 10").
- **The on/off switch is red Off, green On**, as well as saying so.
- **All eleven types implement `EditableType`** (contract 0.3.0): basics draws every type it declares.
- **Numbers step.** ▲/▼ and the scroll wheel move a whole number by one and a decimal by its last written
  place (a tenth at least); Shift is ×10.
- **A flag is an On/Off switch**, its state in words.
- **Text opens as several lines** with ⤢. **A character** shows `space`, `tab`, `newline` by name, reads
  them back when typed, and ⋯ offers common separators.
- **A time of day is picked on a clock.** A `LocalTime` slot is a pill (`07:30`, `07:30:15` when the seconds
  are not zero) opening a 24h clock dial — outer ring 1–12, inner 13–00, then the minutes — with a seconds
  box, quick times (`00:00`, `06:00`, `12:00`, `18:00`), Now (written as a fixed time, never
  `LocalTime.now()`) and the time in words (`= 7:30 in the morning`). It replaces the three inline boxes, so
  the block gets narrower. The same write rule as Duration below; a time with nanoseconds keeps them unless
  something is picked.
- **Duration is picked, not typed.** A Duration slot is a pill (`1m30s`) that opens preset chips
  (`100ms` … `1h`), one spinner per unit that carries into the next (`59s` ▴ is `1m0s`, never below zero) and
  the length in words (`= 1 minute 30 seconds`). OK writes only what was picked and only when it changed, so
  opening it and pressing OK leaves the file as it was. It is the only Duration editor now: the SDK's copy is
  deleted. A Choices row shows the same pill text.

### Removed

- **`managed.ManagedValues`** — the `@Managed` runtime is the contract's (`com.botmaker.plugin.api.managed`),
  typed by the plugin's `ManagedValue<T>`.
- **`store.PluginData` and `store.Settings`**, with the Jackson dependency they needed. Nothing called them:
  a plugin's values are Java in the bot. `BasicsPlugin.ID` is its own constant. Nothing here runs in a bot any
  more, so `BasicsIsBotSafeTest` is gone too.

## [0.1.0] — 2026-09-29

### Added

- **A time at an offset from UTC.** `OffsetTime` is a basics type, written
  `OffsetTime.of(7, 30, 0, 0, ZoneOffset.UTC)`: the same dial, with the offset picked under it (every offset
  clocks keep, UTC first to hand), and a game's daily reset at 00:00 UTC is one value. `ZoneOffset` is a type
  of its own too, a pill listing the offsets; UTC is written `ZoneOffset.UTC`, any other
  `ZoneOffset.ofHoursMinutes(2, 0)`.
- **`DayOfWeek` and `Month` are basics' types.** A day is a row of seven toggles (Mon–Sun); a month is a pill
  opening the twelve as a grid. They replace the host's generic enum dropdown.
- **`long` is a basics type**, drawn by the whole-number field. A `long` slot, such as an SDK timeout in
  milliseconds, was shown read-only and stayed at the `0` it was dropped with.

### Changed

- **A new `Duration` starts at one second**, not zero. A duration somebody drops is nearly always a wait or a
  timeout, and at zero the wait did nothing and the timeout gave up before looking once.

- **The number field's stepper is the toolkit's `Fields.stepped`**: ▲/▼ and the wheel as before, and now the
  ↑/↓ keys too. Pill labels for an unread value go through `Slots.sourceOr`.
- **Declared through the contract's steps, with no toolkit class.** `BasicsPlugin` is one
  `StudioPlugin.id(ID).named(NAME).types(() -> BasicsTypes.ALL)` on `DeclaredPlugin`; each type is
  `PluginType.value(…)`, its factory a method reference (`LocalDate::of`, `Color::new`) and its parts accessors,
  so no method is named by string. **A value a file writes out of range** — `new Color(300, 0, 0)`,
  `LocalDate.of(2026, 13, 1)` — now builds nothing and is shown as written, where it was pulled in or replaced
  by the fresh value.
- **`BasicsTypes` declares each type as one constant** (`TEXT`, `FLAG`, …, `MONTH`) built with the toolkit's
  `Types`; the thirteen nested `…Type` classes and the private `method` helper are gone. `ALL` is unchanged
  in content and order. Breaking for code that named a nested class; nothing outside this module did.

### Fixed

- **`botmaker plugin validate` checks this plugin's types headless.** A preview written `new Label(…)` made
  the verifier load JavaFX when the type list loaded, so on the registry's CI the value-type, record and
  managed checks were skipped as "could not be linked". The previews are `BasicsEditors` methods declared as
  `Node`; `BasicsPluginHeadlessTest` reads the list with no JavaFX on the classpath.

- **The time dial's hand drags**, and hours, minutes and seconds are three boxes you can type in. Clicking the
  hours or minutes box shows that ring; a letter or an out-of-range number is refused and the box keeps its
  value (it threw). The words say "on this computer's clock" for a local time, and the offset for the other.
- **The character picker explains itself.** The ⋯ menu is gone: **Special…** opens the hard-to-type
  characters in three labelled groups (Invisible, Separators, Brackets & quotes), and the field's tooltip says
  a character is text, where a `Key` is something pressed. `PickRules.SPECIAL` holds the groups.
- **A number keeps to its declared range.** The stepper stops at `@Param(min, max)`, a typed value outside
  is pulled to the nearest end (a whole number to the nearest whole one inside), and the empty field and its
  tooltip say the range ("0 – 1", "at most 10").
- **The on/off switch is red Off, green On**, as well as saying so.
- **All eleven types implement `EditableType`** (contract 0.3.0): basics draws every type it declares.
- **Numbers step.** ▲/▼ and the scroll wheel move a whole number by one and a decimal by its last written
  place (a tenth at least); Shift is ×10.
- **A flag is an On/Off switch**, its state in words.
- **Text opens as several lines** with ⤢. **A character** shows `space`, `tab`, `newline` by name, reads
  them back when typed, and ⋯ offers common separators.
- **A time of day is picked on a clock.** A `LocalTime` slot is a pill (`07:30`, `07:30:15` when the seconds
  are not zero) opening a 24h clock dial — outer ring 1–12, inner 13–00, then the minutes — with a seconds
  box, quick times (`00:00`, `06:00`, `12:00`, `18:00`), Now (written as a fixed time, never
  `LocalTime.now()`) and the time in words (`= 7:30 in the morning`). It replaces the three inline boxes, so
  the block gets narrower. The same write rule as Duration below; a time with nanoseconds keeps them unless
  something is picked.
- **Duration is picked, not typed.** A Duration slot is a pill (`1m30s`) that opens preset chips
  (`100ms` … `1h`), one spinner per unit that carries into the next (`59s` ▴ is `1m0s`, never below zero) and
  the length in words (`= 1 minute 30 seconds`). OK writes only what was picked and only when it changed, so
  opening it and pressing OK leaves the file as it was. It is the only Duration editor now: the SDK's copy is
  deleted. A Choices row shows the same pill text.

### Removed

- **`managed.ManagedValues`** — the `@Managed` runtime is the contract's (`com.botmaker.plugin.api.managed`),
  typed by the plugin's `ManagedValue<T>`.
- **`store.PluginData` and `store.Settings`**, with the Jackson dependency they needed. Nothing called them:
  a plugin's values are Java in the bot. `BasicsPlugin.ID` is its own constant. Nothing here runs in a bot any
  more, so `BasicsIsBotSafeTest` is gone too.

## [0.0.10] — 2026-09-27

No source changes since v0.0.9; re-released for updated upstream pins.

No source changes since v0.0.8; re-released for updated upstream pins.

### Added

- **`values/BasicsTypes`** — the nine, one class each, every method abstract: the class it is, a `fresh()`
  that returns a real value rather than a Java expression as text, and the editor. `Color`, `LocalDate`,
  `LocalTime` and `Duration` also implement `ComponentType`, which is what the host writes
  `java.time.Duration.ofMillis(3000L)` and `new java.awt.Color(255, 0, 0)` from — the *components*, never a
  `decode(…)` or a `parse(…)` that can throw at class initialisation.
- **`values/BasicsEditors`** — the widgets for those nine, lifted out of Studio's own `ValueEditors`, which
  drew them off a value-type id. A `switch` on `"DATE"` in the host is the host holding one plugin's
  vocabulary; basics declares the type, so basics draws it. Nothing here is generic and nothing here is
  meant to be: the reusable shapes stay in `botmaker-plugin-toolkit`.

### Changed

- **`LocalDate.of`, `LocalTime.of` and `Duration.ofMillis` are declared as the `Method`s they are**, the
  contract's `ComponentType.factory()` being an `Executable` now; a date, a time and a duration are written
  exactly as before.

### Removed

- **`values/JdkText` and `values/BasicsValueTypes`**, the two halves of the stored-text reader. Nothing
  stores text: a user parameter is a `@Param` field (2026-09-17) and a plugin's values are `@Managed`
  methods (2026-09-21), so `parse` and `store` had no caller. The writing half that *was* still wired was
  wrong — a leaf round-tripped Java through wire text through `literal(parse(java))`, and a
  `java.awt.Color` parameter opened and closed with no edit came back rewritten.
- **`params/Param` and `managed/Managed`**, moved to `com.botmaker.plugin.api.params` and
  `…api.managed`. They were held here because this module declares the contract `provided` and a bot
  therefore had no contract jar, and both annotations land on a bot's *own* declarations. The SDK brings
  the contract at `compile` now. `ManagedValues` — bot-side, and the thing that reads `@Managed` at run
  time — reflects against the contract's copy, and `BasicsIsBotSafeTest` names those two packages as the
  ones that legitimately travel to a bot.
- **The persisted value-type ids** (`TEXT`, `YES_NO`, `DURATION`, …) with `ValueType`. The identity is the
  Java class a field is declared as, and has been since a parameter became a `@Param` field; the ids were
  the last thing still reading the enum vocabulary and nothing wrote one.
- **`store/ProjectStore` and `store/PluginStore`, folded into `PluginData`.** They were two layers under
  one file name, built for a store with several customers, and they ended with one and a half:
  `FlowLayout`'s card positions and `Settings.forPlugin`. Everything else they held now lives in the bot's
  own Java — a parameter is a `@Param` field, a plugin's value is a `@Managed` method, the flow is a `Flow`,
  and the capture source went the same way in this release.
  `PluginData` gains `load(pluginId, name)` (the document off a bot's classpath) and `convert(node, type)`
  (a document as a record); `read(name)` now answers the `JsonNode` directly rather than a wrapper, and
  `write` does its own I/O. **Every failure answer is unchanged** — absent, unreadable, unparseable and
  shape-wrong all read as empty, an unparseable file says so once on `System.err`, and writing throws. They
  were kept verbatim rather than re-decided, so a plugin sees no difference. `Settings` is untouched in
  shape and is still the only bot-side reader.

### Added

- **`managed/ManagedValues`** — hands a bot's `@Managed` values to the plugins that own them, so no bot
  writes an `install()`. `claim(id, sink)` is a plugin's library half saying it takes an id; `install(Class…)`
  invokes every `public static` no-argument `@Managed` method on each class named and dispatches what it
  returns. It sits beside `@Managed` because that is where the annotation lives and both are on every bot's
  classpath.
  An unclaimed id, a method that throws and a values class that cannot be read are each one line on
  `System.err` and never a throw — the first is the ordinary state of a bot whose pom no longer names that
  plugin. `@Managed` on a *type* installs nothing: it marks constants the bot names at its use sites.
  **Claim ordering needs no registry file**: `install` invokes a method before dispatching its value, and
  invoking links the declared return type, so a plugin claiming from that type's static initialiser is
  always registered in time.

### Removed

- **`store/ParameterStore` (582 lines) and `store/StoredForms`**, with `PluginData.PARAMETERS`. A plugin was
  to declare its rows through `ParameterStore.declare` and the host was to read them back through the
  contract. **`declare` had no caller anywhere** — not in this module, not in the SDK, not in Studio — so the
  only rows the store ever returned were whatever sat in a project written before 2026-09-17, and the file it
  kept them in was never written again. A second reader of a format nothing writes is what the umbrella
  `CLAUDE.md` forbids by name; it is the same failure shape as `ValueCodec.wireOfLiteral`, and here the half
  nobody wrote was the writing half.
  A parameter is a `@Param` static field in the bot's own Java, read and written off the syntax tree.
  **A plugin that wants a row of its own puts a `@Param` field in the file it ships** — the host's walk of
  the bot's sources finds it with no store, no file format and no contract surface.
  `Settings` and `ValueGrammar` are untouched: a plugin's own flags are not rows, and a running bot still
  reads them.

### Changed

- **Recompiled against the contract's new packages** — imports only, no behaviour change. See
  `botmaker-studio-api`'s changelog for the old → new table.

## [0.0.9] — 2026-09-26

No source changes since v0.0.8; re-released for updated upstream pins.

### Added

- **`values/BasicsTypes`** — the nine, one class each, every method abstract: the class it is, a `fresh()`
  that returns a real value rather than a Java expression as text, and the editor. `Color`, `LocalDate`,
  `LocalTime` and `Duration` also implement `ComponentType`, which is what the host writes
  `java.time.Duration.ofMillis(3000L)` and `new java.awt.Color(255, 0, 0)` from — the *components*, never a
  `decode(…)` or a `parse(…)` that can throw at class initialisation.
- **`values/BasicsEditors`** — the widgets for those nine, lifted out of Studio's own `ValueEditors`, which
  drew them off a value-type id. A `switch` on `"DATE"` in the host is the host holding one plugin's
  vocabulary; basics declares the type, so basics draws it. Nothing here is generic and nothing here is
  meant to be: the reusable shapes stay in `botmaker-plugin-toolkit`.

### Changed

- **`LocalDate.of`, `LocalTime.of` and `Duration.ofMillis` are declared as the `Method`s they are**, the
  contract's `ComponentType.factory()` being an `Executable` now; a date, a time and a duration are written
  exactly as before.

### Removed

- **`values/JdkText` and `values/BasicsValueTypes`**, the two halves of the stored-text reader. Nothing
  stores text: a user parameter is a `@Param` field (2026-09-17) and a plugin's values are `@Managed`
  methods (2026-09-21), so `parse` and `store` had no caller. The writing half that *was* still wired was
  wrong — a leaf round-tripped Java through wire text through `literal(parse(java))`, and a
  `java.awt.Color` parameter opened and closed with no edit came back rewritten.
- **`params/Param` and `managed/Managed`**, moved to `com.botmaker.plugin.api.params` and
  `…api.managed`. They were held here because this module declares the contract `provided` and a bot
  therefore had no contract jar, and both annotations land on a bot's *own* declarations. The SDK brings
  the contract at `compile` now. `ManagedValues` — bot-side, and the thing that reads `@Managed` at run
  time — reflects against the contract's copy, and `BasicsIsBotSafeTest` names those two packages as the
  ones that legitimately travel to a bot.
- **The persisted value-type ids** (`TEXT`, `YES_NO`, `DURATION`, …) with `ValueType`. The identity is the
  Java class a field is declared as, and has been since a parameter became a `@Param` field; the ids were
  the last thing still reading the enum vocabulary and nothing wrote one.
- **`store/ProjectStore` and `store/PluginStore`, folded into `PluginData`.** They were two layers under
  one file name, built for a store with several customers, and they ended with one and a half:
  `FlowLayout`'s card positions and `Settings.forPlugin`. Everything else they held now lives in the bot's
  own Java — a parameter is a `@Param` field, a plugin's value is a `@Managed` method, the flow is a `Flow`,
  and the capture source went the same way in this release.
  `PluginData` gains `load(pluginId, name)` (the document off a bot's classpath) and `convert(node, type)`
  (a document as a record); `read(name)` now answers the `JsonNode` directly rather than a wrapper, and
  `write` does its own I/O. **Every failure answer is unchanged** — absent, unreadable, unparseable and
  shape-wrong all read as empty, an unparseable file says so once on `System.err`, and writing throws. They
  were kept verbatim rather than re-decided, so a plugin sees no difference. `Settings` is untouched in
  shape and is still the only bot-side reader.

### Added

- **`managed/ManagedValues`** — hands a bot's `@Managed` values to the plugins that own them, so no bot
  writes an `install()`. `claim(id, sink)` is a plugin's library half saying it takes an id; `install(Class…)`
  invokes every `public static` no-argument `@Managed` method on each class named and dispatches what it
  returns. It sits beside `@Managed` because that is where the annotation lives and both are on every bot's
  classpath.
  An unclaimed id, a method that throws and a values class that cannot be read are each one line on
  `System.err` and never a throw — the first is the ordinary state of a bot whose pom no longer names that
  plugin. `@Managed` on a *type* installs nothing: it marks constants the bot names at its use sites.
  **Claim ordering needs no registry file**: `install` invokes a method before dispatching its value, and
  invoking links the declared return type, so a plugin claiming from that type's static initialiser is
  always registered in time.

### Removed

- **`store/ParameterStore` (582 lines) and `store/StoredForms`**, with `PluginData.PARAMETERS`. A plugin was
  to declare its rows through `ParameterStore.declare` and the host was to read them back through the
  contract. **`declare` had no caller anywhere** — not in this module, not in the SDK, not in Studio — so the
  only rows the store ever returned were whatever sat in a project written before 2026-09-17, and the file it
  kept them in was never written again. A second reader of a format nothing writes is what the umbrella
  `CLAUDE.md` forbids by name; it is the same failure shape as `ValueCodec.wireOfLiteral`, and here the half
  nobody wrote was the writing half.
  A parameter is a `@Param` static field in the bot's own Java, read and written off the syntax tree.
  **A plugin that wants a row of its own puts a `@Param` field in the file it ships** — the host's walk of
  the bot's sources finds it with no store, no file format and no contract surface.
  `Settings` and `ValueGrammar` are untouched: a plugin's own flags are not rows, and a running bot still
  reads them.

### Changed

- **Recompiled against the contract's new packages** — imports only, no behaviour change. See
  `botmaker-studio-api`'s changelog for the old → new table.

## [0.0.8] — 2026-09-23

### Added

- **`values/BasicsTypes`** — the nine, one class each, every method abstract: the class it is, a `fresh()`
  that returns a real value rather than a Java expression as text, and the editor. `Color`, `LocalDate`,
  `LocalTime` and `Duration` also implement `ComponentType`, which is what the host writes
  `java.time.Duration.ofMillis(3000L)` and `new java.awt.Color(255, 0, 0)` from — the *components*, never a
  `decode(…)` or a `parse(…)` that can throw at class initialisation.
- **`values/BasicsEditors`** — the widgets for those nine, lifted out of Studio's own `ValueEditors`, which
  drew them off a value-type id. A `switch` on `"DATE"` in the host is the host holding one plugin's
  vocabulary; basics declares the type, so basics draws it. Nothing here is generic and nothing here is
  meant to be: the reusable shapes stay in `botmaker-plugin-toolkit`.

### Changed

- **`LocalDate.of`, `LocalTime.of` and `Duration.ofMillis` are declared as the `Method`s they are**, the
  contract's `ComponentType.factory()` being an `Executable` now; a date, a time and a duration are written
  exactly as before.

### Removed

- **`values/JdkText` and `values/BasicsValueTypes`**, the two halves of the stored-text reader. Nothing
  stores text: a user parameter is a `@Param` field (2026-09-17) and a plugin's values are `@Managed`
  methods (2026-09-21), so `parse` and `store` had no caller. The writing half that *was* still wired was
  wrong — a leaf round-tripped Java through wire text through `literal(parse(java))`, and a
  `java.awt.Color` parameter opened and closed with no edit came back rewritten.
- **`params/Param` and `managed/Managed`**, moved to `com.botmaker.plugin.api.params` and
  `…api.managed`. They were held here because this module declares the contract `provided` and a bot
  therefore had no contract jar, and both annotations land on a bot's *own* declarations. The SDK brings
  the contract at `compile` now. `ManagedValues` — bot-side, and the thing that reads `@Managed` at run
  time — reflects against the contract's copy, and `BasicsIsBotSafeTest` names those two packages as the
  ones that legitimately travel to a bot.
- **The persisted value-type ids** (`TEXT`, `YES_NO`, `DURATION`, …) with `ValueType`. The identity is the
  Java class a field is declared as, and has been since a parameter became a `@Param` field; the ids were
  the last thing still reading the enum vocabulary and nothing wrote one.
- **`store/ProjectStore` and `store/PluginStore`, folded into `PluginData`.** They were two layers under
  one file name, built for a store with several customers, and they ended with one and a half:
  `FlowLayout`'s card positions and `Settings.forPlugin`. Everything else they held now lives in the bot's
  own Java — a parameter is a `@Param` field, a plugin's value is a `@Managed` method, the flow is a `Flow`,
  and the capture source went the same way in this release.
  `PluginData` gains `load(pluginId, name)` (the document off a bot's classpath) and `convert(node, type)`
  (a document as a record); `read(name)` now answers the `JsonNode` directly rather than a wrapper, and
  `write` does its own I/O. **Every failure answer is unchanged** — absent, unreadable, unparseable and
  shape-wrong all read as empty, an unparseable file says so once on `System.err`, and writing throws. They
  were kept verbatim rather than re-decided, so a plugin sees no difference. `Settings` is untouched in
  shape and is still the only bot-side reader.

### Added

- **`managed/ManagedValues`** — hands a bot's `@Managed` values to the plugins that own them, so no bot
  writes an `install()`. `claim(id, sink)` is a plugin's library half saying it takes an id; `install(Class…)`
  invokes every `public static` no-argument `@Managed` method on each class named and dispatches what it
  returns. It sits beside `@Managed` because that is where the annotation lives and both are on every bot's
  classpath.
  An unclaimed id, a method that throws and a values class that cannot be read are each one line on
  `System.err` and never a throw — the first is the ordinary state of a bot whose pom no longer names that
  plugin. `@Managed` on a *type* installs nothing: it marks constants the bot names at its use sites.
  **Claim ordering needs no registry file**: `install` invokes a method before dispatching its value, and
  invoking links the declared return type, so a plugin claiming from that type's static initialiser is
  always registered in time.

### Removed

- **`store/ParameterStore` (582 lines) and `store/StoredForms`**, with `PluginData.PARAMETERS`. A plugin was
  to declare its rows through `ParameterStore.declare` and the host was to read them back through the
  contract. **`declare` had no caller anywhere** — not in this module, not in the SDK, not in Studio — so the
  only rows the store ever returned were whatever sat in a project written before 2026-09-17, and the file it
  kept them in was never written again. A second reader of a format nothing writes is what the umbrella
  `CLAUDE.md` forbids by name; it is the same failure shape as `ValueCodec.wireOfLiteral`, and here the half
  nobody wrote was the writing half.
  A parameter is a `@Param` static field in the bot's own Java, read and written off the syntax tree.
  **A plugin that wants a row of its own puts a `@Param` field in the file it ships** — the host's walk of
  the bot's sources finds it with no store, no file format and no contract surface.
  `Settings` and `ValueGrammar` are untouched: a plugin's own flags are not rows, and a running bot still
  reads them.

### Changed

- **Recompiled against the contract's new packages** — imports only, no behaviour change. See
  `botmaker-studio-api`'s changelog for the old → new table.

## [0.0.7] — 2026-09-21

### Changed

- **Recompiled against the contract's new packages** — imports only, no behaviour change. See
  `botmaker-studio-api`'s changelog for the old → new table.

## [0.0.6] — 2026-09-21

### Removed

- **`Settings.load`, `loadAll`, `enabled`, `declares` and `use`, with `ValueGrammar`, `BasicsGrammar` and
  the `ServiceLoader` that found them.** They read a bot's parameters and its activity enable flags out of
  `activities.json`. Neither lives there any more: a user parameter is a `@Param` field in the bot's own
  Java and an activity's enable flag is part of the `Flow` value the bot installs, so both are typed by
  javac and neither can be a name that silently matches nothing. Deleted rather than deprecated, because a
  kept method whose only data source has been removed answers a fallback on every call — which is a bot
  that runs on defaults and never says so, and is strictly worse than a compile error naming the line.

- **`ProjectValues` whole**, and `ProjectStore.RESOURCE`, `FILE`, `current()` and `use(…)` with it. They
  were the reader of that file and the one place `ProjectStore` knew a file name.

### Kept

- **`Settings.forPlugin(id)`** — a bot reading a plugin's own stored state, resolved from the id and the
  name off its classpath. Unchanged, and now the whole of what `Settings` is.

- **`PluginData`'s paths and `ProjectStore`'s I/O.** A plugin's own JSON under
  `plugins/<id prefix>/<last segment>/` is untouched by any of this.

No source changes since v0.0.4; re-released for updated upstream pins.

No source changes since v0.0.3; re-released for updated upstream pins.

No source changes since v0.0.2; re-released for updated upstream pins.

### Added

- **`@Managed("id")`**, in the new `com.botmaker.plugin.basics.managed` package, beside `@Param` and for the
  same reason: a bot has no contract jar, so the marker a plugin's values are found by has to live where a
  bot can see it. On a **method** it says the expression that method returns is a value the plugin's own
  window edits — BotMaker rewrites that one expression and nothing else, so the file's comments, helpers and
  formatting survive a save. On a **class** it says the whole class is the plugin's, which is the shape for
  a set the user grows (one constant per captured picture). A body that is not exactly one
  `return <expression>;` is shown read-only with the reason and never rewritten.

  This is where `plugins/<id prefix>/<last segment>/<name>.json` goes. A name renamed in Java is a compile
  error; the same rename against JSON was a silently empty value three screens into a run. `Settings` stays
  for a plugin's flags and its own files.

### Changed

- **`ParameterStore`'s verbs take a `ValueForm`.** `declare`, `retype`, `normalize`, `normalizeOptions` and
  `defaultValue` took a `ValueChoice`, which the contract deleted on 2026-09-20. Two rules read differently
  as a result and both read better: declared options now survive a change of *container* over one leaf type
  rather than a change of shape, which is the same rule said in terms of what the options are values of; and
  whether a set is declared is no longer asked of the type at all — a row with options has them, a row
  without does not, and no type ever knew which. **The file format is unchanged**, including the `shape` and
  `list` fields, which are still written so that a Studio built before this release opens a project saved by
  one built after it.

- **`StoredForms`** — the one place that knows how a type is spelled in a JSON file written before
  `ValueForm`: `{"type":"DURATION","shape":"ANY_OF","list":true}` read back to a form, and written out
  again. Total, with the totality the deleted `ValueShape.fromWire` carried — an id nothing registers is an
  unknown type and a shape a newer writer invented is one free value. It is here rather than in each reader
  because both readers of that spelling are files, this plugin's `parameters.json` and the SDK plugin's
  `activities.json`, and the SDK depends on this module: one decoder, on the side that owns the vocabulary
  the files are written in. Editor-side, and exempted in `BasicsIsBotSafeTest` for the same reason
  `ParameterStore` is. It goes when the files do.

- **`ParameterStore` keeps the stored form beside each row.** A `ParameterRow`'s value is the Java
  initialiser it is written from now, and `parameters.json` still holds the stored items the coercion rules
  — canonicalise, clamp, prune — are written over. The two are joined at this store's boundary and nowhere
  else. The wires are kept on the entry rather than derived back out of the row, because every read decodes
  **every** group's rows to write the siblings back untouched, and a row of a type this plugin's catalog
  cannot read has no initialiser at all: deriving it would empty another window's value the first time this
  one saved. The file format is unchanged.

- **The nine codecs are built with `Codecs.of` and read text through `Source`.** Each answers a *value*
  rather than a stored string, following the contract's `ValueCodec.valueOfLiteral`, which replaces
  `wireOfLiteral`; the string and character inverses are the toolkit's `Source.stringValue`/
  `characterValue` — the same file as the escaping they undo, rather than a second copy of it here. One
  thing changes behaviour: a pasted control character is written as `\u0007` and now reads back, where the
  private reader this replaces refused that escape, so exactly the values nobody can see were the ones
  written and then shown read-only.

### Added

- **`@Param`** (`com.botmaker.plugin.basics.params.Param`) — a user parameter is a field in the bot's own
  Java now, not a row in a JSON file read back by name:

  ```java
  @Param(category = "Limits", min = "1", max = "50")
  public static int maxAttempts = 10;
  ```

  The bot reads `Parameters.maxAttempts`, so a misspelling is a compile error and the type is the type.
  Studio reads the same fields off the syntax tree and draws the Parameters window from them. The members
  are `category` (free text — the six SDK categories were a vocabulary), `description`, `visibility`
  (`Param.EDITOR` or `Param.PUBLIC`, strings because the contract's `Visibility` is off a bot's classpath),
  `min`, `max` and `options`.
- **`PluginStore`** — a plugin's own state as the plugin's own records, one line each way:
  `store.write("capture", targets)` and `store.read("capture", Targets.class)`, over `PluginData`'s file
  tree with Jackson. Reading is total (absent, unparseable, wrongly shaped and `{}` all read as empty);
  writing throws, because a save that silently did not happen is the one failure a user cannot see. A field
  the record no longer declares is ignored, so a plugin can still read what an older version of itself
  wrote.
- **`Settings.forPlugin(id)`** — the same files from inside a running bot, read by one resolved classpath
  path. `read(name, Class)` and `readAll(name, Class)`, same rules.
- **The nine types read their own Java back** (`ValueCodec.wireOfLiteral`, new in the contract). A
  `@Param` field's value *is* its initialiser, so a type that can write `java.time.Duration.ofMillis(3000L)`
  and not read it would be one the editor writes and then refuses to edit. Each inverse is written in the
  same expression as the literal it undoes, and recognises **only** what this plugin emits:
  `Duration.ofSeconds(3)` means the same thing and is declined, because the author wrote that on purpose and
  the window shows it as written rather than rewriting it on open.

### Changed

- **`ParameterStore.declared(ParameterDeclaration)` is gone**, with the contract method it implemented
  (studio-api, 2026-09-17). The nine verbs it reconciled through — `declare`, `remove`, `rename`, `retype`,
  `setOptions`, `setBounds`, `setCategory`, `setVisibility`, `setDescription` — are unchanged and still
  public: a plugin declares its own rows by calling them, which is what they were the implementation of all
  along. What is gone is the wire form for a *host* asking, because a user parameter is a `@Param` field in
  the bot's own Java now and the host edits it there.
- **`Settings.load`/`loadAll`/`declares` are for a *plugin's* rows now** — activity enable flags and
  whatever a plugin declares for itself. They are unchanged and never deleted (a bot compiled against them
  cannot be rewritten); what changed is that a *user* parameter is no longer one of them. The javadoc says
  so at the top of the class.

## [0.0.5] — 2026-09-19

No source changes since v0.0.4; re-released for updated upstream pins.

No source changes since v0.0.3; re-released for updated upstream pins.

No source changes since v0.0.2; re-released for updated upstream pins.

### Added

- **`@Param`** (`com.botmaker.plugin.basics.params.Param`) — a user parameter is a field in the bot's own
  Java now, not a row in a JSON file read back by name:

  ```java
  @Param(category = "Limits", min = "1", max = "50")
  public static int maxAttempts = 10;
  ```

  The bot reads `Parameters.maxAttempts`, so a misspelling is a compile error and the type is the type.
  Studio reads the same fields off the syntax tree and draws the Parameters window from them. The members
  are `category` (free text — the six SDK categories were a vocabulary), `description`, `visibility`
  (`Param.EDITOR` or `Param.PUBLIC`, strings because the contract's `Visibility` is off a bot's classpath),
  `min`, `max` and `options`.
- **`PluginStore`** — a plugin's own state as the plugin's own records, one line each way:
  `store.write("capture", targets)` and `store.read("capture", Targets.class)`, over `PluginData`'s file
  tree with Jackson. Reading is total (absent, unparseable, wrongly shaped and `{}` all read as empty);
  writing throws, because a save that silently did not happen is the one failure a user cannot see. A field
  the record no longer declares is ignored, so a plugin can still read what an older version of itself
  wrote.
- **`Settings.forPlugin(id)`** — the same files from inside a running bot, read by one resolved classpath
  path. `read(name, Class)` and `readAll(name, Class)`, same rules.
- **The nine types read their own Java back** (`ValueCodec.wireOfLiteral`, new in the contract). A
  `@Param` field's value *is* its initialiser, so a type that can write `java.time.Duration.ofMillis(3000L)`
  and not read it would be one the editor writes and then refuses to edit. Each inverse is written in the
  same expression as the literal it undoes, and recognises **only** what this plugin emits:
  `Duration.ofSeconds(3)` means the same thing and is declined, because the author wrote that on purpose and
  the window shows it as written rather than rewriting it on open.

### Changed

- **`ParameterStore.declared(ParameterDeclaration)` is gone**, with the contract method it implemented
  (studio-api, 2026-09-17). The nine verbs it reconciled through — `declare`, `remove`, `rename`, `retype`,
  `setOptions`, `setBounds`, `setCategory`, `setVisibility`, `setDescription` — are unchanged and still
  public: a plugin declares its own rows by calling them, which is what they were the implementation of all
  along. What is gone is the wire form for a *host* asking, because a user parameter is a `@Param` field in
  the bot's own Java now and the host edits it there.
- **`Settings.load`/`loadAll`/`declares` are for a *plugin's* rows now** — activity enable flags and
  whatever a plugin declares for itself. They are unchanged and never deleted (a bot compiled against them
  cannot be rewritten); what changed is that a *user* parameter is no longer one of them. The javadoc says
  so at the top of the class.

## [0.0.4] — 2026-09-19

No source changes since v0.0.3; re-released for updated upstream pins.

No source changes since v0.0.2; re-released for updated upstream pins.

### Added

- **`@Param`** (`com.botmaker.plugin.basics.params.Param`) — a user parameter is a field in the bot's own
  Java now, not a row in a JSON file read back by name:

  ```java
  @Param(category = "Limits", min = "1", max = "50")
  public static int maxAttempts = 10;
  ```

  The bot reads `Parameters.maxAttempts`, so a misspelling is a compile error and the type is the type.
  Studio reads the same fields off the syntax tree and draws the Parameters window from them. The members
  are `category` (free text — the six SDK categories were a vocabulary), `description`, `visibility`
  (`Param.EDITOR` or `Param.PUBLIC`, strings because the contract's `Visibility` is off a bot's classpath),
  `min`, `max` and `options`.
- **`PluginStore`** — a plugin's own state as the plugin's own records, one line each way:
  `store.write("capture", targets)` and `store.read("capture", Targets.class)`, over `PluginData`'s file
  tree with Jackson. Reading is total (absent, unparseable, wrongly shaped and `{}` all read as empty);
  writing throws, because a save that silently did not happen is the one failure a user cannot see. A field
  the record no longer declares is ignored, so a plugin can still read what an older version of itself
  wrote.
- **`Settings.forPlugin(id)`** — the same files from inside a running bot, read by one resolved classpath
  path. `read(name, Class)` and `readAll(name, Class)`, same rules.
- **The nine types read their own Java back** (`ValueCodec.wireOfLiteral`, new in the contract). A
  `@Param` field's value *is* its initialiser, so a type that can write `java.time.Duration.ofMillis(3000L)`
  and not read it would be one the editor writes and then refuses to edit. Each inverse is written in the
  same expression as the literal it undoes, and recognises **only** what this plugin emits:
  `Duration.ofSeconds(3)` means the same thing and is declined, because the author wrote that on purpose and
  the window shows it as written rather than rewriting it on open.

### Changed

- **`ParameterStore.declared(ParameterDeclaration)` is gone**, with the contract method it implemented
  (studio-api, 2026-09-17). The nine verbs it reconciled through — `declare`, `remove`, `rename`, `retype`,
  `setOptions`, `setBounds`, `setCategory`, `setVisibility`, `setDescription` — are unchanged and still
  public: a plugin declares its own rows by calling them, which is what they were the implementation of all
  along. What is gone is the wire form for a *host* asking, because a user parameter is a `@Param` field in
  the bot's own Java now and the host edits it there.
- **`Settings.load`/`loadAll`/`declares` are for a *plugin's* rows now** — activity enable flags and
  whatever a plugin declares for itself. They are unchanged and never deleted (a bot compiled against them
  cannot be rewritten); what changed is that a *user* parameter is no longer one of them. The javadoc says
  so at the top of the class.

## [0.0.3] — 2026-09-18

No source changes since v0.0.2; re-released for updated upstream pins.

### Added

- **`@Param`** (`com.botmaker.plugin.basics.params.Param`) — a user parameter is a field in the bot's own
  Java now, not a row in a JSON file read back by name:

  ```java
  @Param(category = "Limits", min = "1", max = "50")
  public static int maxAttempts = 10;
  ```

  The bot reads `Parameters.maxAttempts`, so a misspelling is a compile error and the type is the type.
  Studio reads the same fields off the syntax tree and draws the Parameters window from them. The members
  are `category` (free text — the six SDK categories were a vocabulary), `description`, `visibility`
  (`Param.EDITOR` or `Param.PUBLIC`, strings because the contract's `Visibility` is off a bot's classpath),
  `min`, `max` and `options`.
- **`PluginStore`** — a plugin's own state as the plugin's own records, one line each way:
  `store.write("capture", targets)` and `store.read("capture", Targets.class)`, over `PluginData`'s file
  tree with Jackson. Reading is total (absent, unparseable, wrongly shaped and `{}` all read as empty);
  writing throws, because a save that silently did not happen is the one failure a user cannot see. A field
  the record no longer declares is ignored, so a plugin can still read what an older version of itself
  wrote.
- **`Settings.forPlugin(id)`** — the same files from inside a running bot, read by one resolved classpath
  path. `read(name, Class)` and `readAll(name, Class)`, same rules.
- **The nine types read their own Java back** (`ValueCodec.wireOfLiteral`, new in the contract). A
  `@Param` field's value *is* its initialiser, so a type that can write `java.time.Duration.ofMillis(3000L)`
  and not read it would be one the editor writes and then refuses to edit. Each inverse is written in the
  same expression as the literal it undoes, and recognises **only** what this plugin emits:
  `Duration.ofSeconds(3)` means the same thing and is declined, because the author wrote that on purpose and
  the window shows it as written rather than rewriting it on open.

### Changed

- **`ParameterStore.declared(ParameterDeclaration)` is gone**, with the contract method it implemented
  (studio-api, 2026-09-17). The nine verbs it reconciled through — `declare`, `remove`, `rename`, `retype`,
  `setOptions`, `setBounds`, `setCategory`, `setVisibility`, `setDescription` — are unchanged and still
  public: a plugin declares its own rows by calling them, which is what they were the implementation of all
  along. What is gone is the wire form for a *host* asking, because a user parameter is a `@Param` field in
  the bot's own Java now and the host edits it there.
- **`Settings.load`/`loadAll`/`declares` are for a *plugin's* rows now** — activity enable flags and
  whatever a plugin declares for itself. They are unchanged and never deleted (a bot compiled against them
  cannot be rewritten); what changed is that a *user* parameter is no longer one of them. The javadoc says
  so at the top of the class.

## [0.0.2] — 2026-09-17

### Added

- **`@Param`** (`com.botmaker.plugin.basics.params.Param`) — a user parameter is a field in the bot's own
  Java now, not a row in a JSON file read back by name:

  ```java
  @Param(category = "Limits", min = "1", max = "50")
  public static int maxAttempts = 10;
  ```

  The bot reads `Parameters.maxAttempts`, so a misspelling is a compile error and the type is the type.
  Studio reads the same fields off the syntax tree and draws the Parameters window from them. The members
  are `category` (free text — the six SDK categories were a vocabulary), `description`, `visibility`
  (`Param.EDITOR` or `Param.PUBLIC`, strings because the contract's `Visibility` is off a bot's classpath),
  `min`, `max` and `options`.
- **`PluginStore`** — a plugin's own state as the plugin's own records, one line each way:
  `store.write("capture", targets)` and `store.read("capture", Targets.class)`, over `PluginData`'s file
  tree with Jackson. Reading is total (absent, unparseable, wrongly shaped and `{}` all read as empty);
  writing throws, because a save that silently did not happen is the one failure a user cannot see. A field
  the record no longer declares is ignored, so a plugin can still read what an older version of itself
  wrote.
- **`Settings.forPlugin(id)`** — the same files from inside a running bot, read by one resolved classpath
  path. `read(name, Class)` and `readAll(name, Class)`, same rules.
- **The nine types read their own Java back** (`ValueCodec.wireOfLiteral`, new in the contract). A
  `@Param` field's value *is* its initialiser, so a type that can write `java.time.Duration.ofMillis(3000L)`
  and not read it would be one the editor writes and then refuses to edit. Each inverse is written in the
  same expression as the literal it undoes, and recognises **only** what this plugin emits:
  `Duration.ofSeconds(3)` means the same thing and is declined, because the author wrote that on purpose and
  the window shows it as written rather than rewriting it on open.

### Changed

- **`ParameterStore.declared(ParameterDeclaration)` is gone**, with the contract method it implemented
  (studio-api, 2026-09-17). The nine verbs it reconciled through — `declare`, `remove`, `rename`, `retype`,
  `setOptions`, `setBounds`, `setCategory`, `setVisibility`, `setDescription` — are unchanged and still
  public: a plugin declares its own rows by calling them, which is what they were the implementation of all
  along. What is gone is the wire form for a *host* asking, because a user parameter is a `@Param` field in
  the bot's own Java now and the host edits it there.
- **`Settings.load`/`loadAll`/`declares` are for a *plugin's* rows now** — activity enable flags and
  whatever a plugin declares for itself. They are unchanged and never deleted (a bot compiled against them
  cannot be rewritten); what changed is that a *user* parameter is no longer one of them. The javadoc says
  so at the top of the class.

## [0.0.1] — 2026-09-16

### Added

- The module. `com.botmaker.basics`, generated from the shape `botmaker-plugin-archetype` produces:
  `BasicsPlugin` extending the toolkit's `AbstractStudioPlugin`, its `META-INF/services` declaration, and a
  test that a host can find it, construct it and get an empty but well-formed answer to each of its four
  questions.
- Its place in the platform: a reactor slot between `botmaker-plugin-toolkit` and `botmaker-sdk`, a
  `.deps.env` pinning the contract and the toolkit, a `jitpack.yml` that refuses to build without both, a
  `ci.yml` that resolves both from source, and a `--plugin-basics` flag in the umbrella's `release.sh` and
  in `com.botmaker.cli.release`.

- **The nine JDK value types**, moved out of `botmaker-sdk` — `TEXT`, `YES_NO`, `WHOLE_NUMBER`,
  `DECIMAL_NUMBER`, `CHARACTER`, `COLOR`, `DATE`, `TIME_OF_DAY`, `DURATION`. `BasicsValueTypes` registers
  them through the same `ValueCatalog.builder()` any plugin uses and `BasicsPlugin.buildValueTypes()`
  contributes them; `JdkText` is the grammar their stored text is read and written in. **The ids are the
  ones the SDK's enum constants had**, so no stored project changes meaning, and `botmaker-sdk`'s `WireText`
  delegates to `JdkText` rather than keeping a second copy of the grammar.

- **`com.botmaker.plugin.basics.store` — the project store, and how a bot reads its own parameters.**

  ```java
  Duration   wait   = Settings.load("wait", Duration.class);
  int        health = Settings.load("minHealth", int.class);
  List<Rect> zones  = Settings.loadAll("zones", Rect.class);
  boolean    on     = Settings.enabled("Mining");
  ```

  `PluginData` is the layout — a plugin's data is a folder of its own files,
  `plugins/<id prefix>/<last segment>/<name>.json` inside the project's resources, created on demand, with
  the name normalised so one file cannot become two under two spellings. `ProjectStore` is one of those
  files, read totally and written whole. `ProjectValues` reads one as untyped text, and
  `ProjectValues.forPlugin(id)` is how a bot reaches another plugin's — **resolving one classpath path and
  enumerating nothing**, which is what makes a folder tree readable from inside a jar. `ValueGrammar` is
  `Class<T> → parse/store/fallback`, found by `ServiceLoader`; `Settings` resolves one against the other.
  **Ship a `ValueGrammar` beside any value type you register**, and a bot reads your type by name exactly as
  it reads a `Duration`.

  Every read is total: an undeclared name, text that will not parse, a name declared as another type and a
  missing file all answer the type's own fallback. **One thing throws** — a type no grammar on the classpath
  claims, which is a packaging mistake rather than a bad file and has no value to fall back to. Two grammars
  claiming one type is refused by name rather than resolved by jar order. Writing throws too: a save that
  silently did not happen is the one failure a user cannot see.

  These arrived from `com.botmaker.plugin.toolkit.config`, where they had spent one day and never shipped
  (and from `botmaker-shared` the two days before that). A widget kit owns no value types, so it could hold
  the mechanism only by promising never to use it, and a plugin wanting to read one parameter had to resolve
  a widget kit and a JSON parser to do it. This module owns nine value types and ships `BasicsGrammar` for
  them, which is the arrangement every other plugin is offered.

- **`ParameterStore` — how any plugin declares parameters**, generalised out of `botmaker-sdk`, where it was
  `SdkParameters` and was plugin #1's last storage privilege. A plugin declares a `ParameterGroup`, holds a
  store over its own `PluginData`, and hands the host back what `rows(groupId)` answers; `apply(edit)` takes
  a changed value and answers the row **as stored**. Beside those two are the declaration verbs a parameters
  window performs — `declare`, `remove`, `rename`, `retype`, `setOptions`, `setBounds`, `setCategory`,
  `setVisibility`, `setDescription`, reachable individually and, as `declared(ParameterDeclaration)`, as the
  one call the contract makes: the host states the row it wants and this reconciles it, which is where those
  nine live as an implementation rather than as a vocabulary — and the coercion that comes with being the
  editor: canonicalise
  through the owning type's codec, clamp to a declared `Range`, prune a value to the options still on offer,
  seed a fresh one with the type's default. A name is unique within a group and only there, so two plugins —
  and two groups of one plugin — may both offer a `timeout`, and a group only ever touches its own rows.

`JdkText`, `BasicsGrammar` and the rest of `store` name nothing but the JDK and Jackson, because they run in
a bot: this module reaches a bot's classpath through the SDK's `compile`-scope dependency on it, where the
contract and JavaFX — both `provided` — are absent. `BasicsIsBotSafeTest` scans the source and exempts only
`BasicsPlugin`, `BasicsValueTypes` and `ParameterStore`, so a new class is checked by default.

What is left for a later phase is giving the SDK plugin's activities and flow files of their own in the tree
rather than the top level of `activities.json` they still live at.
