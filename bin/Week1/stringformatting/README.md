## chars
```
char j = 'j';
```
unicode for j 
```
char uniChar = '\0x004a'; 
char[] charArray = {'1', '2', '3', '4'};
```

### Methods
isLetter()
isDigit()
isWhitespace()
isUpperCase()
isLowerCase()
toUpperCase()
toLowerCase()
toString()

## Strings
### Java 8+ Methods
char charAt(int index)
int compareTo(String anotherString)
String concat(String str)
int hashCode()
int indexOf()
int length()
String replace()
String replaceAll()
String[] split(String regex)
boolean startsWith(String prefix)
String substring(int beginIndex)
String toLowerCase()
String toUpperCase()
String trim() 
### Java 11+ Methods
isBlank()
lines() --> returns a stream containing a collection of all * substrings split by lines (needs java.util.stream.Collectors)
strip() - removes all whitespace from a string, unicode aware
repeat(int) - repeats a string (int) times
### Java 13+ Methods
Text Blocks:
```
String block = """
Brian went on to say that 'Text blocks are much more readable and much easier to debug or follow' 
"""
```

## Array Lists
Easily add/remove elements from an ArrayList
```
ArrayList<String> flexibleList = new ArrayList<String>()
```

## Naming Variables in Java
- Names must start with a letter, _, or $
- 1st char cannot be a #, rest can
- certain reserved words cannot be used(look it up)

# Formatting  Strings
Why would you need to covert between string and char? char is primitive, String is not

## char > String
```
Charachter.toString(char);
```

## string > char
```
StringName.charAt(int);
```

## string > char array
Creates primitive char[] array
```
stringNAme.toCharArray();
```

## Copy charachter from a string or part of string to a char array
stringName.getChars({int string start}, {int string end}, Destination, {int array start})
```
stringName.getChars(0, 16, charArray, 0);
```

## Streaming - chars method
Helpful when selecting characters in a string based on conditions of each charachter.
```
Charachter[] arraychars = str.chars().mapToObj(c -> (char) c).toArray(Charachter[]::new);
```

## String Array to String
```
String str = Arrays.toString(strArray);
```

## StringBuilder() and append()
Provides the option to conditionally add array elements to string 
```
StringBuilder stringb = new StringBuilder();
for(int i=0; i< strArray.length; i++){
    stringb.append(strArray[i] + " ");
}
```
### Methods on StringBuilder
insert, delete, reverse, setCharAt, and replace

## String Joiner
Add strings to the beginning and end of the constructed string & define chars to be used between array elements.
Java.util.StringJoiner must be imported
```
StringJoiner stringj = new StringJoiner(";;;","[", "]");
```

## Stream and Collector
Useful if provided a string to consume
Can be used to produce an array list
java.util.stream* and java.util.Arrays must be imported
```
return Stream.of(strarray).collect(Collectors.joining());
```

### Other Termination methods for Streams
Terminal operations run the pipeline and produce a result. If a method returns a `Stream`, it's intermediate; if it returns anything else, it's terminal — and the stream is spent afterward.

### Gather results into something

| Operation | Returns |
|---|---|
| `collect(Collectors.toList())` | `List<T>` |
| `toList()` | `List<T>` (immutable, Java 16+) |
| `toArray()` | `Object[]` or typed array |
| `collect(Collectors.toSet())` | `Set<T>` |
| `collect(Collectors.groupingBy(...))` | `Map<K, List<T>>` |
| `collect(Collectors.joining(", "))` | `String` |

### Reduce to a single value

| Operation | Returns |
|---|---|
| `count()` | `long` |
| `reduce(...)` | `Optional<T>` or `T` with an identity |
| `sum()`, `average()`, `max()`, `min()`, `summaryStatistics()` | numbers (on `IntStream` / `DoubleStream` / `LongStream`) |
| `max(comparator)`, `min(comparator)` | `Optional<T>` (on object streams) |

### Ask a yes/no or find one thing

| Operation | Returns |
|---|---|
| `anyMatch(pred)` | `boolean` — true if any element matches; stops at first hit |
| `allMatch(pred)` | `boolean` — true if every element matches |
| `noneMatch(pred)` | `boolean` — true if nothing matches |
| `findFirst()` | `Optional<T>` — first element, respects encounter order |
| `findAny()` | `Optional<T>` — any element; faster under parallel |

### Consume each item, return nothing

| Operation | Returns |
|---|---|
| `forEach(action)` | `void` |
| `forEachOrdered(action)` | `void` — guarantees order even in parallel |

### Notes

- A stream can't be reused after a terminal operation; calling another one throws `IllegalStateException`.
- `count()` looks cheap but still walks every element unless the stream can skip it.
- `findFirst()` and `findAny()` only differ in parallel streams — sequentially they behave the same.

## String to String Array
### split()
Splits string at commas
```
String[] strarray = str.split(",") 
```

### pattern.split()
pattern used as delimiter
```
String splitpattern = "\\s\\s"; //2 spaces
Pattern pattern = Pattern.compile(splitpattern)
```

## StringTokenizer Class
Splits a string obj into tokens
Split non-delimited string into array
delimiters can be specified, space = default
java.util.StringTokenizer must be imported
```
StringTokenizer tokenizer = new StringTokenizer(str);
String [] strarray = new String[tokenizer.countTokens()];
//Add tokens to an array
int i=0;
while(tokenizer.hasMoreTokens()){
    strarray[i] = tokenizer.nextToken();
    i++;
}
```


