/*
1. create java application where we have one class that contains one private variable and one method with parameter and return type, inside this class, we have two inner classes, which contain one method with parameter and return type individually, these methods have to access the private variable and then we need to invoke all these methods under main by providing dynamic inputs (innerclass.java)
*/
import java.util.*;
class A
{	static Scanner sc=new Scanner(System.in);
	private int pin=sc.nextInt();
	int m1(Boolean b)
	{
		System.out.println("A-class - "+pin);
		return A.sc.nextInt();	
	}
	class B
	{	
		int pin = 1234;
		B(int pin)
		{
			System.out.println("pin "+pin);
			System.out.println("pin "+this.pin);
			System.out.println("pin "+A.this.pin);

			A.this.pin=pin;
			System.out.println("pin "+pin);
		}
		char m2(int a)
		{	
			System.out.println("B class - "+pin);
			return A.sc.next().charAt(0);
		}
	}
	class C
	{
		float m3(char a)
		{
			System.out.println("C class - "+pin);
			return A.sc.nextFloat();	
		}
	}
	
	
}
class Test
{	public static void main(String... args)
	{
	A obj=new A();
	System.out.println("A class -m1 "+obj.m1(A.sc.nextBoolean()));
	A.B obj1=new A().new B(A.sc.nextInt());
	System.out.println("B class -m2 "+obj1.m2(A.sc.nextInt()));
	A.C obj2=obj.new C();
	System.out.println(obj2.m3(A.sc.next().charAt(1)));
	}
}