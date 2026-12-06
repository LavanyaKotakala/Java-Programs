/* create a java application where we have one class, it contains one method with parameter and return type, inside this class we have another class it contains one more method with parameter and return type, inside this method we have two inner classes with respect to individual methods with parameters and return types. then invoke all these methods under the main method by providing dynamic inputs (jujubi.java)
*/

import java.util.*;
class A
{	static Scanner sc=new Scanner(System.in);
	int m1(Boolean b)
	{
		System.out.println("outer class A");
		return A.sc.nextInt();	
	}
	class D
	{
		int m4(Boolean b)
		{
			System.out.println("inner class D");
			
			class B
			{	
				
				char m2(int a)
				{	
					System.out.println("B class - "+pin);
					return sc.next().charAt(0);
				}
			}
			class C
			{
				float m3(char a)
				{
					System.out.println("C class - "+pin);
					return sc.nextFloat();	
				}
			}
			return sc.nextInt();	
		}
	}
	public static void main(String args[])
	{
		A obj=new A();
		System.out.println(obj.m1(sc.nextInt()));
		A.D obj2=obj.new D();
		System.out.println(obj2.m4(sc.nextInt()));
	}
	
	
}
