package Java_17_Features.Sealed_Classes;

public sealed class Vehicle permits Car, Bike {

	public void start() {
		System.out.println("Vehicle Started");
	}
}
