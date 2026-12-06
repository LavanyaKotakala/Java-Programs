import java.util.*;
class A
{	static Scanner sc=new Scanner(System.in);
	class A1
	{	static int b;
		float m1(int a)
		{
			System.out.println(a);
			return sc.nextFloat();
		}
	}
	static class A2
	{
		double m2(char ch)
		{
			System.out.println(ch);
			return sc.nextDouble();
		}
	}
	short m3()
	{	
		class A3
		{
			int m4(String s)
			{
				System.out.println(s);
				return sc.nextInt();
			}
		}
		A3 obj=new A3();
		System.out.println(obj.m4(sc.next()));
		return sc.nextShort();
		
	}
}
class Test
{		
	public static void main(String args[])
	{	
		A obj=new A();
		A.A1 obj1=obj.new A1();
		System.out.println(obj1.m1(A.sc.nextInt()));
		A.A2 obj2=new A.A2();
		System.out.println(obj2.m2(A.sc.next().charAt(0)));
		System.out.println(obj.m3());
		
	}
		
}