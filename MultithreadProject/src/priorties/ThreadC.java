package priorties;

public class ThreadC  extends Thread{
	public void run()
	{
		try
		{
			for(int i=1;i<=5;i++)
			{
				System.out.println("\nThread C I:" + i);
			}
			System.out.println("\nThread C is Closed");
		}
		catch(Exception ex)
		{
			System.out.println("Threa C " + ex);
		}
	}
}