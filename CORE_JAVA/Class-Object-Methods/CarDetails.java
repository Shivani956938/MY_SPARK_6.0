class Car{
	String brand;
	String model;
	String color;
	double price;
}


class CarDetails 
{
	public static void main(String[] args) 
	{
		System.out.println("---------------------------First Car data-------------------------");
		System.out.println();
		System.out.println();
		Car c1 = new Car();
		c1.brand = "Toyota";
		c1.model = "Fortune";
		c1.color = "White";
		c1.price = 400000;
		System.out.println(c1.brand);
		System.out.println(c1.model);
		System.out.println(c1.color);
		System.out.println(c1.price);
		
		System.out.println("---------------------------Second Car data-------------------------");
		System.out.println();
		System.out.println();
		Car c2 = new Car();
		c2.brand = "Hyundai";
		c2.model = "Creta";
		c2.color = "Red";
		c2.price = 500000;
		System.out.println(c2.brand);
		System.out.println(c2.model);
		System.out.println(c2.color);
		System.out.println(c2.price);
	}
}
