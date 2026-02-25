package training;

import java.util.Scanner;
//Arguments pass but no return value
public class Fun2 {

	
		public static void calculateArea(float r)
		{
			float PI=3.1416f,area;
			area=PI*r*r;
			System.out.println(r + " Area is " + area);
		}
		public static void main(String[] args) {
			float r;
			Scanner in=new Scanner(System.in);
			System.out.println("Enter radius value");
			r=in.nextFloat();
			calculateArea(r);
			System.out.println("Enter radius value");
			r=in.nextFloat();
			calculateArea(r);
			System.out.println("Enter radius value");
			r=in.nextFloat();
			calculateArea(r);

		}

	

}
