## Collection hierarchy

```text
Iterable
└── Collection
    ├── List      → ArrayList, LinkedList, Vector, CopyOnWriteArrayList
    ├── Set       → HashSet, LinkedHashSet, TreeSet, EnumSet
    ├── Queue     → PriorityQueue, ArrayDeque, LinkedList
    │   └── Deque → ArrayDeque, LinkedList
    └── (SortedSet → NavigableSet → TreeSet)

Map (separate branch, NOT a Collection)
├── HashMap, LinkedHashMap, TreeMap, EnumMap, ConcurrentHashMap
└── SortedMap → NavigableMap → TreeMap
```

|| **Collection** | **List** | **Set** | **Queue / Deque** | **Map** |
|---|---|---|---|---|---|
| **What it holds** | Anything iterable | Ordered sequence | Unique elements | Elements in processing order | Key → value pairs |
| **Duplicates** | Allowed | Allowed | Rejected | Allowed | Keys unique; values can repeat |
| **Order** | Not guaranteed | Insertion order, index-based | `HashSet` no order; `LinkedHashSet` insertion; `TreeSet` sorted | FIFO (`Queue`) or both ends (`Deque`) | `HashMap` no order; `LinkedHashMap` insertion; `TreeMap` sorted |
| **Index access** | No | Yes — `get(i)`, `set(i, v)` | No | No (`Deque` has `getFirst`/`getLast`) | No — access by key only |
| **Nulls** | Depends | Yes | `HashSet` one null; `TreeSet` no | `ArrayDeque` no nulls | `HashMap` one null key; `TreeMap` no |
| **Key methods** | `add`, `remove`, `contains`, `size`, `iterator` | `get`, `set`, `add(i, e)`, `indexOf`, `subList` | `add`, `contains`, `addAll` (union), `retainAll` (intersect) | `offer`/`poll`/`peek`, `push`/`pop`, `addFirst`/`addLast` | `put`, `get`, `getOrDefault`, `computeIfAbsent`, `keySet`, `entrySet` |
| **Is a Collection?** | — | Yes | Yes | Yes | **No** — separate hierarchy |
| **Typical use** | Generic "just iterate it" params | Ordered data, positional access | Dedup, membership checks | Work queues, BFS, undo stacks | Lookups by key |
| **Thread-safe option** | — | `CopyOnWriteArrayList` | `CopyOnWriteArraySet` | `ConcurrentLinkedQueue` | `ConcurrentHashMap` |
| **Declare as** | `Collection<T>` | `List<T>` | `Set<T>` | `Deque<T>` / `Queue<T>` | `Map<K,V>` |


| Implementation | Example | Expected behavior | Underlying representation | Access | Add/remove cost | Thread-safe | Notes |
|---|---|---|---|---|---|---|---|
| `ArrayList` | `List<String> l = new ArrayList<>();` | Ordered, index-based, duplicates allowed, resizes automatically | Resizable array (`Object[]`) | `get(i)` is O(1) | Append O(1) amortized; insert/remove middle O(n) | No | Default choice for most lists; wastes ~capacity slack |
| `LinkedList` | `List<String> l = new LinkedList<>();` | Ordered, duplicates allowed, also implements `Deque` | Doubly linked nodes | `get(i)` is O(n) | Insert/remove at known node O(1); otherwise O(n) to walk | No | Rarely faster than `ArrayList` in practice; good as a queue/deque |
| `Vector` | `List<String> l = new Vector<>();` | Same as `ArrayList`, but synchronized | Resizable array | `get(i)` is O(1) | Same as `ArrayList`, plus lock overhead | Yes (per-method) | Legacy; prefer `CopyOnWriteArrayList` or external sync |
| `CopyOnWriteArrayList` | `List<String> l = new CopyOnWriteArrayList<>();` | Reads see a stable snapshot; writes copy the whole array | Immutable array swapped on write | `get(i)` is O(1) | Every write O(n) — copies entire array | Yes | Great for read-mostly listener lists; terrible for frequent writes |
| `Stack` | `Stack<String> s = new Stack<>();` | LIFO; `push`/`pop`/`peek` | Extends `Vector` (array) | Top is O(1) | O(1) amortized | Yes (inherited) | Legacy — use `ArrayDeque` instead |
| `Arrays.asList(...)` | `List<String> l = Arrays.asList("a","b");` | Fixed-size view over an array | Wraps the original array | O(1) | `set` allowed; `add`/`remove` throw `UnsupportedOperationException` | No | Backed by the array — changes write through to it |
| `List.of(...)` | `List<String> l = List.of("a","b");` | Immutable, rejects nulls | Compact internal array | O(1) | All mutation throws `UnsupportedOperationException` | Yes (immutable) | Java 9+; best for constants and return values |


| Implementation | Example | Expected behavior | Underlying representation | Order | `contains` | Nulls | Notes |
|---|---|---|---|---|---|---|---|
| `HashSet` | `Set<String> s = new HashSet<>();` | Unique elements, no duplicates, no guaranteed order | `HashMap` with dummy values | Unspecified (hash-based) | O(1) average, O(n) worst | One null allowed | Default choice; iteration order can change as it grows |
| `LinkedHashSet` | `Set<String> s = new LinkedHashSet<>();` | Unique elements, iteration in insertion order | `LinkedHashMap` (hash table + doubly linked list) | Insertion order | O(1) average | One null allowed | Slightly more memory than `HashSet`; predictable iteration |
| `TreeSet` | `Set<String> s = new TreeSet<>();` | Unique, sorted, supports `first()`, `last()`, `headSet()`, `tailSet()` | Red-black tree (`TreeMap`) | Natural order or `Comparator` | O(log n) | No nulls | Elements must be `Comparable` or a `Comparator` supplied |
| `EnumSet` | `Set<Day> s = EnumSet.of(MON, TUE);` | Set of enum constants, very fast and compact | Bit vector (a `long` for ≤64 constants) | Enum declaration order | O(1) | No nulls | Fastest set in Java; use `EnumSet.noneOf(Day.class)` to start empty |
| `CopyOnWriteArraySet` | `Set<String> s = new CopyOnWriteArraySet<>();` | Unique elements, snapshot iteration, safe concurrent reads | `CopyOnWriteArrayList` with `contains` checks | Insertion order | O(n) linear scan | One null allowed | Only for small, read-mostly sets |
| `Set.of(...)` | `Set<String> s = Set.of("a","b");` | Immutable, rejects nulls and duplicates | Compact internal structure | Unspecified | O(1) | No nulls | Java 9+; throws on duplicate arguments |


| Implementation | Example | Expected behavior | Underlying representation | Order | `offer`/`poll`/`peek` | Nulls | Notes |
|---|---|---|---|---|---|---|---|
| `ArrayDeque` | `Deque<String> q = new ArrayDeque<>();` | Resizable double-ended queue; works as FIFO queue or LIFO stack | Circular array | FIFO by default; `addFirst`/`addLast` for either end | O(1) amortized | No nulls | Best general-purpose queue and stack; faster than `LinkedList` and `Stack` |
| `LinkedList` | `Queue<String> q = new LinkedList<>();` | FIFO queue; also a `List` and `Deque` | Doubly linked nodes | Insertion order | O(1) at both ends | Nulls allowed | Use only when you need both list and queue behavior |
| `PriorityQueue` | `Queue<Task> q = new PriorityQueue<>(Comparator.comparing(Task::priority));` | `poll` always returns the smallest element per ordering | Binary heap over an array | Heap order — not sorted iteration | `offer`/`poll` O(log n); `peek` O(1) | No nulls | Iteration is unordered; not stable for equal priorities |
| `ArrayBlockingQueue` | `BlockingQueue<String> q = new ArrayBlockingQueue<>(100);` | Bounded; `put`/`take` block when full/empty | Circular array + locks | FIFO | O(1), may block | No nulls | Classic producer/consumer queue; fixed capacity in constructor |
| `LinkedBlockingQueue` | `BlockingQueue<String> q = new LinkedBlockingQueue<>();` | Optionally bounded; blocking `put`/`take` | Linked nodes + two locks (put/take) | FIFO | O(1), may block | No nulls | Higher throughput than `ArrayBlockingQueue`; unbounded by default |
| `ConcurrentLinkedQueue` | `Queue<String> q = new ConcurrentLinkedQueue<>();` | Non-blocking, lock-free, thread-safe | Linked nodes with CAS | FIFO | O(1) | No nulls | Never blocks; `poll` returns null when empty — check it |
| `DelayQueue` | `DelayQueue<Delayed> q = new DelayQueue<>();` | Elements only available after their delay expires | `PriorityQueue` + lock | Earliest expiry first | `poll` O(log n) | No nulls | Elements implement `Delayed`; good for retry/backoff scheduling |
