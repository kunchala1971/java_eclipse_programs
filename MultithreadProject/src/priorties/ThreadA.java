package priorties;

public class ThreadA extends Thread {
	public void run()
	{
		try
		{
			for(int i=1;i<=5;i++)
			{
				System.out.println("\nThread A I:" + i);
			}
			System.out.println("\nThread A is Closed");
		}
		catch(Exception ex)
		{
			System.out.println("Threa A " + ex);
		}
	}
}
