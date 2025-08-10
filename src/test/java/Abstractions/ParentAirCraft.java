package Abstractions;

public abstract class ParentAirCraft {

	public void engine() {
		System.out.println("Follow the guidelines for engine");
	}
    
	public void SafetyGuidlines() {
		System.out.println("Follow safety guidelines");
	}

	public abstract void AirCraftColor();
}

