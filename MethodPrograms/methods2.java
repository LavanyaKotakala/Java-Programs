import java.util.*;
class A
{	static Scanner sc=new Scanner(System.in);
	static int a=sc.nextInt();
	double d=sc.nextDouble();
	void m1()
	{
		String s=sc.next();
		m2();
		System.out.println(s);
	}
	static void m2()
	{
		System.out.println(static method m2);
		long l=sc.nextLong();
		System.out.println("l:"+l);
	}	
	public static void main(String[] args)
	{
		A obj=new A();
		obj.m1();
		System.out.println(obj.d);
		System.out.println(a);
	
	}

}