import java.util.*;
class A
{	public static void main(String args[])
	
	{
	Scanner sc=new Scanner(System.in);
	int a[]={10,20,30,40,50,60,70};
	int n=sc.nextInt();
	try
	{
		System.out.println(a[n]);
	}
	catch(Exception e)
	{
		System.out.println(e);
	}
	}
}