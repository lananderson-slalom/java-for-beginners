# NYC Ecology Field-Survey Log

A command-line tool that reads a CSV of species sightings, cleans and validates it, and prints a summary. It exercises every Java topic covered this week: strings, formatting, numeric precision, collections, maps, records, streams, and thread safety.

## Why this project

It forces you to write `equals`/`hashCode` on a real class (sightings get deduplicated in a `Set`), use `BigDecimal` for coordinates and area (float would drift), build output with `StringJoiner` and `Collectors.joining`, parse messy CSV with `Pattern` and `StringTokenizer`, and — the finale — show that a plain `HashMap` breaks under concurrent writes while `ConcurrentHashMap` doesn't.

## Steps

1. **Set up.** Maven project, Java 21, `src/main/java/nyc/survey/`. Add a `main` method that does nothing yet — you'll skip it later for tests.
2. **Model.** `record Sighting(String species, String borough, BigDecimal latitude, BigDecimal longitude, int count)` — records give you `equals`/`hashCode`/`toString` free, but write them by hand once in a scratch class first so you feel what the record is saving you.
3. **Parse.** Read the CSV with `Files.readAllLines`, split each line with `Pattern.compile(",\\s*")`, and fall back to `StringTokenizer` for the lines with ragged spacing. Skip blank lines using `isBlank`.
4. **Clean.** `strip` every field, reject rows with a blank species, and collect rejected rows into a `List<String>` instead of throwing.
5. **Aggregate.** Count sightings per species into a `Map<String, Integer>` using `merge`. Count per borough into a `TreeMap` so output is sorted.
6. **Report.** Build the summary with `StringBuilder` for the header, `StringJoiner` for the per-borough lines with a `" | "` delimiter, and `Collectors.joining` for the species list. Format coordinates with `BigDecimal.setScale(4, RoundingMode.HALF_UP)`.
7. **Concurrency finale.** Write a test that hits a plain `HashMap` with 8 threads doing 10,000 `put`s and shows it losing entries or throwing; repeat with `ConcurrentHashMap` and show it's correct.
8. **Tests.** JUnit 5: one test per step, plus the `equals`/`hashCode` contract test (two identical sightings are equal, same hash).

## Acceptance criteria

- [ ] Parsing handles quoted fields, double-space delimiters, and trailing whitespace
- [ ] Malformed rows are reported, not thrown — the run still completes
- [ ] Duplicate sightings (same species, borough, coords) collapse in a `Set`
- [ ] Coordinates never use `float` or `double` anywhere in the model
- [ ] Report output is deterministic — same input, byte-identical output
- [ ] `HashMap` concurrency test demonstrably fails; `ConcurrentHashMap` version passes
- [ ] `mvn test` green, at least 10 tests, no `public static void main` required for any test
- [ ] README explains each design choice in one sentence

## README outline

1. What it does, with a sample input and sample output
2. How to run: `mvn compile exec:java`, `mvn test`
3. Project layout, one line per package
4. **Design notes** — why a record, why `BigDecimal`, why `Set` for dedup, why `TreeMap` for boroughs
5. **The concurrency demo** — what breaks and why, with the actual exception you saw
6. **Cheat sheet** — the tables you asked for earlier (Map/List/Set/Queue, numeric types, `StringBuilder` vs `StringJoiner`), plus the 14-video index above
7. Known limitations and what you'd add next