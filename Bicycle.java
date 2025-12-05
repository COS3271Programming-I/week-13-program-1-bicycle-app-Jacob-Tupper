package bicycle_app;
public class Bicycle {        
    // the Bicycle class has six fields
    public int cadence, gear, speed, total_g;
    public float tune_up;
    public String owner, model;
    // the Bicycle class has one constructor
    public Bicycle(int averageCadence, int averageSpeed, int preferedGear, int tuneup, int tg, String model, String Owner) {
        this.gear = preferedGear;
        this.cadence = averageCadence;
        this.speed = averageSpeed;
        this.tune_up = tuneup;
        this.total_g = tg;
        this.model = model;
        this.owner = Owner;
    }
    public Bicycle(String model, String Owner) {
    	this.model = model;
    	this.owner = Owner;
    }
    // the Bicycle class has a method to print information
    public String getInfo (){
    	String message;
    	message = this.owner + " owns this " + this.model + " bicycle. The last tune up was " + tune_up + " months ago.";
    	message += "\nTotal gears " + this.total_g + "\nThe Prefered gear "+ this.gear;
    	message += " and average speed is " + this.speed + " MPH.\nThe average cadence is " + this.cadence + " RPM.";
    	return message;
    }
}
