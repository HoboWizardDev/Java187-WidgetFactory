// CREATE DATE: 10/29/2026
// PURPOSE: Takes set values and calculates how much downtime and costs a "widget" consumes over a set period of time.
// AUTHOR: Hobo Wizard

package college.hobowizard.widgetfactory;

import java.util.Random;

public class MainClass {

	public static final String WIDGET_ID = "w2753";
	public static final double WIDGET_DOWNTIME_COST = 250.0f;
	public static final int WIDGET_PERIOD = 31;
	
	public static final int MIN_RANDOM = 0;
	public static final int MAX_RANDOM = 5;
	
	public static final int SHUTDOWN_DAYS = 2;
	
	// Sets a local variable called widgetA to a new WidetMaker class using the named constants from above
	// Calls all four methods within the main class using widgetA as the parameter
	public static void main(String[] args) {
		WidgetMaker widgetA = new WidgetMaker(WIDGET_ID, WIDGET_DOWNTIME_COST, WIDGET_PERIOD);
		setDowntime(widgetA);
		setShutdownDays(widgetA);
		displayDowntime(widgetA);
		displaySummary(widgetA);
	}
	
	
	// Accepts a WidgetMaker class
	// Loops through the downtime array of the given WidgetMaker
	// Sets each value of the downtime array to a random number between two named constants
	public static void setDowntime(WidgetMaker widget) {
		Random random = new Random();
		for (int i = 0; i < widget.getTotalDays(); i++) {
			int chance = random.nextInt(MIN_RANDOM, MAX_RANDOM);
			widget.setDowntimeForDay(i, chance);
		}
	}
	
	// Accepts a WidgetMaker class
	// Enters a whjle loop and does not exit until the number of set shutdowns is equal to a named constant
	// 		Sets a random number between zero and the total days the WidgetMaker is ran for
	//		Checks if that day in the WidgetMaker downtime array is greater than and equal to 0
	//		If so, adds 1 to the shutdown counter and sets that day to a 'shutdown'
	public static void setShutdownDays(WidgetMaker widget) {
		Random random = new Random();
		int shutdownsSet = 0;
		
		while (shutdownsSet < SHUTDOWN_DAYS) {
			int chance = random.nextInt(0, widget.getTotalDays());
			if (widget.getDowntimeForDay(chance) >= 0) {
				shutdownsSet++;
				widget.setShutdownDay(chance);
			}
		}
	}
	
	// Accepts a WidgetMaker class
	// Prints a title line for the daily report and a column header
	// Loops through the downtime array of the given WidgetMaker
	// If given day is greater than or equal to zero, print day index and downtime for given day
	// Else, print day index and "shutdown"
	public static void displayDowntime(WidgetMaker widget) {
		System.out.println("-== == DAILY REPORT == ==-");
		System.out.printf("%-8s%-12s\n", "Day #", "Downtime");
		for (int i = 0; i < widget.getTotalDays(); i++) {
			if (widget.getDowntimeForDay(i) >= 0) {
				System.out.printf("%5d%11d\n", i, widget.getDowntimeForDay(i));	
			}
			else {
				System.out.printf("%5d%11s\n", i, "shutdown");
			}
		}
	}
	
	// Accepts a WidgetMaker class
	// Prints a title line for the summary report
	// Prints WidgerMaker ID, WidgerMaker downtime array length, WidgerMaker average downtime, WidgerMaker total downtime-
	// WidgerMaker average downtime cost, WidgerMaker total downtime cost, WidgerMaker total shutdown days
	// Sets WidgerMaker.findMinDayIndex & WidgerMaker.findMaxDayIndex to two different local integers
	// Prints column heading
	// Prints min index, downtime for min index day, downtime cost for min index day
	// Prints max index, downtime for max index day, downtime cost for max index day
	public static void displaySummary(WidgetMaker widget) {
		System.out.println("");
		System.out.println("-== == SUMMARY REPORT == ==-");
		System.out.printf("%-30s%-10s\n", "Machine ID", widget.getID());
		System.out.printf("%-30s%-10d\n", "Total Days", widget.getTotalDays());
		System.out.printf("%-30s%-10.2f\n", "Average Downtime", widget.calculateAverageDowntime());
		System.out.printf("%-30s%-10d\n", "Total Downtime", widget.calculateTotalDowntime());
		System.out.printf("%-30s%-10.2f\n", "Average Downtime Cost ($)", widget.calculateAverageDowntimeCost());
		System.out.printf("%-30s%-10.2f\n", "Total Downtime Cost ($)", widget.calculateTotalDowntimeCost());
		System.out.printf("%-30s%-10d\n", "Total Shutdowns", widget.getTotalShutdownDays());
		
		int minIndex = widget.findMinDayIndex();
		int maxIndex = widget.findMaxDayIndex();
		
		System.out.println("");
		System.out.printf("%-20s%-5s%-12s%-10s\n", "", "Day", "Hours", "Cost");
		System.out.printf("%-20s%3d%7d%11.2f\n", "Minimum Downtime", minIndex, widget.getDowntimeForDay(minIndex), widget.getDowntimeCostForDay(minIndex));
		System.out.printf("%-20s%3d%7d%11.2f\n", "Maximum Downtime", maxIndex, widget.getDowntimeForDay(maxIndex), widget.getDowntimeCostForDay(maxIndex));
	}
}
