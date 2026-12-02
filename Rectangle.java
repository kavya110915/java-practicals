package Practice;
import java.util.Scanner;

public class Rectangle extends Shape {
    double l, b, a;
    Scanner sc = new Scanner(System.in);
    Rectangle() {
        System.out.print("Enter the length of the rectangle: ");
        l = sc.nextDouble();
        System.out.print("Enter the breadth of the rectangle: ");
        b = sc.nextDouble();
    }
    double calculateArea() {
        a = l*b;
        return a;
    }
}
