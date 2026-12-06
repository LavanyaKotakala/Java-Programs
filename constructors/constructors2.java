import java.util.*;
class A
{	static Scanner sc=new Scanner(System.in);
	int var=sc.nextInt();
	public static void main(String args[])
	{
		A obj=new A(sc.nextInt());
		System.out.println(obj.var);
		//A obj1=new A();  it throws error 
		//System.out.println(obj1.var);
		
	}	
	A(int a)
	{
		System.out.println(a);
	}
	
}
