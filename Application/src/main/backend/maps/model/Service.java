package main.backend.maps.model;

import java.time.DayOfWeek;
import java.time.LocalDate;

/**
 * A service of trips. Tells on which days of the week the trips run, and between which dates.
 */
public class Service {
	private boolean monday;
	private boolean tuesday;
	private boolean wednesday;
	private boolean thursday;
	private boolean friday;
	private boolean saturday;
	private boolean sunday;
	private LocalDate startDate;
	private LocalDate endDate;
	
	/**
	 * Checks if the service runs on a day of the week.
	 * @param dayOfWeek the day of the week
	 * @return true if the service runs on that day
	 */
	public boolean isDayOfWeek(DayOfWeek dayOfWeek) {
		switch (dayOfWeek) {
		case DayOfWeek.MONDAY: return monday;
		case DayOfWeek.TUESDAY: return tuesday;
		case DayOfWeek.WEDNESDAY: return wednesday;
		case DayOfWeek.THURSDAY: return thursday;
		case DayOfWeek.FRIDAY: return friday;
		case DayOfWeek.SATURDAY: return saturday;
		default: return sunday;
		}
	}
	
	/**
	 * Creates a service.
	 * @param monday if it runs on Mondays
	 * @param tuesday if it runs on Tuesdays
	 * @param wednesday if it runs on Wednesdays
	 * @param thursday if it runs on Thursdays
	 * @param friday if it runs on Fridays
	 * @param saturday if it runs on Saturdays
	 * @param sunday if it runs on Sundays
	 * @param startDate first day of the service
	 * @param endDate last day of the service
	 */
	public Service(boolean monday, boolean tuesday, boolean wednesday, boolean thursday, boolean friday, boolean saturday, boolean sunday, LocalDate startDate, LocalDate endDate) {
		this.monday = monday;
		this.tuesday = tuesday;
		this.wednesday = wednesday;
		this.thursday = thursday;
		this.friday = friday;
		this.saturday = saturday;
		this.sunday = sunday;
		this.startDate = startDate;
		this.endDate = endDate;
	}
	
	/**
	 * @return monday attribute of the object
	 */
	public boolean isMonday() {
		return monday;
	}
	/**
	 * Sets the monday attribute of the object
	 * @param monday
	 */
	public void setMonday(boolean monday) {
		this.monday = monday;
	}
	/**
	 * @return tuesday attribute of the object
	 */
	public boolean isTuesday() {
		return tuesday;
	}
	/**
	 * Sets the tuesday attribute of the object
	 * @param tuesday
	 */
	public void setTuesday(boolean tuesday) {
		this.tuesday = tuesday;
	}
	/**
	 * @return saturday attribute of the object
	 */
	public boolean isSaturday() {
		return saturday;
	}
	/**
	 * Sets the saturday attribute of the object
	 * @param saturday
	 */
	public void setSaturday(boolean saturday) {
		this.saturday = saturday;
	}
	/**
	 * @return thursday attribute of the object
	 */
	public boolean isThursday() {
		return thursday;
	}
	/**
	 * Sets the thursday attribute of the object
	 * @param thursday
	 */
	public void setThursday(boolean thursday) {
		this.thursday = thursday;
	}
	/**
	 * @return friday attribute of the object
	 */
	public boolean isFriday() {
		return friday;
	}
	/**
	 * Sets the friday attribute of the object
	 * @param friday
	 */
	public void setFriday(boolean friday) {
		this.friday = friday;
	}
	/**
	 * @return startDate attribute of the object
	 */
	public LocalDate getStartDate() {
		return startDate;
	}
	/**
	 * Sets the startDate attribute of the object
	 * @param startDate
	 */
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	/**
	 * @return endDate attribute of the object
	 */
	public LocalDate getEndDate() {
		return endDate;
	}
	/**
	 * Sets the endDate attribute of the object
	 * @param endDate
	 */
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	/**
	 * @return sunday attribute of the object
	 */
	public boolean isSunday() {
		return sunday;
	}

	/**
	 * Sets the sunday attribute of the object
	 * @param sunday
	 */
	public void setSunday(boolean sunday) {
		this.sunday = sunday;
	}

	/**
	 * @return wednesday attribute of the object
	 */
	public boolean isWednesday() {
		return wednesday;
	}

	/**
	 * Sets the wednesday attribute of the object
	 * @param wednesday
	 */
	public void setWednesday(boolean wednesday) {
		this.wednesday = wednesday;
	}
	
	
}
