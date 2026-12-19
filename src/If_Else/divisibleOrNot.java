package If_Else;
import java.util.Scanner;

public class divisibleOrNot {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter Number: ");
    int x = sc.nextInt();
    if(x%5 == 0)
        System.out.println("Divisible by five");
    else
        System.out.println("Not divisible by five");
    }
}
