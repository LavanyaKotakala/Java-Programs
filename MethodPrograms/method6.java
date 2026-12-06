import java.util.Scanner;
class A
{	
	static Scanner sc=new Scanner(System.in);
	static A m1(float a)
	{
		System.out.println(a);
		return new A();
	}
	double m2(int a)
	{
		System.out.println(a);
		return sc.nextDouble();
	}
	public static void main(String[] args)
	{
		A obj=m1(sc.nextFloat());
		System.out.print(obj.m2(sc.nextInt()));
	}
}