/* create a Java Application with a class A having one static variable ,one non-static variable and one parameterized constructor inherit these properties to class B having one static variable ,one non-static variable one single parametrized constructor one double parametrized constructor and one non static method M1()this has to print the variables of A and B, Inherit these properties to class c having one static variable one non-static variable one object parametrized constructor. Create a class test with main method execute all the constructors invoke m1() method and print the variables of c from main() method.use Dynamic inputs
*/
import java.util.*;
class A
{
	static int  a=Test.sc.nextInt();
	char c=Test.sc.next().charAt(0);
	A(float f)
	{
		System.out.println(f+"A constructor");
		
	}
}
class B extends A
{
	static Boolean b=Test.sc.nextBoolean();
	String s=Test.sc.next();
	B(int a)
	{
		this(Test.sc.nextDouble(),Test.sc.next());
		System.out.println(a+"single parametized constructor");
	}
	B(double d ,String s)
	{
		super(Test.sc.nextFloat());
		System.out.println(d+" "+s);
		System.out.println("Double parametrized B constructor");
	}
	void M1()
	{
		System.out.println(a);
		System.out.println(c);
		System.out.println(b);
		System.out.println(s);	
	}
}
class C extends B
{
	static int e=Test.sc.nextInt();
	short f=Test.sc.nextShort();
	C()
	{
		super(Test.sc.nextInt());
		System.out.println("one parametrized c constructor");
	}
	C(C obj)
	{
		super(Test.sc.nextInt());
		System.out.println("two parametrized c constructor");
	}
}
class Test
{	static Scanner sc=new Scanner(System.in);
	public static void main(String args[])
	{	
		C obj1=new C(new C());
		obj1.M1();
		System.out.println(obj1.f);
		System.out.println(obj1.e);
	}
}