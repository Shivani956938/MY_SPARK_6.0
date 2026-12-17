class Employee{
	int employeeId;
	String employeeName;
	double monthlySalary;
}



class EmployeeDetails 
{
	public static void main(String[] args) 
	{
		Employee e = new Employee();
		e.employeeId = 101;
		e.employeeName = "Hariya";
		e.monthlySalary = 25000;
		double annualSalary = e.monthlySalary * 12;
		System.out.println("Employee ID is : " + e.employeeId);
		System.out.println("Employee name is : " + e.employeeName);
		System.out.println("Employee Monthly salary is : " + e.monthlySalary);
		System.out.println("Employee Annual salary is : " + annualSalary);
	}
}
