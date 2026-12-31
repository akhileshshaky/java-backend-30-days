
package day05;

public class ParameterizedConstructor {

    String name;
    int age;

    ParameterizedConstructor(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public static void main(String[] args) {
        ParameterizedConstructor student =
                new ParameterizedConstructor("Akhilesh", 21);

        System.out.println("Name: " + student.name);
        System.out.println("Age: " + student.age);
    }
}
