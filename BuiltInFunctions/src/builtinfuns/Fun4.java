package builtinfuns;

import java.util.Scanner;
import java.util.StringTokenizer;

public class Fun4 {
    public static void main(String args[]) {
        String name;
        Scanner in = new Scanner(System.in);
        name = in.nextLine();
        StringTokenizer st = new StringTokenizer(name);
//        while (st.hasMoreTokens()) {
//            System.out.println(st.nextToken());
//        }
        System.out.println(st.nextToken());
        System.out.println(st.nextToken());
        System.out.println("Iterators it remebers where are stop");
        System.out.println(st.nextToken());
        System.out.println(st.nextToken());

    }
}
