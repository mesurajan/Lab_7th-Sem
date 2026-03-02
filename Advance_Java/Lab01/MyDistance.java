import java.util.Scanner;

public class MyDistance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Distance d1 = new Distance(5, 8);
        Distance d2 = new Distance(3, 10);

        Distance result = d1.addDistance(d2);

        System.out.print("Total Distance: ");
        result.displayDistance();

        sc.close();
    }
}