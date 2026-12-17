class Calculator{
	int add(int a, int b){
		int sum = a+b;
		return sum;
	}
	
	int subtract(int a, int b){
		int sub = a-b;
		return sub;
	}
	
	int multiply(int a, int b){
		int mult = a*b;
		return mult;
	}
	
	double divide(double a, double b){
		double div = a/b;
		return div;
	}
}





class  CalculatorUsingMethod
{
	public static void main(String[] args) 
	{
		
		Calculator c1 = new Calculator();
		int addition = c1.add(10,5);
		int subtraction = c1.subtract(10,5);
		int multiplication = c1.multiply(10,5);
		double division = c1.divide(10,5);
		System.out.println("Additon is : " + addition);
		System.out.println("Subtraction is : " + subtraction);
		System.out.println("Multiplication is : " + multiplication);
		System.out.println("Division is : " + division);
			
	}
}
