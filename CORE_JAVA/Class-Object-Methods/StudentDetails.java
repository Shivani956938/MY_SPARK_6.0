class Student{
	String name;
	int rollNumber;
	int age;
	int marks;
}

class StudentDetails
{
	public static void main(String[] args) 
	{
		Student s = new Student();
		s.name = "Shivani Rao";
		s.rollNumber = 101;
		s.age = 22;
		s.marks = 97;
		System.out.println("Student name is : " + s.name);
		System.out.println("Student roll number is : " + s.rollNumber);
		System.out.println("Student age is : " + s.age);
		System.out.println("Student marks is : " + s.marks);
		
	}
}
