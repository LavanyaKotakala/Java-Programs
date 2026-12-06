import java.util.Scanner;
class A
{	
	static Scanner sc=new Scanner(System.in);
	static int m1(A obj)
	{
		System.out.print(obj.m2(sc.nextInt()));
		return sc.nextInt();
	}
	double m2(int a)
	{
		System.out.println(a);
		return sc.nextDouble();
	}
	public static void main(String[] args)
	{
		A obj=new A();
		System.out.print(m1(obj));
	}
}
	
	
	
	