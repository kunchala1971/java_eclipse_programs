package multithreads;

public class Prog1 extends Thread {

	public void run()
	{
		try
		{
			System.out.println("\nMy Thread Started");
			for(int i=1;i<=5;i++)
			{
				System.out.println("\nI=" + i);
				if(i==1 || i==3)
				{
					sleep(3000);
				}
			}
		}
		catch(Exception ex)
		{
			System.out.println(ex);		
		}
	}
	public static void main(String[] args) {
		
	Prog1 myThread=new Prog1();
	myThread.start();
	System.out.println("The Above Thread is Started");
	}

}
