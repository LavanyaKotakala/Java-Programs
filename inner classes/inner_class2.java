 /*
create a java application with an interface I having one undefined method m1() with parameter and return type ,with an inner interface I2 with 1 undefined method m2() and defined method m3() with parameters and return type, I2 having inner class A with 1 undefined method m4() and 1 parametrized constructor() and class A having member inner class B with 1 undefined method m5() ,implement all the methods inside class demo using ananymous classes ,invoke all the methods under main method oof class Test use dynamic inputs.
*/


import java.util.*;
interface I
{	Scanner sc=new Scanner(System.in);
	String m1(int a);
	interface I2
	{
		char m2(float f);
		abstract class A
		{
			A(int a)
			{
				System.out.println("inner class A "+a);	
			}
			abstract byte m4(short s);
			abstract class B
			{
				abstract boolean m5(boolean b);
				
			}
			
		}
		/*
		static float m3(byte b)
		{
			System.out.println("inner interface "+b);
			return I.sc.nextFloat();
		}
		*/
		default float m3(byte b)

		{
			System.out.println("inner interface "+b);
			return I.sc.nextFloat();
		}
	}
}
class Demo
{
	I obj=new I()
	{
		
		public String m1(int a)
		{
			System.out.println("outer interface method -"+a);
			return I.sc.next();
		}

	};
	I.I2 obj1=new I.I2()
	{
		public char m2(float f)	
		{
			System.out.println("inner interface method -"+f);
			return I.sc.next().charAt(0);
		}
		
	};
	I.I2.A obj2=new I.I2.A(I.sc.nextInt())
	{
		 byte m4(short s)
		{
			System.out.println("inner-inner class A method "+s);
			return I.sc.nextByte();
		}
	};
	I.I2.A.B obj3=obj2.new B()
	{
		 boolean m5(boolean b)
		{
			System.out.println("inner-inner class B method "+b);
			return I.sc.nextBoolean();
		}
	};

}
class Test
{	public static void main(String args[])
	{
	Demo d=new Demo();
	System.out.println(d.obj.m1(I.sc.nextInt()));
	System.out.println(d.obj1.m2(I.sc.nextFloat()));
	System.out.println(d.obj1.m3(I.sc.nextByte()));
	System.out.println(d.obj2.m4(I.sc.nextShort()));
	System.out.println(d.obj3.m5(I.sc.nextBoolean()));
	d.obj1.m6();
	}
}
