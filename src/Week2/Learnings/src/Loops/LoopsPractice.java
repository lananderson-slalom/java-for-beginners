package Week2.Learnings;

import java.util.LinkedList;

public class LoopsPractice {
    // ! While Loops
    // Use when # of iterations is NOT fixed

    // ? syntax:
    // while(condition){
    // statements...
    // }

    // While loop that counts to 5
    int number = 0;while(number<5)
    {
        System.err.println();
        number++;
    }

    // Empty while loop used for time delay
    long timedelay = 0;while(++timedelay<10000);

    // Infinite While Loop
    int number2 = 5;while(number2==5)
    {
        System.out.println("This is unending!");
    }

    // ! Do-While Loops
    // exit controlled loop, executed statements before checking condition
    // Use when # of iterations is NOT fixed and you must execute statements at
    // least once

    // ? syntax:
    // do {}
    // while(condition)

    int number3 = 0;do
    {
        System.out.println(number3);
        number++;
    }while(number<5);

    // ! For Loops
    // I already understand classic well
    // BUT ITERATABLE FOR LOOPS

    List<String> names = new LinkedList<>();names.add("John");names.add("Jane");for(
    String name:names)
    {
        System.out.println(name);
    }
}