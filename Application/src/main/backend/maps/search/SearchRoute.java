package main.backend.maps.search;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import main.backend.maps.model.Stop;

/**
 * A route found by a search. Holds the stops of the route and the trips that go through them.
 */
public class SearchRoute {
	private LocalDate startDate;
	private List<Stop> stops;
	private List<SearchTrip> searchTrips;
	
	/**
	 * Creates a search route.
	 * @param startDate the day the search started on
	 * @param stops the stops of the route
	 * @param searchTrips the trips of the route
	 */
	public SearchRoute(LocalDate startDate, List<Stop> stops, List<SearchTrip> searchTrips) {
		this.startDate = startDate;
		this.stops = stops;
		this.searchTrips = searchTrips;
	}
	
	/**
	 * Calculates the price of the route for one person. Every stop costs 100.
	 * @return price of the route
	 */
	public int calculatePrice() {
		return 100 * stops.size();
	}
	
	/**
	 * @return the first stop of the route
	 */
	public Stop getFirstStop() {
		return stops.get(0);
	}
	
	/**
	 * @return the last stop of the route
	 */
	public Stop getLastStop() {
		return stops.get(stops.size() - 1);
	}
	
	/**
	 * @return time of the departure from the first stop, null if the first trip does not run on the start date
	 */
	public LocalDateTime getFirstTime() {
		int firstStopID = searchTrips.get(0).getFirstStopID();
		return searchTrips.get(0).getTrip().getStopTimes().get(firstStopID).calculateDepartureTime(startDate);
	}
	
	/**
	 * @return time of the arrival at the last stop, the next day if it would be earlier than the departure
	 */
	public LocalDateTime getLastTime() {
		int lastStopID = searchTrips.getLast().getLastStopID();
		
		int firstStopID = searchTrips.get(0).getFirstStopID();
		LocalDateTime lastStopDate = searchTrips.getLast().getTrip().getStopTimes().get(lastStopID).calculateArrivalTime(startDate);
		LocalDateTime firstStopDate = searchTrips.get(0).getTrip().getStopTimes().get(firstStopID).calculateDepartureTime(startDate);
		
		if (firstStopDate.isAfter(lastStopDate)) {
			return lastStopDate.plusDays(1);
		} else {
			return lastStopDate;
		}
	}

	/**
	 * @return stops attribute of the object
	 */
	public List<Stop> getStops() {
		return stops;
	}

	/**
	 * Sets the stops attribute of the object
	 * @param stops
	 */
	public void setStops(List<Stop> stops) {
		this.stops = stops;
	}

	/**
	 * @return searchTrips attribute of the object
	 */
	public List<SearchTrip> getSearchTrips() {
		return searchTrips;
	}

	/**
	 * Sets the searchTrips attribute of the object
	 * @param searchTrips
	 */
	public void setSearchTrips(List<SearchTrip> searchTrips) {
		this.searchTrips = searchTrips;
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
}
