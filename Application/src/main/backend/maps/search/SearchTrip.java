package main.backend.maps.search;

import main.backend.maps.model.Trip;

/**
 * A part of a trip between two of its stops.
 */
public class SearchTrip {
	private Trip trip;
	private int firstStopID;
	private int lastStopID;
	
	/**
	 * Creates a search trip.
	 * @param trip the trip
	 * @param firstStop index of the first stop of the part in the stop times of the trip
	 * @param lastStop index of the last stop of the part in the stop times of the trip
	 */
	public SearchTrip(Trip trip, int firstStop, int lastStop) {
		this.trip = trip;
		this.firstStopID = firstStop;
		this.lastStopID = lastStop;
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
	 * @return firstStopID attribute of the object
	 */
	public int getFirstStopID() {
		return firstStopID;
	}

	/**
	 * Sets the firstStopID attribute of the object
	 * @param firstStop
	 */
	public void setFirstStopID(int firstStop) {
		this.firstStopID = firstStop;
	}

	/**
	 * @return lastStopID attribute of the object
	 */
	public int getLastStopID() {
		return lastStopID;
	}

	/**
	 * Sets the lastStopID attribute of the object
	 * @param lastStop
	 */
	public void setLastStopID(int lastStop) {
		this.lastStopID = lastStop;
	}
}
