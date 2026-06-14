package Java_17_Features.Sealed_Classes;

public class MainMethod {

	public static void main(String[] args) {

		Car car = new Car();
		car.start();
		car.carInfo();

		Bike bike = new Bike();
		bike.start();
		bike.bikeInfo();

	}
}
