Here's a set of 20 small stream exercises, graded from warm-up to tricky — all on one shared dataset so you can chain them.

The dataset
record Sighting(String species, String borough, int count, double lat, double lon) {}

List<Sighting> sightings = List.of(
    new Sighting("Red-tailed Hawk", "Queens",       2, 40.7282, -73.7949),
    new Sighting("Pigeon",          "Manhattan",   47, 40.7831, -73.9712),
    new Sighting("Pigeon",          "Brooklyn",    31, 40.6782, -73.9442),
    new Sighting("Northern Cardinal","Bronx",       3, 40.8448, -73.8648),
    new Sighting("Pigeon",          "Queens",      22, 40.7282, -73.7949),
    new Sighting("Red-tailed Hawk", "Staten Island",1, 40.5795, -74.1502),
    new Sighting("American Robin",  "Manhattan",    6, 40.7831, -73.9712),
    new Sighting("House Sparrow",   "Brooklyn",    14, 40.6782, -73.9442),
    new Sighting("Northern Cardinal","Manhattan",   2, 40.7831, -73.9712),
    new Sighting("Pigeon",          "Bronx",       18, 40.8448, -73.8648)
);
Copy
Warm-up (filter, map, count)
Get a List<String> of every species name, in original order.
Get the distinct species names, sorted alphabetically.
Count the sightings in Brooklyn.
Get the sightings with count > 10.
Get the species of sightings with count > 10.
Collecting
Build a List<Sighting> of Manhattan sightings.
Build a Set<String> of all boroughs.
Build a Map<String, Integer> from borough to total birds seen there.
Build a Map<String, List<Sighting>> grouping sightings by species.
Build a Map<Boolean, List<Sighting>> partitioning sightings into "more than 10 birds" and "10 or fewer".
Numbers
Sum the total bird count across all sightings.
Find the sighting with the largest count.
Find the average count per sighting.
Get the three largest counts, descending.
Count how many distinct species appear.
Strings and formatting
Build one comma-separated string of distinct species, sorted.
Build a List<String> like "Pigeon: 47" for each sighting.
Find the longest species name.
Build a Map<String, String> from borough to a " | "-joined list of its species.
Format every latitude to 4 decimal places with BigDecimal, into a List<String>.
How to practice
Do them in order and don't peek at the next one until the current one compiles and prints what you expect. Use forEach(System.out::println) or collect(Collectors.toList()) and print the result — the point is reps, not elegance.

Two habits worth building from the start:

Prefer Collectors.toList() over collect(toList()) with raw List — and note that toList() (no collector) returns an unmodifiable list, which surprises people.
When a stream gets long, name the intermediate steps. var big = sightings.stream().filter(...); then var names = big.map(...) — it's easier to debug than one giant chain.
Want me to write the answers for a few of these so you can check your work, or add a second round on flatMap, reduce, and IntStream ranges?