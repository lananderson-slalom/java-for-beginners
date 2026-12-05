package primitivearrays;

import java.util.Arrays;

public class PrimArrays {
    public static void main(String[] args) {
        // var array = new int[4];
        // var array = new char[4];
        // var array = new double[4];
        // var array = new String[4];
        // var array = new int[] { 4, 3, 2, 1 };
        var array = new int[][] { { 4, 3, 2, 1 }, { 8, 7, 6, 5 } };
        System.out.println("Length = " + array.length);
        for (int i = 0; i < array.length; i++) {
            // array[0] = 5;
            // array[0] = '5';
            // array[0] = 2.0d;
            // array[0] = "beepboop";
            // System.out.println(array[0]);
            // System.out.println(array[1]);
            // System.out.println(array[4]);
            // System.out.println(Arrays.toString(array));
            System.out.println(Arrays.toString(array[i]));
            // Arrays.sort(array);
            Arrays.sort(array[i]);
            // System.out.println(Arrays.toString(array));
            System.out.println(Arrays.toString(array[i]));
            System.out.println(array[i][0]);
            System.out.println(array[i][1]);
        }
    }
}
