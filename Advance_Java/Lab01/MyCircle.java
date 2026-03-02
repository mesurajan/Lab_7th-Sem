import java.util.Scanner;

public class MyCircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        float r = sc.nextFloat();

        Circle c = new Circle(r);

        System.out.println("Area: " + c.findArea());
        System.out.println("Circumference: " + c.findCircumference());

        sc.close();
    }
}