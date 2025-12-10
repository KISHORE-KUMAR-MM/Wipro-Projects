import java.util.Scanner;

public class Person {
    String name;
    int age;

    public void display(String name, int age) {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int age = sc.nextInt();

        Person obj = new Person();
        obj.display(name, age);

        sc.close();
    }
}
