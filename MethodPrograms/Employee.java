import java.util.*;
class Employee
{
	private int emp_id;
	private String emp_name;
	private double emp_salary;
	Employee(int emp_id,String emp_name,double emp_salary)
	{
		this.emp_id=emp_id;
		this.emp_name=emp_name;
		this.emp_salary=emp_salary;
	}
	int getId()
	{
		return emp_id;
	}
	String getName()
	{
		return emp_name;
	}
	double getSalary()
	{
		return emp_salary;
	}
	
	
}
class Main
{	static void Display(Employee emp)
	{	
		System.out.println(emp.getId());
		System.out.println(emp.getName());
		System.out.println(emp.getSalary());
	}
	public static void main(String args[])
	{
	Scanner sc=new Scanner(System.in);
	Employee emp=new Employee(sc.nextInt(),sc.next(),sc.nextDouble());
	Display(emp);
	}
}

	