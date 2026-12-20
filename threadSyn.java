import java.util.*;
class threadSyn
{
	public static void main(String args[])
	{
		table tb = new table();
		thread1 th1 = new thread1("th1",tb);
		thread2 th2 = new thread2("th2",tb);
		
		th1.start();
		th2.start();
	}
}
class table
{
	synchronized public void get_table(int a)
	{
		for(int i = 1; i <= 10; i++)
		{
			try{
				System.out.println(a+" * "+i+" = "+(a*i));
				Thread.sleep(1000);
			}
			catch(Exception e)
			{
				System.out.println(e);
			}
		}
	}
}
class thread1 extends Thread
{
	table t;
	String tname;
	thread1(String tname,table t)
	{
		this.t = t;
		this.tname = tname;
	}
	public void run()
	{
		t.get_table(5);
	}
}
class thread2 extends Thread
{
	table t;
	String tname;
	thread2(String tname,table t)
	{
		this.t = t;
		this.tname = tname;
	}
	public void run()
	{
		t.get_table(10);
	}
}