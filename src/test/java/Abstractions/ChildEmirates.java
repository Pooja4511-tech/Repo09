package Abstractions;

public class ChildEmirates extends ParentAirCraft {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  ChildEmirates c = new ChildEmirates();
 // ParentAirCraft p = new ChildEmirates();
  //cannot instantiate abstarct classes
  //private is not allowed in abstract classes
  
  c.AirCraftColor();
  c.SafetyGuidlines();
  c.engine();
	}

	@Override
	public void AirCraftColor() {
		// TODO Auto-generated method stub
		System.out.println("Color should be blue");
	}

}
//in interfaces access mpdifier and variables must be public
//we use implement for abstract class

