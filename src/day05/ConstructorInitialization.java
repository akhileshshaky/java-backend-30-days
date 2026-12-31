
package day05;

public class ConstructorInitialization {

    int id;
    String name;

    ConstructorInitialization() {
        id = 101;
        name = "Java Developer";
    }

    public static void main(String[] args) {
        ConstructorInitialization obj =
                new ConstructorInitialization();

        System.out.println("ID: " + obj.id);
        System.out.println("Name: " + obj.name);
    }
}
