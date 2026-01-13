package helloworld;


abstract class Car{
	public abstract void drive();
	// declaring method, object cant be created
	// not compulsoury for abstract class to have abstract methods
	public abstract void fly();
	public void playMusic() {
		System.out.println("play music");
	}
}

abstract class Wagonr extends Car{
	public void drive() {
		System.out.println("driving"); // child class responsible for defining the method
      // child class must implement all abstract methods, to stop it, make it abstract
	}
}

class UpdatedWagonr extends Wagonr{ // Concrete Class - object can be created
	public void fly() {
		System.out.println("Flying");
	}
}

public class AbstractKeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//       Car car = new Car();
		// object of abstract class cant be created
	   Car car = new UpdatedWagonr();
       car.drive();
       car.playMusic();
       car.fly();
	}

}
