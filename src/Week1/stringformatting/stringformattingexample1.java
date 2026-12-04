import java.util.regex.Pattern;
import java.util.StringTokenizer;
import java.util.StringJoiner;
import java.util.stream.*;
import java.util.Arrays;
import java.util.ArrayList;

public class stringformattingexample1 {

    // char to String

    public static String charToString(char c) {
        return Character.toString(c);
    }

    // String to char
    // Could update this to also take int i as a parameter
    public static char StringToChar(String str) {
        return str.charAt(0);
    }

    // String to char array

    public static char[] StringToCharUsingtoCharArray(String str) {
        // String str = "onetwothreefourfive";
        char chararray[] = str.toCharArray();
        for (char ch : chararray) {
            System.out.println(ch);
        }
        return chararray;

    }

    public static char[] StringToCharUsinggetChars(String str) {
        // String str = "onetwothreefourfive";
        char[] chararr = new char[8];
        // start of sting you want to convert, end of string you want to convert, name
        // of the array you want to convert the string to, and index of where in new
        // array you want to start creating elements
        str.getChars(8, 16, chararr, 0);
        for (char ch : chararr) {
            System.out.print(ch + " ");
        }
        return chararr;
    }

    // ? I don't get why youd want to use this
    // - if an api or something wants the Character type directly
    // - you want to transform while converting {str.chars().filter(c ->
    // !Character.isWhitespace(c)).mapToObj(c -> (char) c)}
    public static Character[] StringToCharUsingChar(String str) {
        // String str = "onetwothreefourfive";
        Character[] arraychars = str.chars()
                .mapToObj(c -> (char) c)
                .toArray(Character[]::new);
        for (Character ch : arraychars) {
            if (Character.isLowerCase(ch))
                System.out.print(ch + " ");
        }
        return arraychars;
    }

    // String Array to String

    // When array is well delimited, Every value is in quotes and separated by
    // commas(as an example)
    public String ArraytoStringusingtoString(String[] strarray) {
        // String[] strarray = {"One","Two", "Three", "Four","Five"};
        String str = Arrays.toString(strarray);
        return str;
    }

    // when you want to evaluate elements in your string before you decide on adding
    // it
    public String ArraytoStringusingStringBuilderandAppend(String[] strarray) {
        // String[] strarray = {"One","Two", "Three", "Four","Five"};
        StringBuilder stringb = new StringBuilder();
        for (int i = 0; i < strarray.length; i++) {
            stringb.append(strarray[i] + " ");
        }
        return stringb.toString();

    }

    // must import java.util.StringJoiner;
    // If you want to add something additional to the string
    public String ArraytoStringusingStringJoiner(String[] strarray) {
        // String[] strarray = {"One","Two", "Three", "Four","Five"};
        StringJoiner stringj = new StringJoiner(";;;", "[", "]");
        for (int i = 0; i < strarray.length; i++) {
            stringj.add(strarray[i] + "/");
        }
        return stringj.toString();
    }

    // must import java.util.stream.* and java.util.Arrays;
    // you want to take
    public String ArraytoStringusingStreamandcollector(String[] strarray) {
        // String[] strarray = {"One","Two", "Three", "Four","Five"};
        return Stream.of(strarray).collect(Collectors.joining());
    }

    // String to String Array
    public String[] StringToArrayusingSplit(String str) {
        // String[] strarray = {"One","Two", "Three", "Four","Five"};
        String[] strarray = str.split(",");
        if (strarray.length > 0) {
            for (String elm : strarray) {
                System.out.print(elm + " ");
            }
        }
        return strarray;
    }

    // must import java.util.regex.Pattern;
    public String[] StringToArrayusingPattern(String str) {
        // String str = "one two three four five";
        String splitpattern = "\\s\\s"; // 2 spaces
        Pattern pattern = Pattern.compile(splitpattern);
        String[] strarray = pattern.split(str);
        for (int i = 0; i < strarray.length; i++) {
            System.out.println("strarray[" + i + "]=" + strarray[i]);
        }
        return strarray;
    }

    // must import java.util.StringTokenizer;
    public String[] StringToArrayusingTokenizer(String str) {

        // String str = "one, two, three, four, five";
        StringTokenizer tokenizer = new StringTokenizer(str, ",");
        String[] strarray = new String[tokenizer.countTokens()];
        // Add tokens to our array
        int i = 0;
        while (tokenizer.hasMoreTokens()) {
            strarray[i] = tokenizer.nextToken();
            i++;
        }
        for (String stritem : strarray) {
            System.out.println(stritem);
        }
        return strarray;
    }

}
