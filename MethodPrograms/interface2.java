import java.util.*;
interface I1
{
	default int m1()
	{
		System.out.println("m1");
		return B.sc.nextInt();
	}
	String m2(int n);
}
interface I2
{
	default boolean  m3()
	{
		System.out.println("m3");
		return B.sc.nextBoolean();
	}
	float m4(String n);
}
abstract class A 
{	A(int n)
	{	
		System.out.println(" class A "+n);
	}
	abstract char m5(float f);
	int m6()
	{
		System.out.println("m6 ");
		return B.sc.nextInt();
	}
}
class B extends A implements I1,I2 
{		
	static Scanner sc=new Scanner(System.in);
	B(int n)
	{
		super(n);
	}
	public String m2(int n)
	{
		System.out.println(n);
		return sc.next();
	}	
	public float m4(String s)
	{
		System.out.println(s);
		return sc.nextFloat();
	}
	public char m5(float f)
	{
		System.out.println(f);
		return sc.next().charAt(0);
	}
	public static void main(String args[])
	{	
		B b=new B(sc.nextInt());
		I1 i1=b;
		I2 i2=b;
		System.out.println(i1.m1());
		System.out.println(b.m2(sc.nextInt()));
		System.out.println(i2.m3());
		System.out.println(b.m4(sc.next()));
		System.out.println(b.m5(sc.nextFloat()));
		System.out.println(b.m6());
		
		
	}
	
}


