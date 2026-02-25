package exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;
public class Exception2 {
	public static void main(String[] args) {
		int a[],n;
		Scanner in=new Scanner(System.in);
		try
		{
			System.out.println("Enter n value");
			n=in.nextInt();
			a=new int[n];
			System.out.println("Enter " + n + " Elements");
			for(int i=0;i<n;i++)
			{
				a[i]=in.nextInt();
			}
			System.out.println("The Elements are ");
			for(int i=0;i<n;i++)
			{
				System.out.print(a[i] + " ");
			}
		}
		catch(ArrayIndexOutOfBoundsException aiobx)
		{
			System.out.println(aiobx);
		}
		catch(InputMismatchException ex1)
		{
			System.out.println(ex1);
		}
		catch(Exception ex)
		{
			System.out.println(ex);
		}
		

	}

}
