package BASIC1;
import java.util.Scanner;

public class Program4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the length of rectangle :");
        int length = sc.nextInt();
        System.out.println("enter the breadth of rectangle :");
        int breadth = sc.nextInt();
        int area = length * breadth;
        System.out.println("Area of rectangle is : " + area);
    }
}
