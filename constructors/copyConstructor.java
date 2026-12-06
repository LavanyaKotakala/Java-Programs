import java.util.*;
class A
{	
	int var;
	public static void main(String args[])
	{	Scanner sc=new Scanner(System.in);
		A obj=new A(sc.nextInt());
		System.out.println(obj.var);
		A obj1=new A(obj);
		System.out.println(obj1.var);

		
	}	
	A(int a)
	{
		var=a;
	}
	A(A obj)
	{
		var=obj.var;
	}
	
}