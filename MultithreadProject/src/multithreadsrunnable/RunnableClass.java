package multithreadsrunnable;

public class RunnableClass {

	public static void main(String[] args) {
		Count cnt=new Count();
		try
		{
			while(cnt.myThread.isAlive())
			{
				System.out.println("Thred is Running");
				Thread.sleep(3000);
			}
			System.out.println("Threa is Dead");
		}catch(Exception ex)
		{
			System.out.println(ex);
		}

	}

}
