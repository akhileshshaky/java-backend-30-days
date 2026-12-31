
package day05;

public class ConstructorChaining {

    String name;
    int age;

    ConstructorChaining() {
        this("Unknown", 0);
    }

    ConstructorChaining(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        ConstructorChaining obj1 = new ConstructorChaining();
        ConstructorChaining obj2 =
                new ConstructorChaining("Akhilesh", 21);

        obj1.display();
        obj2.display();
    }
}
