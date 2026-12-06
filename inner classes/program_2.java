/*
2. create a java application where we have one class that contains one method with parameter and return type, inside this method we have one inner class which contains two methods with parameters and return types then invoke all these methods by providing Dynamic inputs. (localinner.java)
*/

import java.util.*;
class A
{	static Scanner sc=new Scanner(System.in);
	private int pin=sc.nextInt();
	int m1(Boolean b)
	{
		System.out.println("A-class - "+pin);
		class B
		{		B(int pin1)
				{
					pin=pin1;
					System.out.println("pin "+pin);
				}
				char m2(int a)
				{	
					System.out.println("B class - "+pin);
					return sc.next().charAt(0);
				}
		}
		B obj1=new B(sc.nextInt());
		System.out.println(obj1.m2(sc.nextInt()));
		return A.sc.nextInt();	
		
	
	} 
	public static void main(String args[])
	{
	System.out.println(new A().m1(sc.nextBoolean()));
	}
	
}