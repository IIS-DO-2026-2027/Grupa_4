package facade;

public class Car {
	private int remoteCode = 1234;
	private String carKey = "key123";
	private boolean isRaining = true;
	private boolean radio = false;
	
	public int getRemoteCode() {
		return remoteCode;
	}
	
	public String getCarKey() {
		return carKey;
	}
	
	public boolean isRaining() {
		return isRaining;
	}
	
	public boolean isRadio() {
		return radio;
	}

}
