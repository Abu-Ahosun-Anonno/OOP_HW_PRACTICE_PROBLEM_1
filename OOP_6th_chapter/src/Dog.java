public class Dog {
    private String name;
    private int age;
    private String breed;

    public Dog(String name, int age, String breed) {
        this.name = name;
        this.age = age;
        this.breed = breed;
    }

    public void bark() {
        System.out.println(name + " says: Woof!");
    }

    public void spin() {
        System.out.println(name + " is spinning around!");
    }

    public void run() {
        System.out.println(name + " is running fast!");
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getBreed() { return breed; }

    public static void main(String[] args) {
        Dog myDog = new Dog("Buddy", 3, "Golden Retriever");
        System.out.println(myDog.getName() + " (" + myDog.getBreed() + ", " + myDog.getAge() + " yrs)");
        myDog.bark();
        myDog.spin();
        myDog.run();
    }
}