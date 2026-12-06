import java.util.*;
class A
{	public static void main(String args[])
	
	{
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		try
		{
			System.out.println(s.charAt(sc.nextInt()));
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	}
}