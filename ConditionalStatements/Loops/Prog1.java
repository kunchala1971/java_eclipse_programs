import java.util.Scanner;

public class Prog1 {
    public static void main(String[] args) {
        int amount = 0, inputAmount;
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Amount");
        inputAmount = in.nextInt();
        while (inputAmount > 0) {
            amount += inputAmount;
            System.out.println("Cumilative Amount:" + amount);
            System.out.println("Enter Amount");
            inputAmount = in.nextInt();
        }
    }
}
