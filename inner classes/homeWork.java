/*
create a java application where we have to create 1 interface with single abstract method and defined methods with different parameters and return types then provide the functionalities for this interface in 3 different ways 
1,by using normal concrete class
2,by using anonymous inner class
3,by using array tokens(lambda expression)
*/
import java.util.*;
interface I
{	static Scanner sc=new Scanner(System.in);
	default int m1(char c)
	{
		System.out.println("interface method 1");
		return sc.nextInt();
	}
	static  float m2(int c)
	{
		System.out.println("interface method 2");
		return sc.nextFloat();
	}
	String m3(float f);
}
class A implements I
{
	public String m3(float f)
	{
		System.out.println("over-ridden method by concrete class");
		return I.sc.next();
	}
	I obj=new I()
	{
		public String m3(float f)
		{
			System.out.println("over-ridden method by ananomous class");
			return I.sc.next(); 
		}

	};
	I obj2=(float c)->
	{
			System.out.println("over-ridden method by ananomous class");
			return I.sc.next();
	};
	public static void main(String args[])
	{
		A a=new A();
		System.out.println(a.m3(I.sc.nextFloat()));
		I obj1=a;
		System.out.println(obj1.m1(I.sc.next().charAt(0)));
		System.out.println(I.m2(I.sc.nextInt()));
		//System.out.println(obj.m3(I.sc.nextInt()));
		
	}	
}
