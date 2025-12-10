// Combined Java Programs - Day 3 Practice

// ===== File: Book.java =====
public class Main {

    public static void main(String[] args) {

        Book book1 = new Book();
        Book book2 = new Book("Java Programming", "Sakshi", 2024);

        System.out.println("Book 1:");
        book1.displayInfo();

        System.out.println("Book 2:");
        book2.displayInfo();
    }
}

class Book {
    String title;
    String author;
    int year;

    public Book() {
        this.title = "Not specified";
        this.author = "Unknown";
        this.year = 0;
    }

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Year: " + year);
        System.out.println();
    }
}


// ===== File: ConstructorOverloading.java =====
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int l = s.nextInt();
        int w = s.nextInt();
        int h = s.nextInt();

        Constructor cuboid = new Constructor(l, w, h);

        s.close();
    }
}

class Constructor {
    int length, width, height;

    Constructor() {
        length = 10;
        width = 10;
        height = 10;
        System.out.println("Constructor without parameter");
        float volume = length * width * height;
        System.out.println("Volume is " + volume);
    }

    Constructor(int l, int w, int h) {
        this(); 
        length = l;
        width = w;
        height = h;
        System.out.println("Constructor with parameter");
        float volume = length * width * height;
        System.out.println("Volume is " + volume);
    }
}


// ===== File: Person.java =====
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


// ===== File: SumOfDigits.java =====
import java.util.Scanner;

public class SumOfDigits {
    public static int sumDigits(int n) {
        if (n < 0)
            n = -n;  
        if (n == 0)
            return 0;
        return (n % 10) + sumDigits(n / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(sumDigits(num));
        sc.close();
    }
}


