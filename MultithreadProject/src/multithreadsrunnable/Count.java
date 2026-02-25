package multithreadsrunnable;

public class Count implements Runnable {
Thread myThread=new Thread(this,"Child Thread");
Count()
{
	myThread.start();
}
public void run()
{
	try
	{
		for(int i=1;i<=10;i++)
		{
			System.out.println("Count:" + i);
			Thread.sleep(1000);
		}
	}
	catch(Exception ex)
	{
		System.out.println(ex);
	}
}
}
