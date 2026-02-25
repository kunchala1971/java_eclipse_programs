//command line arguments
public class Prog2 {
    public static void main(String params[]) {
        for (int i = 0; i < params.length; i++) // Dynamic Declaration
        {
            System.out.println(i + 1 + ") " + params[i]);
            // System.out.printf("%d %s",i,params[i]);
        }
    }
}
