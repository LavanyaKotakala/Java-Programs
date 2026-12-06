import java.util.Scanner;
class A
{	static Scanner sc=new Scanner(System.in);
	static void display(int a)
	{
		System.out.println("value of a is:"+a);
	}
	float displayFloat()
	{	System.out.println("the float value is: 10.0");
		return sc.nextFloat();
	}
	static void display1()
	{	int c=sc.nextInt();
		System.out.println("value of c is "+c);
	}
	int remainder(int a,int b)
	{	int c=a%b;
		return c;
	}
	public static void main(String[] args)
	{	A obj=new A(); 
		display(sc.nextInt());
		System.out.println(obj.displayFloat());
		display1();
		System.out.println(obj.remainder(sc.nextInt(),sc.nextInt()));
			
	}
}