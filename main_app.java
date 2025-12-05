package bicycle_app;

import java.util.Scanner;
import java.io.PrintStream;

public class main_app {
	static PrintStream so = System.out;
	static Scanner usin = new Scanner(System.in);
	
	//Created a function to change gears
	public static int change_gear(int t_gear) {
		int n_gear;
		so.print("What gear do you want to change? "); n_gear = usin.nextInt();
		
		//Check if the gear is in a valid range
		while (true) {
			if(n_gear <= t_gear) {
				return n_gear;
			}
			else {
				so.print("Gear selection is outside the Cassette range\nPlease select a different gear: ");
				n_gear = usin.nextInt();
				continue;
			}
		}
	}
	
	//Check if Bike needs a tune up
	public static void tune_up_check(float tune_date) {
		if (tune_date > 6) {
			so.println("Bike needs a tune up");
		}
		else so.println("Bike is still good to go");
	}
	
	//Tracks how long ago the last tune up was
	public static float ride(float l_tune) {
		//Created variables
		int days = 0;
		//Collecting the number of days used per ride
		so.print("Enter total number of days Spent riding: "); days = usin.nextInt();
		return days/28;	
	}
	
	public static void main(String[] args) {
		//Creating Variables
		int cadence, gear, speed, gear_total, tune_date, selection;
		String owner, type;
		Bicycle Bike;
		
		//Retrieving the Bike information
		so.println("Enter Name, Bike Model, Total number of Gears, Prefered Gear, \nLast time it was Tuned, Average Speed, and Average Cadence.");
		so.print("Owner: "); owner = usin.next();
		so.print("Bike Model: "); type = usin.next();
		so.print("Total number of Gears: "); gear_total = usin.nextInt();
		so.print("Prefered Gear: "); gear = usin.nextInt();
		so.print("Last Tune in Months: "); tune_date = usin.nextInt();
		so.print("Average Speed: "); speed = usin.nextInt();
		so.print("Average Cadence: "); cadence = usin.nextInt();
		
		//Creating Bike Object
		Bicycle Bike1 = new Bicycle(cadence, speed, gear, tune_date, gear_total, type, owner);
		Bike = Bike1;
		
		//Created a tag to break the loop
		Whileloop1:
		while(true) {
			so.print("1. Change Gears\n2. Check if Bike needs a tune up\n3. Ride Bike\nChoice: "); selection = usin.nextInt();
			//Switch case to check options
			switch(selection) {
			case(1) : {Bike.gear = change_gear(gear_total);so.println("Gear Switched to " + Bike.gear);break;}
			case(2) : {tune_up_check(Bike.tune_up); break;}
			case(3) : {Bike.tune_up = ride(Bike.tune_up);break;}
			default : {so.print("Thank you for riding!"); break Whileloop1;} //If anything else is entered the loop breaks
			}
		}
	}
}
