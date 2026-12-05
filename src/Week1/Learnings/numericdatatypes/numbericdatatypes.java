package Week1.Learnings.numericdatatypes;

import java.math.BigDecimal;

public class numbericdatatypes {
    public static void main(String[] args) {
        byte myByte = 2; // 8 bits -128 to 127
        short myShort = 128; // 16 bits -32768 to 32767
        int myInt = Integer.MAX_VALUE; // 32 bits
        // Add the L at the end to make it easier to read??
        long myLong = 1247483648L; // 64 bits

        System.out.println("Hello byte: " + myByte);
        System.out.println("Hello short: " + myShort);
        System.out.println("Hello int: " + myInt);
        System.out.println("Hello long: " + myLong);

        float myFloat = 2.4F;
        double myDouble = 2.4;

        System.out.println("Hello Float: " + myFloat);
        System.out.println("Hello Double: " + myDouble);

        double d2 = 0.9;
        double d3 = 0.3;
        double d4 = d2 - d3;

        System.out.println(d4);

        BigDecimal myBigDecimal1 = BigDecimal.valueOf(d2);
        BigDecimal myBigDecimal2 = BigDecimal.valueOf(d3);
        BigDecimal myBigDecimal3 = myBigDecimal1.subtract(myBigDecimal2);

        System.out.println(myBigDecimal3);
    }
}
