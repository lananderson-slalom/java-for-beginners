| Implementation | Example | Expected behavior | Underlying representation | Order | `get`/`put` | Nulls | Notes |
|---|---|---|---|---|---|---|---|
| `HashMap` | `Map<String,Integer> m = new HashMap<>();` | Key→value, unique keys, last `put` wins | Array of buckets; linked list → red-black tree after 8 collisions | Unspecified | O(1) average, O(log n) worst | One null key, null values | Default choice; not thread-safe |
| `LinkedHashMap` | `Map<String,Integer> m = new LinkedHashMap<>();` | Same as `HashMap`, iteration in insertion order | `HashMap` + doubly linked list through entries | Insertion order (or access order if constructed with `true`) | O(1) average | One null key, null values | Access-order mode makes an easy LRU cache via `removeEldestEntry` |
| `TreeMap` | `Map<String,Integer> m = new TreeMap<>();` | Sorted by key; supports `firstKey()`, `headMap()`, `subMap()` | Red-black tree | Natural order or `Comparator` | O(log n) | No null keys; null values allowed | Keys must be `Comparable` or a `Comparator` supplied |
| `EnumMap` | `Map<Day,Integer> m = new EnumMap<>(Day.class);` | Map keyed by enum constants | Array indexed by `ordinal()` | Enum declaration order | O(1) | No null keys; null values allowed | Very fast and compact; requires the enum class in the constructor |
| `Hashtable` | `Map<String,Integer> m = new Hashtable<>();` | Like `HashMap` but synchronized | Hash table with buckets | Unspecified | O(1) average, plus lock overhead | No nulls at all | Legacy; use `ConcurrentHashMap` |
| `ConcurrentHashMap` | `Map<String,Integer> m = new ConcurrentHashMap<>();` | Thread-safe, lock-striped, no locking for reads | Array of buckets with CAS + per-bin locks | Unspecified | O(1) average | No null keys or values | Standard choice for shared maps; `computeIfAbsent` is atomic |
| `Map.of(...)` | `Map<String,Integer> m = Map.of("a",1,"b",2);` | Immutable, up to 10 pairs | Compact internal structure | Unspecified | O(1) | No nulls | Java 9+; `Map.ofEntries(...)` for more pairs |


| Scenario | `HashMap` | `LinkedHashMap` | `TreeMap` | `Hashtable` | `ConcurrentHashMap` | `Collections.synchronizedMap` |
|---|---|---|---|---|---|---|
| **Two threads write the same bucket** | One entry silently lost or chain corrupted | Same as `HashMap` — no locking | Same as `HashMap` — no locking | Safe but serialized: second thread blocks on the whole table | Second thread waits on that bin only; both entries kept | Second thread blocks on the single map-wide mutex |
| **Resize while another thread writes** | Stale write lands in the orphaned array; possible cyclic chain and infinite loop | Same as `HashMap` | Same as `HashMap` | No corruption — resize holds the table lock | Volatile table reference plus per-bin ownership; consistent result | No corruption — resize holds the mutex |
| **Two threads insert into an empty bucket** | Both park, one overwritten, `size` wrong | Same as `HashMap` | Same as `HashMap` | One waits; `size` correct | CAS decides a winner; loser retries instantly, no blocking | One waits; `size` correct |
| **Concurrent read during a write** | Can observe torn state or hang | Same as `HashMap` | Same as `HashMap` | Reader blocks until the writer releases | Lock-free; never sees a broken structure | Reader blocks until the writer releases |
| **Iteration during modification** | `ConcurrentModificationException` | `ConcurrentModificationException` | `ConcurrentModificationException` | `ConcurrentModificationException` | Weakly consistent — no exception | `ConcurrentModificationException` unless you manually `synchronized` the whole loop |
| **Null keys / values** | One null key, null values allowed | One null key, null values allowed | No null keys; null values allowed | Neither allowed | Neither allowed | Depends on the wrapped map |
| **Iteration order** | Unspecified | Insertion order (or access order with `true`) | Sorted by key, or by `Comparator` | Unspecified | Unspecified | Depends on the wrapped map |
| **`get` / `put` cost** | O(1) average | O(1) average | O(log n) | O(1) average plus lock overhead | O(1) average, no lock on read | O(1) average plus mutex overhead |
| **Concurrency approach** | None | None | None | One lock over the entire table | CAS on empty bins, lock per occupied bin, volatile table | One lock over the entire table |
| **When to reach for it** | Single-threaded default | You need insertion or LRU order | You need sorted keys or range queries | Almost never — legacy | Shared map across threads | Legacy code, or a map you can't change the type of |


### Unsynchronized maps

| Scenario | `HashMap` | `LinkedHashMap` | `TreeMap` |
|---|---|---|---|
| **Two threads write the same bucket** | One entry silently lost or chain corrupted | Same as `HashMap` — no locking | Same as `HashMap` — no locking |
| **Resize while another thread writes** | Stale write lands in the orphaned array; possible cyclic chain and infinite loop | Same as `HashMap` | Same as `HashMap` |
| **Two threads insert into an empty bucket** | Both park, one overwritten, `size` wrong | Same as `HashMap` | Same as `HashMap` |
| **Concurrent read during a write** | Can observe torn state or hang | Same as `HashMap` | Same as `HashMap` |
| **Iteration during modification** | `ConcurrentModificationException` | `ConcurrentModificationException` | `ConcurrentModificationException` |
| **Null keys / values** | One null key, null values allowed | One null key, null values allowed | No null keys; null values allowed |
| **Iteration order** | Unspecified | Insertion order (or access order with `true`) | Sorted by key, or by `Comparator` |
| **`get` / `put` cost** | O(1) average | O(1) average | O(log n) |
| **Concurrency approach** | None | None | None |
| **When to reach for it** | Single-threaded default | You need insertion or LRU order | You need sorted keys or range queries |


### Thread-safe maps

| Scenario | `Hashtable` | `ConcurrentHashMap` | `Collections.synchronizedMap` |
|---|---|---|---|
| **Two threads write the same bucket** | Safe but serialized: second thread blocks on the whole table | Second thread waits on that bin only; both entries kept | Second thread blocks on the single map-wide mutex |
| **Resize while another thread writes** | No corruption — resize holds the table lock | Volatile table reference plus per-bin ownership; consistent result | No corruption — resize holds the mutex |
| **Two threads insert into an empty bucket** | One waits; `size` correct | CAS decides a winner; loser retries instantly, no blocking | One waits; `size` correct |
| **Concurrent read during a write** | Reader blocks until the writer releases | Lock-free; never sees a broken structure | Reader blocks until the writer releases |
| **Iteration during modification** | `ConcurrentModificationException` | Weakly consistent — no exception | `ConcurrentModificationException` unless you manually `synchronized` the whole loop |
| **Null keys / values** | Neither allowed | Neither allowed | Depends on the wrapped map |
| **Iteration order** | Unspecified | Unspecified | Depends on the wrapped map |
| **`get` / `put` cost** | O(1) average plus lock overhead | O(1) average, no lock on read | O(1) average plus mutex overhead |
| **Concurrency approach** | One lock over the entire table | CAS on empty bins, lock per occupied bin, volatile table | One lock over the entire table |
| **When to reach for it** | Almost never — legacy | Shared map across threads | Legacy code, or a map you can't change the type of |
