package main.comm.asnwer;

import java.awt.Point;
import java.util.List;

/**
 * Answer to a map stop data request. Holds the points and the names of the stops.
 */
public class MapStopDataAnswer extends MapPointsAnswer {
	public List<String> names;
	
	/**
	 * Creates the answer.
	 * @param recieved if the request was received
	 * @param successful if the request was successful
	 * @param points the points of the stops
	 * @param names the names of the stops
	 */
	public MapStopDataAnswer(boolean recieved, boolean successful, List<Point> points, List<String> names) {
		super(recieved, successful, List.of(points));
		this.names = names;
	}
}
