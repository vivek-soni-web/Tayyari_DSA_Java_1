package Basic_1;
import java.util.Scanner;
public class SquareOfNumber {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

        System.out.print("Enter value: ");
        double r = sc.nextDouble();
        double a = r * r;
        System.out.print("Square is: ");
        System.out.println(a);
    }
}
