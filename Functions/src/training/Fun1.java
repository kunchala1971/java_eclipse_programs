package training;

import java.util.Scanner;

public class Fun1 {
//No Arguments pass No Return values
	public static void calculateArea()
	{
		float r,PI=3.1416f,area;
		Scanner in=new Scanner(System.in);
		System.out.println("Enter radius value");
		r=in.nextFloat();
		area=PI*r*r;
		System.out.println(r + " Area is " + area);
	}
	public static void main(String[] args) {
		calculateArea();
		calculateArea();
		calculateArea();

	}

}
