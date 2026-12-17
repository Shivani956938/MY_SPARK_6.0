class CalculatorUsingSwitch 
{
	public static void main(String[] args) 
	{
		int a = 20;
		int b = 5;
		char operator = '+';
		
		switch(operator){
			case '+' : System.out.println("a+b : "+ (a+b));
			break;
			case '-' : System.out.println("a-b : " + (a-b));
			break;
			case '*' : System.out.println("a*b : " + (a*b));
			break;
			case '/' : System.out.println("a/b : " + (a/b));
			break;
			case '%' : System.out.println("a%b : " + (a%b));
			break;
			default : System.out.println("Invalid input");
			
		}
			
	}
}
