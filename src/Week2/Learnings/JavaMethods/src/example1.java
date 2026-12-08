public class example1 {
    // Every Java Application/Java Source File has a Java Extension. This one's is
    // example1.java
    // Every Java File or Java Application has at least one class
    //

    // The line for every main java method
    // public = accessible by everything
    // static = loaded at runtime(as opposed to???)
    // void = doesn't return anything
    // main is reserve keyword
    // args =
    public static void main(String[] args)

    {

        System.out.println("Ex 1 Instance variables go here, Before the Loop");
        int x = 1;

        while (x < 4) {
            System.out.println("Ex 1 Running a loop");
            System.out.println("Ex 1 Value of x is " + x);
            x = x + 1;
        }
        System.out.println("Ex 1 This is where values are returned, if any, after the loop");

    }
}
