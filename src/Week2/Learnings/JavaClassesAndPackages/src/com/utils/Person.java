package Week2.Learnings.utils; // ! <--- Package name

// ! Package name + Simple Name = Fully Qualified Name: forms the namespace in the java runtime

// ! The runtime is going to be handed the Fully Qualified Name of a class and it's going to find the Main method
// ! and start executing your Java application from this main method
/**
 * Person
 */
// Looking at the features found in the source code for a simple Java
// application
public class Person { // ! <--- Class Declaration(Simple name: Person)

    private String name; // ! <--- Fields declared to hold internal state

    public Person(String name) { // ! <--- Constructor, we call this to create a new instance of Person
        this.name = name;
    }

    public String getName() { // ! <--- Method(s)
        return name;
    }

    public static void main(String[] args) { // ! <--- Entry point, Main Method
        Person hero = new Person("Deku");
        System.out.println(hero.getName());
        Person villian = new Person("All For One");
        System.out.println(villian.getName());
    }

}
