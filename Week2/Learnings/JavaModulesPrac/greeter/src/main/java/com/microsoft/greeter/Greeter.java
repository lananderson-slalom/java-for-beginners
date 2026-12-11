package com.microsoft.greeter;

import com.microsoft.hello.Hello;

public class Greeter {

    public static void main(String args[]) {
        Hello hello = new Hello();
        System.out.println(hello.hello("Birdie"));
    }
}
