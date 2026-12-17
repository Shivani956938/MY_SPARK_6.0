class StudentProfile 
{
	public static void main(String[] args) 
	{
		String stu_name = "SHIVANI RAO";
		long roll_number = 2307510100097L;
		String college_name = "KIPM College Gida - Gorakhpur";
		String course_name = "SPARK 6.0";
		String passStatus;
		int semester = 7;
		int Java_Marks = 23;
		int Database_Marks = 12;
		int WebTechnology_Marks = 9;
		int Total_Marks = Java_Marks + Database_Marks + WebTechnology_Marks;
		double percentage = Total_Marks / 3.0;
		
		System.out.println("Student name is :  " + stu_name);
		System.out.println("Student roll number is :  " + roll_number);
		System.out.println("Student college name is :  " + college_name);
		System.out.println("Student course name is :  " + course_name);
		System.out.println("Student semester is :  " + semester);
		System.out.println("Student Java_Marks is :  " + Java_Marks);
		System.out.println("Student Database_Marks is :  " +  Database_Marks);
		System.out.println("Student WebTechnology_Marks is :  " +  WebTechnology_Marks);
		System.out.println("Student Total mark is :  "+ Total_Marks);
		System.out.println("Student percentage is :  " + percentage);
		
		
		if(percentage >=90){
			System.out.println("Grade is A ");
		}
		else if(percentage  >=80 ){
			System.out.println("Grade is B ");
		}
		else if(percentage  >=60 ){
			System.out.println("Grade is C ");
		}
		else{
			System.out.println("Fail");
		}
		
		if(Java_Marks>40 && Database_Marks>40 && WebTechnology_Marks>40){
			passStatus = "Pass";
		}
		else{
			passStatus ="Fail";
		}
		
		
		
		
		
	}
}
