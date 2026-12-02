package Practice;
import java.util.Scanner;

public class Circle extends Shape{
    double a, r;
    double pi = 3.14;
    Scanner sc = new Scanner(System.in);
    Circle() {
        System.out.print("Enter the radius of circle: ");
        r = sc.nextInt();
    }
    @Override 
    double calculateArea() {
        a = pi*(r*r);
        return a;
    }
}
