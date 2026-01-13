package other;

// class Hi extends Thread -> Runnable is an interface
class Hi implements Runnable
{
	public void run()
	{
		for(int i=0;i<=5;i++)
		{
			System.out.println("hi");
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
 
//class Hello extends Thread
class Hello implements Runnable
{
	public void run()
	{
		for(int i=0;i<=5;i++)
		{
			System.out.println("hello");
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
public class MultipleThreads {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Hi obj1 = new Hi();
        Hello obj2 = new Hello();
        // main will move to next method only when previous is executed
        // start method belongs to Thread class, it calls run method
        // start schedules Thread execution 
//        obj1.start();
//        obj2.start(); // cant be used with Runnable Interface
        // obj1 is a Runnable object
        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);
        
        t1.start();
        t2.start();
//        System.out.println(obj1.getPriority());
        // priority goes from 1-10 , 1->least,10->highest,5->default
        
//        obj2.setPriority(Thread.MAX_PRIORITY);
        // scheduler - allows which thread to execute 
        // multi core cpus - multiple threads executed same time
        // sleep allows thread to go in waiting state
	}

}
