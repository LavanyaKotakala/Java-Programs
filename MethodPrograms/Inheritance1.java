/* 
 Create a Java Application with a class A having one static variable , two non-static variables and one parameterized constructor, non-static method M1() 
with parameter and return type and inherit properties from class A to class B having two static variables one non-static variable , one non-static method m2()
with parameter and return type .Create a class Test having main method ,invoke m1(),and m2() methods under main method [Do not create class a object ,use Dynamic Inputs ,Test class should not inherit A and B] 
*/

import java.util.*;
class A
{	static Scanner sc=new Scanner(System.in); 
	static int a=sc.nextInt();
	double b=sc.nextDouble();
	char c=sc.next().charAt(0);
	A(float f)
	{
		System.out.println(f);
	}
	double M1(char a)
	{	
		System.out.println(c);
		return sc.nextDouble();
	}
}
class B extends A
{
	static Scanner sc=new Scanner(System.in);
	static float f=sc.nextFloat();
	static boolean e=sc.nextBoolean();
	short s=sc.nextShort();
	B()
	{	super(f);
		System.out.println(b);
	}
	char M2(int a)
	{	
		System.out.println(a);
		return sc.next().charAt(0);
	}
}
class Test
{	public static void main(String[] args)
	{	Scanner sc=new Scanner(System.in);
		B obj=new B();
		System.out.println(obj.M2(sc.nextInt()));
		System.out.println(obj.M1(sc.next().charAt(0)));
	}
	
}

