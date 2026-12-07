package p1.lab2.info6205;

//Attributes for MotorBoat class
public class MotorBoat {
	private double fueltank;
	private double amount;
	private double maxspeed;
	private double currspeed;
	private double efficiency;
	private double dist;
	
//Constructor
	public MotorBoat(double fueltank, double maxspeed,double efficiency) {
		// TODO Auto-generated constructor stub
		this.fueltank = fueltank;
		this.amount = amount;
		this.maxspeed = maxspeed;
		this.currspeed = currspeed;
		this.efficiency = efficiency;
		this.dist = dist;
	}

//Method to operate boat for certain time
//precondition: time should be non-negative,if boat does not have enough fuel, then boat operates for max time possible using fuel
//postcondition: fuel reduced by some amount. If boat goes out of fuel, it stops.
	public void operateForTime(double t) {
		// TODO Auto-generated method stub
		double fuelRequired = this.efficiency * Math.pow(this.currspeed, 2) * t;
		if(this.fueltank < fuelRequired) {
			t = this.fueltank/(this.efficiency * Math.pow(this.currspeed, 2));
		}
		this.dist += this.currspeed * t;
		double fuelUsed = this.efficiency * Math.pow(this.currspeed, 2) * t;
		this.fueltank -= fuelUsed;
	}

//Method to calculate remaining fuel
//precondition: N/A
//postcondition: Returns the fuel left in tank
	public double fuelRemaining() {
		// TODO Auto-generated method stub
		return this.fueltank;
	}

// Method to Calculate distance
//precondition: N/A
//postcondition: Returns the distance travelled by the boat.
	public double distance() {
		return this.dist;
		// TODO Auto-generated method stub
	}
	
//Method for refueling
//precondition: fuel should not be less than 0 i.e it should be non-negative.
//postcondition: fuel increased to specific amount, but not more than the tank capacity.
	public void refuelBoat(double fuel) {
		// TODO Auto-generated method stub
		if(fuel+this.amount > fueltank)
		{
			this.amount = this.fueltank;
		}
		this.amount += fuel;
	}

//Method for changing speed
//precondition: Speed should not be less than 0
//postcondition: Speed of boat updated to specified speed, unless specifies speed is more than maximum speed, after that speed updated to maximum speed.
	public void changeSpeed(double d) {
		// TODO Auto-generated method stub
		if(d > this.maxspeed)
		{
			d = this.maxspeed;
		}
		this.currspeed = d;
	}
}
