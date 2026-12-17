class Rectangle{
	double length;
	double width;
	double calculateArea(double length, double width){
		double area = length * width;
		return area;
	}
	
	double calculatePerimeter(double length, double width){
		double perimeter = 2 * (length + width);
		return perimeter;
	}
}





class CalculateAreaPerimeter 
{
	public static void main(String[] args) 
	{
		Rectangle r1 = new Rectangle();
		double area = r1.calculateArea(10.0,5.0);
		double perimeter = r1.calculatePerimeter(10.0,5.0);
		System.out.println("Area of rectangle is : " + area);
		System.out.println("Perimeter of rectangle is : " + perimeter);
	}
}
