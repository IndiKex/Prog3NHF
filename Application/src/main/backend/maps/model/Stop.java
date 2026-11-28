package main.backend.maps.model;

import java.util.List;

/**
 * A stop of the map, where trains stop.
 */
public class Stop {
	private String name;
	private Coord coord;
	
	private List<StopTime> stopTimes;
	
	/**
	 * Creates a stop.
	 * @param name name of the stop
	 * @param coord position of the stop
	 * @param stopTimes the times trips stop here
	 */
	public Stop(String name, Coord coord, List<StopTime> stopTimes) {
		this.name = name;
		this.coord = coord;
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
	 * Sets the coord attribute of the object
	 * @param coord
	 */
	public void setCoord(Coord coord) {
		this.coord = coord;
	}
	
	/**
	 * @return coord attribute of the object
	 */
	public Coord getCoord() {
		return coord;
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
	 * @return the stop as a string
	 */
	public String toString() {
		String res = "Stop: name=" + name + ", coord=" + coord;
		return res;
	}
}
