import java.util.*;
class Calculate
{
	
	static Scanner sc=new Scanner(System.in);
	int a=sc.nextInt();
	Calculate(int b)
	{	this(sc.nextInt(),sc.nextInt());
		System.out.println(b);
	}
	Calculate(int a,int b)
	{
		System.out.println(a+b);
	}
	void add(int a,int b)
	{
		System.out.println(a+b);
	}

}
class Add extends Calculate
{	int b=Calculate.sc.nextInt();
	Add()
	{
		super(Calculate.sc.nextInt());
		System.out.println("child class constructor");
	}
	void add(int a,int b)
	{	
		super.add(a,b);
		System.out.println(a+b+super.a+this.b);
	}
	void multiply()
	{
		this.add(Calculate.sc.nextInt(),Calculate.sc.nextInt());
	}

class Main{
public static void main(String args[])
{
	Add obj=new Add();
	obj.multiply();
	
}
}