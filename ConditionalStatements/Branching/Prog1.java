package ConditionalStatements.Branching;

import java.util.Scanner;

//if you write after if or after else single line of statement no need of brackets
//if you write muliti statements after if or after else we should use brace brackets
public class Prog1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String player_name;
        int score;
        System.out.println("Enter Player Name");
        player_name = scanner.next();
        System.out.println("Enter Score");
        score = scanner.nextInt();
        if (score == 0)

            System.out.println(player_name + " Played Score is " + score + " Dockout");

        else if (score > 0 && score < 50)

            System.out.println(player_name + " Played Score is " + score + " Below Half Century");

        else if (score == 50)

            System.out.println(player_name + " Played Score is " + score + " Half Century");

        else if (score > 50 && score < 100)

            System.out.println(player_name + " Played Score is " + score + " Above Half Century");

        else

            System.out.println(player_name + " Played Score is " + score + " Above Half Century");
    }
}
