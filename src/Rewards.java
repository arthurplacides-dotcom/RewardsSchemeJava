/*
* Rewards.java
* @author Arthur
* 11/3/2026
* Version 1.0
*/

//This is my instantiable class
public class Rewards {
	//declare variables

	//Airline variables
	private String loyaltyStatus;
	private int flightsPerYear;
	private String continent;
	//result variable
	private int milesEarned;

	//Employee variables
	private String position;
	private int yearsWorked;
	private String qualification;
	//result variable
	private double bonusDaysOff;

	//constructor - here I'm setting everything to default values
	public Rewards(){
		this.loyaltyStatus = "";
		this.flightsPerYear = 0;
		this.continent = "";
		this.milesEarned = 0;

		this.position = "";
		this.yearsWorked = 0;
		this.qualification = "";
    	this.bonusDaysOff = 0.0;
	}

	//compute
	//Airline Rewards compute method
	public void computeAirlineRewards(){


		if (loyaltyStatus.equalsIgnoreCase("E") && flightsPerYear <= 4 && continent.equalsIgnoreCase("E")) {
			milesEarned = 300;
		    }
		else if (loyaltyStatus.equalsIgnoreCase("E") && flightsPerYear >= 5 && continent.equalsIgnoreCase("E")) {
			milesEarned = 500;
			}
		else if (loyaltyStatus.equalsIgnoreCase("B") && flightsPerYear <= 4 && continent.equalsIgnoreCase("E")) {
			milesEarned = 1250;
			}
		else if (loyaltyStatus.equalsIgnoreCase("B") && flightsPerYear >= 5 && continent.equalsIgnoreCase("E")) {
			milesEarned = 1750;
			}
		else if (loyaltyStatus.equalsIgnoreCase("E") && flightsPerYear <= 4 && continent.equalsIgnoreCase("A")) {
			milesEarned = 600;
			}
		else if (loyaltyStatus.equalsIgnoreCase("E") && flightsPerYear >= 5 && continent.equalsIgnoreCase("A")) {
			milesEarned = 900;
			}
		    else if (loyaltyStatus.equalsIgnoreCase("B") && flightsPerYear <= 4 && continent.equalsIgnoreCase("A")) {
			milesEarned = 2400;
			}
		else if (loyaltyStatus.equalsIgnoreCase("B") && flightsPerYear >= 5 && continent.equalsIgnoreCase("A")) {
			milesEarned = 2900;
			}
		else {
			milesEarned = 0;
			}
	}
	//Employee Rewards compute method
	public void computeEmployeeRewards(){

		if (position.equalsIgnoreCase("M") && yearsWorked <= 6 && qualification.equalsIgnoreCase("8")) {
			bonusDaysOff = 2.5;
			}
		else if (position.equalsIgnoreCase("M") && yearsWorked > 6 && qualification.equalsIgnoreCase("8")) {
			bonusDaysOff = 3.0;
			}
		else if (position.equalsIgnoreCase("S") && yearsWorked <= 6	&& qualification.equalsIgnoreCase("8")) {
			bonusDaysOff = 5.0;
			}
		else if (position.equalsIgnoreCase("S") && yearsWorked > 6	&& qualification.equalsIgnoreCase("8")) {
			bonusDaysOff = 6.5;
			}
		else if (position.equalsIgnoreCase("M") && yearsWorked <= 6 && qualification.equalsIgnoreCase("9")) {
			bonusDaysOff = 3.0;
			}
		else if (position.equalsIgnoreCase("M") && yearsWorked > 6 && qualification.equalsIgnoreCase("9")) {
			bonusDaysOff = 4.5;
			}
		else if (position.equalsIgnoreCase("S") && yearsWorked <= 6 && qualification.equalsIgnoreCase("9")) {
			bonusDaysOff = 7.5;
			}
		else if (position.equalsIgnoreCase("S") && yearsWorked > 6 && qualification.equalsIgnoreCase("9")) {
			bonusDaysOff = 9.0;
			}
		else {
			bonusDaysOff = 0.0;
		    }
	}

	//Getters and Setters
	public void setLoyaltyStatus(String loyaltyStatus){
	    this.loyaltyStatus = loyaltyStatus;
	}

	public void setFlightsPerYear(int flightsPerYear){
	    this.flightsPerYear = flightsPerYear;
	}

	public void setContinent(String continent){
	    this.continent = continent;
	}

	public void setPosition(String position){
	    this.position = position;
	}

	public void setYearsWorked(int yearsWorked){
	    this.yearsWorked = yearsWorked;
	}

	public void setQualification(String qualification){
	    this.qualification = qualification;
	}

	public int getMilesEarned(){
    	return milesEarned;
	}

	public double getBonusDaysOff(){
		return bonusDaysOff;
	}
}//class