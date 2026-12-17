class MultipleStudent{
	String name ;
	int roll_number;
	int marks;
}

class  MultipleObject
{
	public static void main(String[] args) 
	{
		MultipleStudent s1 = new MultipleStudent();
		
		System.out.println("---------------------------First Student data-------------------------");
		System.out.println();
		System.out.println();
		s1.name = "SHIVANI RAO";
		s1.roll_number = 101;
		s1.marks = 97;
		System.out.println("Student1 name is : " + s1.name);
		System.out.println("Student1 roll number is : " + s1.roll_number);
		System.out.println("Student1 marks is : " + s1.marks);
		System.out.println();
		System.out.println();
		
		MultipleStudent s2 = new MultipleStudent();
		System.out.println("---------------------------Second Student data-------------------------");
		System.out.println();
		System.out.println();
		s2.name = "MRITYUNJAY SINGH";
		s2.roll_number = 102;
		s2.marks = 98;
		System.out.println("Student2 name is : " + s2.name);
		System.out.println("Student2 roll number is : " + s2.roll_number);
		System.out.println("Student2 marks is : " + s2.marks);
		System.out.println();
		System.out.println();
		
		MultipleStudent s3 = new MultipleStudent();
		System.out.println("---------------------------Third Student data-------------------------");
		System.out.println();
		System.out.println();
		s3.name = "RADHA JI";
		s3.roll_number = 103;
		s3.marks = 99;
		System.out.println("Student3 name is : " + s3.name);
		System.out.println("Student3 roll number is : " + s3.roll_number);
		System.out.println("Student3 marks is : " + s3.marks);
		
	}
}
