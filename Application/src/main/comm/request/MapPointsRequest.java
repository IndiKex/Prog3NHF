package main.comm.request;

import java.awt.Rectangle;

/**
 * Base class of the requests that ask for points of the map.
 */
public abstract class MapPointsRequest implements Request {
	public Rectangle boundingBox;
	
	/**
	 * Creates the request.
	 * @param boundingBox the part of the map that is visible
	 */
	public MapPointsRequest(Rectangle boundingBox) {
		this.boundingBox = boundingBox;
	}
}
