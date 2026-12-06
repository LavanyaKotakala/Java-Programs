import java.util.*;
class A
{	public static void main(String args[])
	
	{
	Scanner sc=new Scanner(System.in);
	int a=sc.nextInt();
	int b=sc.nextInt();
	System.out.println(a+b);
	try
	{
	System.out.println(a/b);
	}
	/*catch(ArithmeticException e)
	{
		System.out.println(e);
		System.out.println(e.toString());
		System.out.println(e.getMessage());
		e.printStackTrace();
	}
*/
	finally
	{
		System.out.println("this is finally block");
	}
	}
}