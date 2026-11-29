package main.backend.maps.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * The time a trip arrives at and departs from a stop.
 * The times are in seconds from the start of the day the trip started on, so they can be longer than a day.
 */
public class StopTime {
	private Stop stop;
	private Trip trip;
	private int arrivalTime;
	private int departureTime;
	private int sequenceId;
	
	/**
	 * Parses a time in hh:mm:ss format.
	 * @param s the text to parse
	 * @return the time in seconds
	 */
	public static int parseTime(String s) {
		String[] split = s.split(":");
		int hour = Integer.parseInt(split[0]);
		int minute = Integer.parseInt(split[1]);
		int second = Integer.parseInt(split[2]);
		return 3600*hour + 60*minute + second;
	}
	
	/**
	 * Creates a stop time.
	 * @param stop the stop
	 * @param trip the trip that stops there
	 * @param arrivalTime time of the arrival in seconds
	 * @param departureTime time of the departure in seconds
	 * @param sequenceID the order of the stop in the trip
	 */
	public StopTime(Stop stop, Trip trip, int arrivalTime, int departureTime, int sequenceID) {
		this.arrivalTime = arrivalTime;
		this.departureTime = departureTime;
		this.setStop(stop);
		this.setTrip(trip);
		this.setSequence_id(sequenceID);
	}
	
	/**
	 * Calculates the date and time of the arrival.
	 * @param baseDay the day of the arrival
	 * @return the date and time of the arrival, null if the service does not run on the day the trip started
	 */
	public LocalDateTime calculateArrivalTime(LocalDate baseDay) {
		int days = (int)((int)(arrivalTime / 3600) / 24);
		int hours = (int)(arrivalTime / 3600) % 24;
		int minutes = (int)(arrivalTime % 3600) / 60;
		int seconds = arrivalTime % 60;
		
		LocalDate dayCorrectedTime = baseDay.minusDays(days);
		
		Service service = trip.getService();
		if (!service.isDayOfWeek(dayCorrectedTime.getDayOfWeek()) || service.getStartDate().isAfter(baseDay) || service.getEndDate().isBefore(baseDay)) {
			return null;
		}
		
		LocalDateTime finalTime = LocalDateTime.of(dayCorrectedTime, LocalTime.of(0, 0, 0, 0));
		finalTime = finalTime.plusDays(days);
		finalTime = finalTime.plusHours(hours);
		finalTime = finalTime.plusMinutes(minutes);
		finalTime = finalTime.plusSeconds(seconds);
		
		return finalTime;
	}
	
	/**
	 * Calculates the date and time of the departure.
	 * @param baseDay the day of the departure
	 * @return the date and time of the departure, 
	 * null if the service does not run on the day the trip started or it is not valid on the given day
	 */
	public LocalDateTime calculateDepartureTime(LocalDate baseDay) {
		int days = (int)((int)(departureTime / 3600) / 24);
		int hours = (int)(departureTime / 3600) % 24;
		int minutes = (int)(departureTime % 3600) / 60;
		int seconds = departureTime % 60;
		
		LocalDate dayCorrectedTime = baseDay.minusDays(days);
		
		Service service = trip.getService();
		if (!service.isDayOfWeek(dayCorrectedTime.getDayOfWeek()) || service.getStartDate().isAfter(baseDay) || service.getEndDate().isBefore(baseDay)) {
			return null;
		}
		
		LocalDateTime finalTime = LocalDateTime.of(dayCorrectedTime, LocalTime.of(0, 0, 0, 0));
		finalTime = finalTime.plusDays(days);
		finalTime = finalTime.plusHours(hours);
		finalTime = finalTime.plusMinutes(minutes);
		finalTime = finalTime.plusSeconds(seconds);
		
		return finalTime;
	}
	
	/**
	 * @return stop attribute of the object
	 */
	public Stop getStop() {
		return stop;
	}

	/**
	 * Sets the stop attribute of the object
	 * @param stop
	 */
	public void setStop(Stop stop) {
		this.stop = stop;
	}

	/**
	 * @return trip attribute of the object
	 */
	public Trip getTrip() {
		return trip;
	}

	/**
	 * Sets the trip attribute of the object
	 * @param trip
	 */
	public void setTrip(Trip trip) {
		this.trip = trip;
	}

	/**
	 * @return sequenceId attribute of the object
	 */
	public int getSequence_id() {
		return sequenceId;
	}

	/**
	 * Sets the sequenceId attribute of the object
	 * @param sequence_id
	 */
	public void setSequence_id(int sequence_id) {
		this.sequenceId = sequence_id;
	}

	/**
	 * @return arrivalTime attribute of the object
	 */
	public int getArrivalTime() {
		return arrivalTime;
	}

	/**
	 * Sets the arrivalTime attribute of the object
	 * @param arrivalTime
	 */
	public void setArrivalTime(int arrivalTime) {
		this.arrivalTime = arrivalTime;
	}

	/**
	 * @return departureTime attribute of the object
	 */
	public int getDepartureTime() {
		return departureTime;
	}

	/**
	 * Sets the departureTime attribute of the object
	 * @param departureTime
	 */
	public void setDepartureTime(int departureTime) {
		this.departureTime = departureTime;
	}
}
