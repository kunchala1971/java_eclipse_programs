import java.util.Scanner;

public class Prog2 {
    public static void main(String[] args) {
        int amount = 0, inputAmount;
        Scanner in = new Scanner(System.in);
        do {
            System.out.println("Enter Amount");
            inputAmount = in.nextInt();
            if (inputAmount > 0) {
                amount += inputAmount;
            } else {
                System.out.println("Your Given Amount is not in the Range(>0)");
            }

            System.out.println("Cumilative Amount:" + amount);

        } while (inputAmount > 0);
    }
}
