import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class ArithmeticOperations {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter the first number: ");
        int num1 = Integer.parseInt(br.readLine().trim());
        System.out.print("Enter the second number: ");
        int num2 = Integer.parseInt(br.readLine().trim());

        System.out.println("Sum: " + (num1 + num2));
        System.out.println("Difference: " + (num1 - num2));
        System.out.println("Product: " + (num1 * num2));
        System.out.println("Quotient: " + (num2 != 0 ? (num1 / num2) : 0));
        System.out.println("Remainder: " + (num2 != 0 ? (num1 % num2) : 0));
    }
}
