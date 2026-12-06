import java.util.*;
class A
{	static Scanner sc=new Scanner(System.in);
	static int a=sc.nextInt();
	Boolean b=sc.nextBoolean();
	static float f=sc.nextFloat();
	 static void add()
	{ 
		System.out.println(" static method without return type and without parameters");
		System.out.println("addition ="+(a+10));
		
	}
	void add1()
	{ 	int c=sc.nextInt();
		System.out.println("Non-static method without return type and without
parameters");
		System.out.println("addition="+ (a+c));
	}
	static void add2(int c)
	{ 
		System.out.println(" static method without return type and with parameters");
		System.out.println("addition ="+(a+c));
		
	}
	 void add3(int c)
	{ 
		System.out.println(" non-static method without return type and with parameters");
		System.out.println("addition ="+(a+c));
		
	}
	int add4()
	{ 	int c=sc.nextInt();
		System.out.println(" non-static method with return type and without parameters");
		return (a+c);
		
	}
	static int add5()
	{ 	int c=sc.nextInt();
		System.out.println("static method with return type and without parameters");
		return (a+c);
		
	}



	public static void main(String[] args)
	{
		A obj=new A();
		add();
		obj.add1();
		add2(sc.nextInt());
		obj.add3(sc.nextInt());
		System.out.println(obj.add4());
		System.out.println(add5());
		System.out.println(a);
		
		
	}
	
	
}