package Practice;

public class Main {
    public static void main(String[] args) {
        Circle c = new Circle();
        System.out.println("The area of the circle is: "+c.calculateArea());
        Rectangle r = new Rectangle();
        System.out.println("The area of the rectangle is: "+r.calculateArea());
        Triangle t = new Triangle();
        System.out.println("The area of the triangle is:"+t.calculateArea());
        Square s = new Square();
        System.out.println("The area of the square is: "+s.calculateArea());
    }
}