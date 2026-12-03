package state;

public class TestState {

	public static void main(String[] args) {
		Car car = new Car();
		
		//3 turnOff metode i 3 različita ispisa
		car.turnOff();
		car.turnOn();
		car.move();
		car.turnOff();
		car.goIdle();
		car.turnOff();

	}

}
