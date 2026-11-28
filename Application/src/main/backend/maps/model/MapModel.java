package main.backend.maps.model;

import java.util.List;

/**
 * Model of the map. Holds the stops, the trips and the train routes.
 */
public class MapModel {
	private List<Stop> stations;
	private List<Trip> lines;
	private List<TrainRoute> trainRoutes;
	
	/**
	 * Creates a map model.
	 * @param stations the stops of the map
	 * @param lines the trips of the map
	 * @param trainRoutes the train routes of the map
	 */
	public MapModel(List<Stop> stations, List<Trip> lines, List<TrainRoute> trainRoutes) {
		this.stations = stations;
		this.lines = lines;
		this.trainRoutes = trainRoutes;
	}
	
	/**
	 * Finds a stop by its name.
	 * @param stopName name of the stop
	 * @return the stop, null if there is no stop with that name
	 */
	public Stop getStopFromName(String stopName) {
		for (Stop stop : stations) {
			if (stop.getName().equals(stopName))
				return stop;
		}
		return null;
	}
	
	/**
	 * @return lines attribute of the object
	 */
	public List<Trip> getLines() {
		return lines;
	}
	
	/**
	 * Sets the lines attribute of the object
	 * @param lines
	 */
	public void setLines(List<Trip> lines) {
		this.lines = lines;
	}
	
	/**
	 * @return stations attribute of the object
	 */
	public List<Stop> getStations() {
		return stations;
	}
	
	/**
	 * Sets the stations attribute of the object
	 * @param stations
	 */
	public void setStations(List<Stop> stations) {
		this.stations = stations;
	}

	/**
	 * @return trainRoutes attribute of the object
	 */
	public List<TrainRoute> getTrainRoutes() {
		return trainRoutes;
	}

	/**
	 * Sets the trainRoutes attribute of the object
	 * @param trainRoutes
	 */
	public void setTrainRoutes(List<TrainRoute> trainRoutes) {
		this.trainRoutes = trainRoutes;
	}
}
