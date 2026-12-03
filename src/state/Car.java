package state;

public class Car implements CarBehavior {
	private TurnedOnState turnedOnState;
	private TurnedOffState turnedOffState;
	private IdleState idleState;
	private MovingState movingState;
	
	private CarBehavior currentState;
	
	public Car() {
		turnedOnState = new TurnedOnState(this);
		turnedOffState = new TurnedOffState(this);
		idleState = new IdleState(this);
		movingState = new MovingState(this);
		
		currentState = turnedOffState;
	}

	@Override
	public void turnOn() {
		currentState.turnOn();
	}

	@Override
	public void turnOff() {
		currentState.turnOff();
	}

	@Override
	public void goIdle() {
		currentState.goIdle();
	}

	@Override
	public void move() {
		currentState.move();
	}

	public TurnedOnState getTurnedOnState() {
		return turnedOnState;
	}

	public TurnedOffState getTurnedOffState() {
		return turnedOffState;
	}

	public IdleState getIdleState() {
		return idleState;
	}

	public MovingState getMovingState() {
		return movingState;
	}

	public void setCurrentState(CarBehavior currentState) {
		this.currentState = currentState;
	}
	
	
	
	
	/*private State state;
	
	public void turnOn() {
		if(state.instanceOf(turnedOnState)) {
			System.out.println("Car is already turned on...");
		} else if (state.instanceOf(turnedOffState)) {
			state = turnedOnState;
			System.out.println("Car is now turned on.");
		} else if(state.instanceOf(idleState)) {
			System.out.println("Car is already turned on...");
		} else if(state.instanceOf(movingState)) {
			System.out.println("Car is already turned on...");
		}
	}
	
	public void turnOff() {
		if...
	}*/

}
