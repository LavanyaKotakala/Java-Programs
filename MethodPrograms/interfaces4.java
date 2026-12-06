/*
create a java application where we have one abstract class with 2 abstract methods and 1 defined method with different parameters and return types, we have 1 interface with one abstract method and one defined method then we have separate class Test with non static method Display() having parameters as abstract class and its returned interface object then we have to invoke those methods inside display method by providing functional for abstract class by using extends and implements
*/
import java.util.*;
interface I1
{
	void m1();
	default void m2()
	{
		System.out.println("m2");
	}
}
abstract class A implements I1  //methods are with defalut modifier
{
	abstract char m3(int a);
	abstract String m4(float f);
	float m5(double d)
	{
		System.out.println(d);
		return Test.sc.nextFloat();
	}
}
class B extends A
{	public char m3(int a)	
	{
		System.out.println(a);
		return Test.sc.next().charAt(0);
	}
	String m4(float f)
	{
		System.out.println(f);
		return Test.sc.next();
	}
	void m1()
	{
		System.out.println("m1");
	}

	
}
class Test
{	static Scanner  sc=new Scanner(System.in);
	I1 Display(A obj)
	{	I1 b=(I1)obj;
		System.out.println(obj.m3(sc.nextInt()));
		System.out.println(obj.m4(sc.nextFloat()));
		System.out.println(obj.m5(sc.nextDouble()));
		b.m1();
		b.m2();
		return obj ;
	} 
	public static void main(String args[])
	{
		new Test().t.Display(new B());
		
	}
}
