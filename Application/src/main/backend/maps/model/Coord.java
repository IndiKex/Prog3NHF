package main.backend.maps.model;

/**
 * A coordinate on the map.
 */
public class Coord {
	private float latitude;
	private float longitude;
	
	/**
	 * Creates a coordinate.
	 * @param longitude
	 * @param latitude
	 */
	public Coord(float longitude, float latitude) {
		this.longitude = longitude;
		this.latitude = latitude;
	}
	
	/**
	 * @return longitude attribute of the object
	 */
	public float getLongitude() {
		return longitude;
	}
	
	/**
	 * @return latitude attribute of the object
	 */
	public float getLatitude() {
		return latitude;
	}
	
	/**
	 * @return the coordinate as a string
	 */
	public String toString() {
		String res = "Coord: latitude=" + latitude + ", longitude=" + longitude;
		return res;
	}
}
