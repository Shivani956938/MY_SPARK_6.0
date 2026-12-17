class LargestAmongThree 
{
	public static void main(String[] args) 
	{
		int a= 5;
		int b= 10;
		int c = 15;
		if(a>b && a>c){
			System.out.println("a is greater");
		}
		if(b>a){
			if(b>c){
				System.out.println("b is greater");
			}
			else{
				System.out.println("b is smaller");
			}
		}
			
	}
}
