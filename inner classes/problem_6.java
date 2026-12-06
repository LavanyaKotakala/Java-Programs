/*
6. create a java application where we have one abstract class it contains one abstract method, one defined method, and one parameterized constructor, and one interface it contains one abstract method and one defined method then, provide the implementation for both abstract class and interface by using anonymous inner classes by providing dynamic inputs. (anonymous2.java)
*/
import java.util.*;
abstract class A
{
	static Scanner sc=new Scanner(System.in);
	A()
	{	
		System.out.println("constructor");
	}
	abstract void m1();
	 void m2()
	{
		System.out.println("method m2");
	}
	interface i
	{
		static int m3(Boolean b)
		{
		System.out.println("method 3");
		return sc.nextInt();	
		}
		void m4();		
	}
	
}
class Main
{
	A obj=new A()
	{
		void m1()
		{
			System.out.println("method 1");
		}
	};
	A.i obj1=new A.i()
	{
		public void m4()
		{
			System.out.println("method 4");
		}
	};
	public static void main(String args[])
	{
		Main m=new Main();
		m.obj.m1();
		m.obj1.m4();
		m.obj.m2();
		A.i.m3(A.sc.nextBoolean());
	}
}