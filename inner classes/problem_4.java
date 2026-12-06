/*
4. create java application where we have one class, it contains one method with parameter and return type, inside this class, we have another class that is static, here also we have one method with parameter and return type then invoke these two methods under the main by providing dynamic inputs.(staticinner.java)
*/

import java.util.*;

class A
{	static Scanner sc=new Scanner(System.in);
	float m3(int c)
	{
		System.out.println("interface method 2");
		return I.sc.nextFloat();
	}	
	static class B
	{
		int m1(char c)
		{
		System.out.println("interface method 1");
		return sc.nextInt();
		}
	}
	public static void main(String args[])
	{
	A obj=new A();
	obj.m3(sc.nextInt());
	A.B obj1= new A.B();
	obj1.m1(sc.next().charAt(0));	
	}
}