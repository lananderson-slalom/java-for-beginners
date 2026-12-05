# NYC Ecology Field-Survey Log

A command-line tool that reads a CSV of species sightings, cleans and validates it, and prints a summary. It exercises every Java topic covered this week: strings, formatting, numeric precision, collections, maps, records, streams, and thread safety.

## Why this project

It forces you to write `equals`/`hashCode` on a real class (sightings get deduplicated in a `Set`), use `BigDecimal` for coordinates and area (float would drift), build output with `StringJoiner` and `Collectors.joining`, parse messy CSV with `Pattern` and `StringTokenizer`, and — the finale — show that a plain `HashMap` breaks under concurrent writes while `ConcurrentHashMap` doesn't.

## Steps

### 1. Set up the project

Create the Maven project with groupId `nyc.survey`, artifactId `field-survey-log`, version `1.0-SNAPSHOT`, and Java 21. You should end up with this layout:

    src/main/java/nyc/survey/
    src/main/resources/
    src/test/java/nyc/survey/

Add a `Main` class with a `public static void main(String[] args)` that prints nothing and does nothing yet. Run `mvn test` once to confirm the build works — it will report no tests to run, which is the correct result at this stage.

### 2. Model a single sighting

Create `nyc.survey.model.Sighting` as a record with five components:

    public record Sighting(
        String species,
        String borough,
        BigDecimal latitude,
        BigDecimal longitude,
        int count
    ) {}

Before you rely on the record, write a throwaway class `SightingManual` that holds the same five fields with a constructor, `equals`, `hashCode` and `toString` written by hand. Then delete it. The point is to feel what the record is generating for you — in particular that `equals` compares every component and `hashCode` is consistent with it.

**Check:** two `Sighting` objects built from identical values are `equals`, and have the same `hashCode`.

### 3. Parse the CSV

Create `nyc.survey.parse.CsvParser` with a method `List<Sighting> parse(List<String> lines)`.

Read the file with `Files.readAllLines(Path.of(...))` and pass the lines in — keeping file I/O out of the parser makes it testable without touching disk.

For each line:

- Skip it if `line.isBlank()`.
- Skip the header row (the first non-blank line).
- Split with `Pattern.compile(",\\s*").split(line)` as the primary path.
- For lines where that produces fewer fields than expected, fall back to `StringTokenizer` with `,` as the delimiter and strip each token.

**Check:** your sample file with the padded row parses to the same values as the clean row.

### 4. Clean and validate

Still inside the parser, or in a small `SightingValidator` if it gets long:

- `strip()` every string field.
- Reject any row whose species is blank after stripping.
- Reject any row whose latitude or longitude won't parse as `BigDecimal` — catch `NumberFormatException` and record the row rather than letting it propagate.
- Collect every rejected row into a `List<String>` and return it alongside the good sightings. A small `ParseResult` record holding both lists is the clean way to do this.

**Check:** a file with one blank-species row and one bad-coordinate row produces two rejections and still returns the valid sightings.

### 5. Aggregate

Create `nyc.survey.report.SurveyAggregator` with two methods:

- `Map<String, Integer> countBySpecies(List<Sighting> sightings)` — use `map.merge(species, count, Integer::sum)`.
- `Map<String, Integer> countByBorough(List<Sighting> sightings)` — same idea, but into a `TreeMap` so the output is sorted by borough name.

Deduplicate first by putting the sightings into a `LinkedHashSet` if you want stable ordering, or a plain `HashSet` if you don't care.

**Check:** the duplicate rows in the sample file don't inflate either count.

### 6. Build the report

Create `nyc.survey.report.SummaryReport` with a method `String render(...)` that returns the whole summary as one string.

- Use a `StringBuilder` for the header block: total sightings, distinct species, rejected row count.
- Use a `StringJoiner` with `" | "` as the delimiter for each per-borough line.
- Use `Collectors.joining(", ")` for the species list on each line.
- Format coordinates with `setScale(4, RoundingMode.HALF_UP)` before printing them.

**Check:** running the report twice on the same input gives byte-identical output.

### 7. Demonstrate the concurrency problem

Create `nyc.survey.concurrent.ConcurrentCounter` with two methods that both do the same job — count 80,000 increments keyed by species — one using `HashMap` and one using `ConcurrentHashMap`.

In a test, run each across 8 threads with 10,000 increments per thread. Assert that the `HashMap` version comes up short (or throws), and that the `ConcurrentHashMap` version totals exactly 80,000.

If the `HashMap` run happens to pass, raise the thread count or the iteration count until it fails reliably — the failure is the lesson, and it's timing-dependent.

### 8. Write the tests

Under `src/test/java/nyc/survey/`, mirroring the main packages:

- `SightingTest` — the `equals`/`hashCode` contract.
- `CsvParserTest` — clean rows, padded rows, blank lines, blank species, bad coordinates, quoted fields containing commas.
- `SurveyAggregatorTest` — dedup, per-species counts, borough sort order.
- `SummaryReportTest` — exact expected output string, and determinism across two runs.
- `ConcurrentCounterTest` — the step 7 demonstration.

Aim for at least ten test methods total. None of them should call `main`.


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