class Student1{
	String name;
	int rollNumber;
	String course;
	void displayDetails(){
		System.out.println("Name : " + name);
		System.out.println("Roll number : " + rollNumber);
		System.out.println("Course : " + course);
	}
}


class StudentMethod
{
	public static void main(String[] args) 
	{
		Student1 s = new Student1();
		s.name = "SHIVANI";
		s.rollNumber = 101;
		s.course = "Btech CSE";
		s.displayDetails();

	}
}
