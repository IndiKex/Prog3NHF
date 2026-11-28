package main.comm.asnwer;

import java.awt.Point;
import java.util.List;

/**
 * Base class of the answers that hold points of the map.
 */
public abstract class MapPointsAnswer implements Answer {
	public boolean recieved;
	public boolean successful;
	public List<List<Point>> points;
	
	/**
	 * Creates the answer.
	 * @param recieved if the request was received
	 * @param successful if the request was successful
	 * @param points lists of points
	 */
	public MapPointsAnswer(boolean recieved, boolean successful, List<List<Point>> points) {
		this.recieved = recieved;
		this.successful = successful;
		this.points = points;
	}
}
