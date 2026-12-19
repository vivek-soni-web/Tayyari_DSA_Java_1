package If_Else;
import java.util.Scanner;

public class MagnitudeIsSmaller {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
//        if(x=-x && -x<69)
            System.out.println(Math.abs(x));
    }
}
