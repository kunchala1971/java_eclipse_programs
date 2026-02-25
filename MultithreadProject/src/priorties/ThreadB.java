package priorties;

public class ThreadB  extends Thread {
	public void run()
	{
		try
		{
			for(int i=1;i<=5;i++)
			{
				System.out.println("\nThread B I:" + i);
			}
			System.out.println("\nThread B is Closed");
		}
		catch(Exception ex)
		{
			System.out.println("Threa B " + ex);
		}
	}
}