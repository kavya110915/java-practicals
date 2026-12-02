package Practice;
import java.util.Scanner;
public class Square extends Shape {
    double s, a;
    Scanner sc = new Scanner(System.in);
    Square() {
        System.out.print("Enter the side of the square: ");
        s = sc.nextDouble();
    }
    @Override 
    double calculateArea() {
        a = s * s;
        return a;
    }
}
