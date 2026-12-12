package college.hobowizard.widgetfactory;

public class WidgetMaker {
	private String id;
	private double downtimeCost;
	private int[] downtime;
	
	// The base constructor of this Class
	// Accepts a String for ID, double for hourly downtime cost, and an integer for downtime length
	// Sets id to ID, downtimeCost to cost, and downtime.length to period
	public WidgetMaker(String id, double cost, int period) {
		this.id = id;
		this.downtimeCost = cost;
		this.downtime = new int[period];
	}
	
	// Returns ID of this widget
	public String getID() {
		return id;
	}
	
	// Returns length of downtime array
	public int getTotalDays() {
		return downtime.length;
	}
	
	// Accepts an integer as a parameter to be the index of downtime array, and a second integer as hours of downtime
	// Sets the hours of downtime for a given day to the given hours of downtime
	public void setDowntimeForDay(int day, int hours) {
		downtime[day] = hours;
	}
	
	// Accepts an integer as a parameter to be the index of downtime array
	// Returns the hours of downtime for a given day
	public int getDowntimeForDay(int day) {
		return downtime[day];
	}
	
	// Accepts an integer as a parameter to be the index of downtime array
	// Sets the hours of downtime for a given day to -1
	public void setShutdownDay(int day) {
		downtime[day] = -1;
	}
	
	// Loops through the downtime array and counts the number of values that are less than zero
	// Returns tally of negative downtime values
	public int getTotalShutdownDays() {
		int totalShutdowns = 0;
		for (int i = 0; i < downtime.length; i++) {
			if (getDowntimeForDay(i) < 0) {
				totalShutdowns++;
			}
		}
		return totalShutdowns;
	}
	
	// Accepts an integer as a parameter to be the index of downtime array
	// Returns downtime[index] multiplied by the hourly downtime cost
	public double getDowntimeCostForDay(int day) {
		return downtime[day] * downtimeCost;
	}
	
	// Returns the total downtime cost divided by the total days the widget is run
	// Sets getTotalDays() to a local variable.
	// If this step is not taken, an int will be returned instead of a double
	public double calculateAverageDowntimeCost() {
		double totalDays = getTotalDays();
		return calculateTotalDowntimeCost() / totalDays;
	}
	
	// Returns the total downtime divided by the total days the widget is run
	// Sets getTotalDays() to a local variable.
	// If this step is not taken, an int will be returned instead of a double
    public double calculateAverageDowntime() {
		double totalDays = getTotalDays();
		return calculateTotalDowntime() / totalDays;
	}
	
    // Loops through the downtime array and returns to total of all values added together, excluding values less than zero
	public int calculateTotalDowntime() {
		int totalDowntime = 0;
		for (int i = 0; i < downtime.length; i++) {
			if (getDowntimeForDay(i) >= 0) {
				totalDowntime += downtime[i];	
			}
		}
		return totalDowntime;
	}
	
	// Returns the total downtime multiplied by the hourly downtime cost
	public double calculateTotalDowntimeCost() {
		return calculateTotalDowntime() * downtimeCost;
	}
	
	// Loops through the downtime array and returns the index associated with the LOWEST value
	public int findMinDayIndex() {
		int minIndex = 0;
		for (int i = 0; i < downtime.length; i++) {
			if (downtime[i] <= downtime[minIndex]) {
				minIndex = i;
			}
		}
		return minIndex;
	}
	
	// Loops through the downtime array and returns the index associated with the HIGHEST value
	public int findMaxDayIndex() {
		int minIndex = 0;
		for (int i = 0; i < downtime.length; i++) {
			if (downtime[i] >= downtime[minIndex]) {
				minIndex = i;
			}
		}
		return minIndex;
	}
}
