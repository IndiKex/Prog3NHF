package main.backend.maps.model;

import java.util.List;

/**
 * A single run of a train on a train route. Holds the service it belongs to and the times it stops at stops.
 */
public class Trip {
	private String name;
	private Service service;
	private TrainRoute trainRoute;
	private List<StopTime> stopTimes;
	
	/**
	 * Creates a trip.
	 * @param name name of the trip
	 * @param service the service the trip belongs to
	 * @param trainRoute the train route the trip runs on
	 * @param stopTimes the times the trip stops at stops
	 */
	public Trip(String name, Service service, TrainRoute trainRoute, List<StopTime> stopTimes) {
		this.name = name;
		this.service = service;
		this.trainRoute = trainRoute;
		this.stopTimes = stopTimes;
	}
	
	/**
	 * Sets the name attribute of the object
	 * @param name
	 */
	public void setName(String name) {
		this.name = name;
	}
	
	/**
	 * @return name attribute of the object
	 */
	public String getName() {
		return name;
	}
	
	/**
	 * Sets the stopTimes attribute of the object
	 * @param stopTimes
	 */
	public void setStopTimes(List<StopTime> stopTimes) {
		this.stopTimes = stopTimes;
	}
	
	/**
	 * @return stopTimes attribute of the object
	 */
	public List<StopTime> getStopTimes() {
		return stopTimes;
	}

	/**
	 * @return trainRoute attribute of the object
	 */
	public TrainRoute getTrainRoute() {
		return trainRoute;
	}

	/**
	 * Sets the trainRoute attribute of the object
	 * @param trainRoute
	 */
	public void setTrainRoute(TrainRoute trainRoute) {
		this.trainRoute = trainRoute;
	}

	/**
	 * @return service attribute of the object
	 */
	public Service getService() {
		return service;
	}

	/**
	 * Sets the service attribute of the object
	 * @param service
	 */
	public void setService(Service service) {
		this.service = service;
	}
}
