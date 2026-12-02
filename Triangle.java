package Practice;
import java.util.Scanner;
public class Triangle extends Shape {
    double b, h, a;
    Scanner sc = new Scanner(System.in);
    Triangle() {
        System.out.print("Enter the size of the base of the traingle: ");
        b = sc.nextDouble();
        System.out.print("Enter the height of the Triangle: ");
        h = sc.nextDouble();
    }
    @Override 
    double calculateArea() {
        a = (1 * b * h)/2;
        return a;
    }
}
