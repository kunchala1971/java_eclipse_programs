package training;

import java.util.Scanner;
//Arguments pass and return value
public class Fun3 {


		public static float calculateArea(float r)
		{
			float PI=3.1416f,area;
			area=PI*r*r;
			return(area);
		}
		public static void main(String[] args) {
			float r,area;
			Scanner in=new Scanner(System.in);
			System.out.println("Enter radius value");
			r=in.nextFloat();
			area=calculateArea(r);
			System.out.println(r + " Area is " + area);
			System.out.println("Enter radius value");
			r=in.nextFloat();
			area=calculateArea(r);
			System.out.println(r + " Area is " + area);
			System.out.println("Enter radius value");
			r=in.nextFloat();
			area=calculateArea(r);
			System.out.println(r + " Area is " + area);


	}

}
