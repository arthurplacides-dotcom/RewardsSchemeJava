/*
* RewardsApp.java
* @author Arthur
* 11/3/2026
* Version 1.0
*/

//This is my main application class
import java.util.Scanner;
import javax.swing.JOptionPane;

public class RewardsApp {
	public static void main(String args []) {
		//Declare variables
		//variables of the menu/rep2
		int option;
		int numToCheck;
		int count = 0;

		//Airline variables
		String loyaltyStatus;
		int flightsPerYear;
		String continent;
		int miles;
		int totalMiles = 0;

		//Employee varibles
		String position;
		int yearsWorked;
		String qualification;
		double bonusDaysOff;
		double totalBonusDaysOff = 0.0;

		//Declare and create objects
		Scanner sc = new Scanner(System.in);
		Rewards myRewards = new Rewards();

		//Input

		//REP2 input at the beginning
		System.out.print("How many customers or employees do you want to check? ");
        numToCheck = sc.nextInt();

        for (count = 1; count <= numToCheck; count++) {
			option = 0;

		// This is to identify which customer/employee number the user is checking
		System.out.println("\nCustomer/Employee of number:" + count);

			while (option != 5) {
				System.out.println("\nApplication Menu - Rewards Scheme Application");
		        System.out.println("1 - Airline Rewards Scheme");
		        System.out.println("2 - Employee Rewards Scheme");
		        System.out.println("3 - Total Miles Earned");
		        System.out.println("4 - Total Employee Days Off");
		        System.out.println("5 - Exit application");
		        System.out.print("Enter your choice: ");

		        option = sc.nextInt();

		switch(option) {
			//Airline Rewards
			case 1:
				System.out.print("Enter loyalty status (E = Economy, B = Business): ");
				loyaltyStatus = sc.next();
					/*I added while loop here in order to no accept incorrect inputs from the user...
					* ...at first I tried IF condition, but the user would insert a invalid input, the message would display...
					*... but the application go to the next question.
					*/
					while (!(loyaltyStatus.equalsIgnoreCase("E") || loyaltyStatus.equalsIgnoreCase("B"))) {
						System.out.print("Invalid input. Please enter E or B: ");
						loyaltyStatus = sc.next();
					}//while case 1

				System.out.print("Enter number of flights per year: ");
				flightsPerYear = sc.nextInt();
					while (flightsPerYear < 0) {
						System.out.print("Flights cannot be negative. Enter a positive number please: ");
						flightsPerYear = sc.nextInt();
					}//if case 1


				System.out.print("Enter continent (E = Europe, A = Asia): ");
				continent = sc.next();
					/* validation using while, same code used in case 1.
					*
					*/
					while (!(continent.equalsIgnoreCase("E") || continent.equalsIgnoreCase("A"))) {
						System.out.print("Invalid input. Please enter E or A: ");
						continent = sc.next();
					}//while case 1
				myRewards.setLoyaltyStatus(loyaltyStatus);
				myRewards.setFlightsPerYear(flightsPerYear);
				myRewards.setContinent(continent);

				myRewards.computeAirlineRewards();

				miles = myRewards.getMilesEarned();

				totalMiles = totalMiles + miles;
				System.out.println("Miles earned: " + miles);

				break;
			//Employee Rewards
			case 2:
				System.out.print("Enter position (M = Manager, S = Software Developer): ");
				position = sc.next();
					/* Validation using while
					*
					*/
					while (!(position.equalsIgnoreCase("M") || position.equalsIgnoreCase("S"))) {
						System.out.print("Invalid input. Please enter M or S: ");
						position = sc.next();
					}//while case 2

				System.out.print("Enter years worked: ");
				yearsWorked = sc.nextInt();
					while (yearsWorked < 0) {
						System.out.print("Years worked cannot be negative. Enter a positive number please: ");
						yearsWorked = sc.nextInt();
					}//if case 2

				System.out.print("Enter qualification (8 = Level 8, 9 = Level 9): ");
				qualification = sc.next();
					while (!(qualification.equalsIgnoreCase("8") || qualification.equalsIgnoreCase("9"))) {
						System.out.print("Invalid input. Please enter 8 or 9: ");
						qualification = sc.next();
					}//while case 2

				myRewards.setPosition(position);
				myRewards.setYearsWorked(yearsWorked);
				myRewards.setQualification(qualification);

				myRewards.computeEmployeeRewards();

				bonusDaysOff = myRewards.getBonusDaysOff();

				totalBonusDaysOff = totalBonusDaysOff + bonusDaysOff;

				System.out.println("Bonus days off: " + bonusDaysOff);

				break;
			//  Total Miles Earned
			case 3:
				System.out.println("Total miles earned so far: " + totalMiles);

				break;
			//Total Bonus Days oFF
			case 4:
				System.out.println("Total Bonus Days Off so far: " +totalBonusDaysOff);

				break;
				//Exit OR next customer
			case 5:
				System.out.println("Exit application");

				break;

			default:
				System.out.println("Please insert a valid option.");
				}//Switch
		    }//while
	}//for

		JOptionPane.showMessageDialog(null, "Thank you for using the application :)");
	}//main
}//class