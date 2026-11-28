package main.comm.asnwer;

import java.awt.Point;
import java.util.List;

/**
 * Answer to a map border points request. Holds the points of the borders.
 */
public class MapBorderPointsAnswer extends MapPointsAnswer {
	/**
	 * Creates the answer.
	 * @param recieved if the request was received
	 * @param successful if the request was successful
	 * @param points the points of every border
	 */
	public MapBorderPointsAnswer(boolean recieved, boolean successful, List<List<Point>> points) {
		super(recieved, successful, points);
	}
}
