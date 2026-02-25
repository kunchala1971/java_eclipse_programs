package priorties;

public class MainClass {

	public static void main(String[] args) {
		
		ThreadA threada=new ThreadA();
		ThreadB threadb=new ThreadB();
		ThreadC threadc=new ThreadC();
		threada.setPriority(Thread.MIN_PRIORITY);
		threadb.setPriority(Thread.MAX_PRIORITY);
		threadc.setPriority(Thread.NORM_PRIORITY);
		System.out.println(threada.getPriority());
		System.out.println(threadb.getPriority());
		System.out.println(threadc.getPriority());
		threada.start();
		threadb.start();
		threadc.start();
	}

}
