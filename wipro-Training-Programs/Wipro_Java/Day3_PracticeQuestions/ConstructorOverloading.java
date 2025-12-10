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
