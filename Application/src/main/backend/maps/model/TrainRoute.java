package main.backend.maps.model;

import java.awt.Color;
import java.util.List;

/**
 * A train route, that holds the trips that run on it.
 */
public class TrainRoute {
	private String name;
	private int type;
	private Color color;
	
	private List<Trip> trips;
	
	/**
	 * Creates a train route.
	 * @param name name of the route
	 * @param type type of the route
	 * @param color color of the route
	 * @param trips the trips of the route
	 */
	public TrainRoute(String name, int type, Color color, List<Trip> trips) {
		this.setName(name);
		this.setType(type);
		this.setColor(color);
		this.setTrips(trips);
	}

	/**
	 * @return name attribute of the object
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the name attribute of the object
	 * @param name
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return type attribute of the object
	 */
	public int getType() {
		return type;
	}

	/**
	 * Sets the type attribute of the object
	 * @param type
	 */
	public void setType(int type) {
		this.type = type;
	}

	/**
	 * @return color attribute of the object
	 */
	public Color getColor() {
		return color;
	}

	/**
	 * Sets the color attribute of the object
	 * @param color
	 */
	public void setColor(Color color) {
		this.color = color;
	}

	/**
	 * @return trips attribute of the object
	 */
	public List<Trip> getTrips() {
		return trips;
	}

	/**
	 * Sets the trips attribute of the object
	 * @param trips
	 */
	public void setTrips(List<Trip> trips) {
		this.trips = trips;
	}
}
