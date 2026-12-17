class GradeCalculator 
{
	public static void main(String[] args) 
	{
		int marks = 44;
		String grade;
		if( marks >= 90 ){
			grade ="A+";
			System.out.println("Grade is : " + grade);
		}
		else if( marks >= 75 ){
			grade = "A";
			System.out.println("Grade is : " + grade);
		}
		else if( marks >= 60 ){
			grade = "B";
			System.out.println("Grade is : " + grade);
		}
		else if(marks >= 40){
			grade = "C";
			System.out.println("Grade is : " + grade);
		}
		else{
			grade ="Fail";
			System.out.println("Grade is : " + grade);
		}
	}
}
