package training;

import java.util.Scanner;
//No Arguments pass but return value
public class Fun4 {

	public static float calculateArea()
	{
		float r,PI=3.1416f,area;
		Scanner in=new Scanner(System.in);
		System.out.println("Enter radius value");
		r=in.nextFloat();
		area=PI*r*r;
		System.out.print(r+ " ");
		return(area);
	}
	public static void main(String[] args) {
		float area;
		
		area=calculateArea();
		System.out.println(" Area is " + area);
	
		area=calculateArea();
		System.out.println(" Area is " + area);
		
		area=calculateArea();
		System.out.println(" Area is " + area);
}

}
