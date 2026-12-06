/*
create a java application where we have one interface it contains one abstract method and one defined method, inside this interface we have two interfaces with respect to individual abstract methods, then provide an implementation for all these interfaces into one concrete class and then invoke all these methods by providing dynamic inputs.
*/
import java.util.*;
interface A
{
	default int m1(Boolean b)
	{
		System.out.println("outer class A");
		return D.s.nextInt();	
	}
	int m2();
	interface B
	{
		int m3();
		int c=10;	
	}
	interface C
	{
		int m4();
		static void m6()
		{
			System.out.println(A.C.c);
		}
	}
}
class D implements A,A.B,A.C
{	static Scanner  s=new Scanner(System.in);
	public int m2()
	{
		System.out.println("method 2");
		return s.nextInt();
	}
	public int m3()
	{
		System.out.println("method 3");
		return s.nextInt();
	}
	public int m4()
	{
		System.out.println("method 4");
		return s.nextInt();
	}
	public static void main(String args[])
	{
		D obj=new D();
		obj.m2();
		obj.m3();
		obj.m4();
		A obj1=(A)obj;
		obj1.m1(true);
		A.C.m6();
	}
}