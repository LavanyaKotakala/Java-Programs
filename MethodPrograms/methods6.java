import java.util.*;
class A
{
	static Scanner sc=new Scanner(System.in);
	static A m1(int a)
	{		
		System.out.println(a);
		return new A();
	}
	char m2(String s)
	{	
		System.out.println(s);
		return sc.next().charAt(0);	
	}
	static int m3(char c)
	{	
		System.out.println(c);
		return sc.nextInt();
	}
	public static void main(String args[])
	{	
		System.out.println(m3(m1(sc.nextInt()).m2(sc.next())));
	}
}