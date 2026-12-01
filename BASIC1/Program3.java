package BASIC1;
import java.util.Scanner;

public class Program3 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st number :");
        int a = sc.nextInt();
        System.out.println("Enter 2nd number :");
        int b = sc.nextInt();
        int sum = a + b;
        int sub = a - b;
        int mul = a * b;
        int div = a / b;
        System.out.println("Sum of " + a + " and " + b + " is: " + sum);
        System.out.println("Subtraction of " + a + " and " + b + " is: " + sub);
        System.out.println("Multiplication of " + a + " and " + b + " is: " + mul);
        System.out.println("Division of " + a + " and " + b + " is: " + div);
    }
}
