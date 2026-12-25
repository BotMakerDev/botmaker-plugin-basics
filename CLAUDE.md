# CLAUDE.md — botmaker-plugin-basics

Guidance for Claude Code working in this module. The umbrella's `CLAUDE.md` is the map of how the
repositories fit together; this file is what is true *here*. How the module got here — `Settings.forPlugin`,
the `PluginData` store, `ParameterStore`, `JdkText`, the grammars, `@Managed` and `@Param` before they moved to
the contract, the bot-safe rule — is in `../docs/refactor/31-umbrella-history.md` (*basics*), and the text this
file carried until 2026-09-28 is `git show ee3690b:CLAUDE.md` in this repository.

## What this module is

**Plugin #2**, `com.github.BotMakerDev.botmaker-plugin-basics:basics-plugin` (the module pom's `botmaker.plugin`
names the class, 2026-10-27; formerly `com.github.BotMakerDev:botmaker-plugin-basics`, named by its
`botmaker.plugin.formerly`, so Studio's upgrade moves a bot naming it): **the JDK value types and their editors, and
nothing else.** It is the module `basics-plugin` of the repository's aggregator `pom.xml` (2026-12-19, the naming
standard of plan `../docs/superpowers/plans/2026-12-19-sdk-split.md`); the aggregator keeps the version, the old
coordinate and the pins, the one pom sluice reads. Nothing
here runs in a bot. The SDK depends on it so a project can edit JDK values. Studio creates a project naming no
plugin, so one that uses no plugin bringing basics adds it itself; never beside a plugin that brings it.

Fourteen types, in `com.botmaker.plugin.basics.values`: `String`, `boolean`, `int`, `long`, `double`, `char`,
`java.awt.Color`, `LocalDate`, `LocalTime`, `Duration`, the enums `DayOfWeek` and `Month`, `OffsetTime` and
its `ZoneOffset` (UTC written as `ZoneOffset.UTC` through `ComponentType.constants()`, other offsets as
`ZoneOffset.ofHoursMinutes`). They are nobody's vocabulary in particular; the SDK keeps the types that are
its own.

- **`BasicsPlugin`** is one contract declaration: `StudioPlugin.declare().types(BasicsTypes.class)`
  on `DeclaredPlugin`. It names no toolkit class.
- **`BasicsTypes`** holds the declarations, a `TypeHolder` whose `types()` lists them in the picker's order
  (`PluginTests.assertListsEveryField` fails a field left out): each
  type a `PluginType.value(…)` whose factory is a method
  reference (`LocalDate::of`, `Color::new`) with its parts' accessors, the build derived by invoking it — a
  value out of range builds nothing and is shown as written.
- **`BasicsEditors`** draws them out of the toolkit's shapes (`Fields.writing`, `Fields.stepped`,
  `Modals.form`, `Pills`, `Slots.sourceOr`). `DurationPicker` (presets, spinners that carry, the length in
  words) draws `Duration`, and `TimeDial` (a 24h two-ring clock) draws `LocalTime` and `OffsetTime`.
- **The pickers' rules are pure and tested without a screen**: `PickRules`, `DurationParts`/`DurationText`,
  `ClockDial`/`TimeText`. Both views write only through `BasicsEditors.commit` — what was picked, and only
  when it differs from what was read — so opening a picker and pressing OK leaves the file byte-identical. The text
  and number fields keep the same rule through `Fields.writing`, and show what they wrote another way (a step, ⤢'s
  OK) with `Fields.show`. A whole number is a `long` from the field to the host, never a `double`, and one its type
  cannot hold stays as typed, marked wrong. `BasicsEditorsTest` visits them on the toolkit's `TestScreen`.

## The two rules that decide everything here

**A plugin, not a platform module.** Studio does not ship, resolve or depend on this artifact. That is why
the contract and JavaFX are `provided` (the host has one copy of each and `PluginLoader` is parent-first for
both) and the toolkit is `compile` (it travels onto the project's own classloader). Nothing is
`optional` — `optional` means *not transitive*, which is invisible in the module that has the bug and which
this project has shipped three times.

**Other plugins compile against this one.** The SDK declares it at `compile` scope. While the platform is in
active development its public members may break like the SDK's `api.*` (the maintainer's call, 2026-10-09):
delete the old form once nothing uses it, and release the SDK with it. The trap that stays is Maven's
**nearest-wins** mediation: nothing may declare this module directly beside a plugin that already brings it,
or a bot resolves a version its plugin was never built against and fails with `NoSuchMethodError` at
whichever method moved.

## The types, and the two laws they keep

**The identity is the Java class, not an id.** A project's file says `java.time.Duration` because that is
what the field is declared as.

**A primitive is what is declared**, not its box: `int.class`, not `Integer.class`, because `int` is what a
bot's field is overwhelmingly declared as and a picker offering both would offer one type twice. A field
declared `Integer` resolves to the same declaration.

Two laws, both checked by `BasicsPluginTest` here and by `botmaker plugin validate` over any plugin:

- **`build(components(v))` equals `v`**, and the number of components matches the declared parts. A type
  whose build does not invert its components writes a user's file and reads it back as something else.
- **`fresh()` answers a real value of the declared type, without throwing.** A type that cannot say what a
  fresh one is cannot be offered in a picker.

**Two plugins may not *own* one type** — the host refuses it, because a project that opens differently
depending on which plugin loaded first is not a project. Offering an *editor* for somebody else's type is
not owning it, and the host asks the user which to use. **A type no loaded plugin declares is not an error
either**: the value keeps the expression its author wrote, renders read-only and is never rewritten.

## The SDK overrides one of these

The rule (the maintainer's, 2026-09-27): **basics draws the JDK types, the SDK only its own.** `Color` is the
one exception: it is declared here and drawn plainly here, and the SDK offers an eyedropper that samples a
frozen frame of the capture target — screen capture this plugin does not have. The host asks the user which
editor to use.

## Building and releasing

```bash
mvn verify                                        # here
mvn -pl botmaker-plugin-basics/basics-plugin -am install   # from the umbrella root, with its upstreams
```

The pom names `botmaker-plugin-parent` as its `<parent>` (2026-10-28), like every plugin: on `main` it is the
parent's `main` `-SNAPSHOT`, which pins the contract and the toolkit at theirs; a tag's pom names the released
parent (the release commit writes it, umbrella doc 43), and the parent's `flatten-maven-plugin` 1.4.1 bakes its
pins into the *published* pom, without the parent. Its build pins (`flatten` 1.4.1, `maven-compiler-plugin`
3.11.0) date from when **JitPack ran Maven 3.6.1**, which refuses
to execute a plugin whose own prerequisite exceeds it — the tag is then pushed, permanent, and resolves to
nothing. Three release chains died that way. Since 2026-10-12 the build is `.jitpack/build.sh` (umbrella doc
43 §6), Maven 3.9.9, and that is the ceiling sluice's `MavenPrerequisite` holds.

Releases are cut from the umbrella only: `sluice --plugin-basics <version>`. A `--studio-api`, a
`--plugin-toolkit` or a `--plugin-parent` owes one here, and a release here owes `--sdk`: sluice's owed gate
refuses a run that does not request them, unless `--with-dependents` adds them.
