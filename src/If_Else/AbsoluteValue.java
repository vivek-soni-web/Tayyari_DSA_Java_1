package If_Else;
import java.util.Scanner;

public class AbsoluteValue {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int x = sc.nextInt();
//        if(x >= 0) System.out.println(x);
//        else System.out.println(-x);
//                        OR
        if(x < 0) x = -x;
        System.out.println(x);
    }
}
