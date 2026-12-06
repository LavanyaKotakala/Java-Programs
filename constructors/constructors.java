import java.util.Scanner;
class A
{	
	int a;
	A()
	{
		System.out.println("non parameterised constructor");
		
	}
	A(int value)
	{	a=value;
		System.out.println(a);
	}
	A(char c)
	{
		System.out.println(c);
	}
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		A a1=new A();
		A a2=new A(sc.nextInt());
		A a3=new A(sc.next().charAt(0));
		System.out.println(a3.a);
		
	}
}