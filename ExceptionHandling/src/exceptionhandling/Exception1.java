package exceptionhandling;

import java.util.*;


public class Exception1 {
	public static void main(String[] args) {
		int a,b;
		float c;
		try
		{
			Scanner in=new Scanner(System.in);
			System.out.println("Enter a,b values");
			a=in.nextInt();
			b=in.nextInt();
			c=a/b;
			System.out.println("A= " + a + " B= " + b + " C=" +c);
		}

		catch(InputMismatchException ime)
		{
			System.out.println("Input Mismatch Excepiton Raised");	
		}
		catch(ArithmeticException ae)
		{
			System.out.println("Division by Zero Error");
		}
		catch(Exception ex)
		{
			System.out.println(ex);
		}
		finally
		{
			System.out.println("Try...Catch is Completed");
		}
	}

}
