package training;
//The function name is common and the arguments is the different i.e called functions overloading
public class FunOverLoading {
	public static int sum(int arg1,int arg2)
	{
		return(arg1+arg2);
	
	}
	public static float sum(int arg1,float arg2)
	{
		return(arg1+arg2);
	
	}
	public static float sum(float  arg1,int  arg2)
	{
		return(arg1+arg2);
	
	}
	public static float sum(float arg1,float arg2)
	{
		return(arg1+arg2);
	
	}
	public static int sum(int arg1,int arg2,int arg3)
	{
		return(arg1+arg2+arg3);
	}
	public static float sum(int arg1,float  arg2,int arg3)
	{
		return(arg1+arg2+arg3);
	}
	public static float sum(int arg1,float  arg2,float arg3)
	{
		return(arg1+arg2+arg3);
	}
	public static float sum(float arg1,float  arg2,float arg3)
	{
		return(arg1+arg2+arg3);
	}
	public static void main(String[] args) {
		
		int a=10,b=20,c=40;
		float x=10.65f,y=56.78f,z=18.89f;
		System.out.println(sum(a,b));
		System.out.println(sum(a,b,c));
		System.out.println(sum(x,y));
		System.out.println(sum(a,y));
		System.out.println(sum(x,a));
		System.out.println(sum(x,y,z));

	}

}
