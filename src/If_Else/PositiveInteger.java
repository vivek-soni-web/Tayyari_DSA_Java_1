package If_Else;
import java.util.Scanner;

public class PositiveInteger {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = sc.nextInt();
        if(n%5 == 0) System.out.println("Divisible by five: ");
        if(n%3 == 0) System.out.println("Divisible by three: ");
        if(n%5 >= n%3) System.out.println("Not Divisible by five or three");
    }

}
