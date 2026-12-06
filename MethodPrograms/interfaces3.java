import java.util.*;
interface I1
{
	void m1();	
}
class A implements I1
{
	public void m1()
	{
		System.out.println("class A-m1");
	}
	void m2()
	{
		System.out.println("m2");
	}	
}
class B implements I1
{
	public void m1()
	{
		System.out.println("class B -m1");
	}
	void m3()
	{
		System.out.println("m3");
	}	
}
class C implements I1
{
	public void m1()
	{
		System.out.println(" class c-m1");
	}
	void m4()
	{
		System.out.println("m4");
	}	
}
class Test
{
	void display(I1 obj)
	{	
		obj.m1();
		
		/*
		if(obj.getClass().getSimpleName().equals("A"))
		{
			A obj1=(A)obj;
			obj1.m2();	
		}
		if(obj.getClass().getSimpleName().equals("B"))
		{
			B obj1=(B)obj;
			obj1.m3();	
		}
		if(obj.getClass().getSimpleName().equals("C"))
		{
			C obj1=(C)obj;
			obj1.m4();	
		}
		*/
		
		
	}
}
class Main
{
	public static void main(String args[])
	{	
		Test t=new Test();
		//t.display(new A());
		t.display(new B());
		//t.display(new C());
		
	}
}	
