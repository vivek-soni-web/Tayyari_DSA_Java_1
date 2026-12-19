package If_Else;
import java.nio.channels.ClosedSelectorException;
import java.util.Scanner;

public class ProfitOrLoss {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter CP: ");
        int cp = sc.nextInt();
        System.out.print("Enter SP: ");
        int sp = sc.nextInt();
//        if(sp > cp) {
//            double profit = sp - cp;
//            double profitPercent = (profit / cp) * 100;
//
//            System.out.println("Profit is " + profit);
//            System.out.println("Profit Percentage is " + profitPercent + "%");
//        }
//        if (cp > sp) {
//            double loss = cp - sp;
//            double lossPercent = (loss / sp) * 100;
//
//            System.out.println("loss is " + loss );
//            System.out.println("Loss percentage is " + lossPercent + "%");
//        }
//        if (cp == sp) System.out.println("No profit No Loss");

        if(sp > cp) {
            double profit = sp - cp;
            double profitPercent = (profit / cp) * 100;

            System.out.println("Profit is " + profit);
            System.out.println("Profit Percentage is " + profitPercent + "%");
        }
        else if (cp > sp) {
            double loss = cp - sp;
            double lossPercent = (loss / sp) * 100;

            System.out.println("loss is " + loss );
            System.out.println("Loss percentage is " + lossPercent + "%");
        }
        else System.out.println("No profit No Loss");
    }
}
