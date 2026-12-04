public abstract class Person {

    private int age;
    private String name;

    public Person(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public void getter() {
        System.out.println("Details Of The Student");
        System.out.println("Age: " + age);
        System.out.println("Name: " + name);
    }

    public abstract void displayDetails();
}