import java.util.*;
interface I
{
	int a=10;
	default void m1()
	{
	System.out.println("method 1");
	}
	void m2();
}
interface I2
{
	void m3();
	void m4();
	static void m5()
	{
		System.out.println("method 5");
	}
}
class Demo implements I,I2
{
	public void m2()
	{
		System.out.println("method 2");
	}
	public void m3()
	{
		System.out.println("method 3");
	}
	public void m4()
	{
		System.out.println("method 4");
	}
	static void display(I2 d)
	{
	d.m2();
	d.m3();
	d.m4();
	d.m1();
	I2.m5();
	System.out.println(I.a);	
	}
	public static void main(String args[])
	{
	I2 obj=new Demo();
	display(obj);
	}	
}
