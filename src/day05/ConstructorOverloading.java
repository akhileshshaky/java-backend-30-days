
package day05;

public class ConstructorOverloading {

    String name;
    int age;

    ConstructorOverloading() {
        name = "Unknown";
        age = 0;
    }

    ConstructorOverloading(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public static void main(String[] args) {
        ConstructorOverloading obj1 =
                new ConstructorOverloading();

        ConstructorOverloading obj2 =
                new ConstructorOverloading("Akhilesh", 21);

        System.out.println(obj1.name + " - " + obj1.age);
        System.out.println(obj2.name + " - " + obj2.age);
    }
}
