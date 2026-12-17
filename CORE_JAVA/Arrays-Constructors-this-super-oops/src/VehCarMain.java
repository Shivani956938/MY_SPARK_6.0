class Vehicle{
    String brand;
    String speed;
    Vehicle(String brand, String speed){
        this.brand = brand;
        this.speed = speed;
    }
    public void showVehicleDetails(){
        System.out.println("Brand : " + brand);
        System.out.println("Speed : " + speed);
        System.out.println("Speed : " + this.speed);
    }
}

class Car extends Vehicle{
    String fuelType;
    Car(String brand, String speed, String fuelType){
        super(brand,speed);
        this.fuelType = fuelType;
    }
    public void showCarDetails(){
        System.out.println("Fueltype : " + fuelType);
    }

}

public class VehCarMain {
    public static void main(String[] args) {
        Car c1 = new Car("Toyota", "180 km/h", "Petrol");
        c1.showVehicleDetails();
        c1.showCarDetails();

        Car c2 = new Car("Mahindra", "130 km/h", "Diesel");
        c2.showVehicleDetails();
        c2.showCarDetails();
    }
}
