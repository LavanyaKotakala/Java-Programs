import java.util.*;
class A
{	static int m1(int a,int b)
	{
		return (a+b);
	}
	int m2(int a)
	{	if(((a&1)==0))
			return a*2;
		else
			return 0;
	}
	public static void main(String args[])
	{	A obj=new A();
		Scanner sc=new Scanner(System.in);
		int c=m1(sc.nextInt(),sc.nextInt());
		System.out.println(c);
		System.out.println(obj.m2(c));
	}
}