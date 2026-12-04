### `final` — what it applies to

| Applied to | Meaning |
|---|---|
| Variable / field | Can be assigned once; can't be reassigned |
| Method | Subclasses can't override it |
| Class | Can't be extended (`String` is `final`) |
| Parameter | Can't be reassigned inside the method |

### Access modifiers, most to least restrictive

| Modifier | Who can access |
|---|---|
| `private` | Only the same class |
| *(no modifier)* — package-private | Any class in the same package |
| `protected` | Same package + subclasses anywhere |
| `public` | Everyone |

### Other modifiers worth knowing

| Modifier | Effect |
|---|---|
| `static` | Belongs to the class, not an instance |
| `abstract` | No body; subclasses must implement |
| `synchronized` | One thread at a time (methods) |
| `transient` | Skipped during serialization |
| `volatile` | Always read from main memory (threads) |
| `sealed` (Java 17+) | Only listed classes may extend it |
