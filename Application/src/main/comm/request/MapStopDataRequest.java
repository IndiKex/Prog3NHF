package main.comm.request;

import java.awt.Rectangle;

import main.backend.continuos.RequestHandler;
import main.comm.asnwer.Answer;

/**
 * Request for the points and names of the stops on the map.
 */
public class MapStopDataRequest extends MapPointsRequest {

	/**
	 * Creates the request.
	 * @param boundingBox the part of the map that is visible
	 */
	public MapStopDataRequest(Rectangle boundingBox) {
		super(boundingBox);
	}
	
	/**
	 * Lets the handler execute the request.
	 * @param handler the handler that executes the request
	 * @return the answer of the handler
	 */
	public Answer accept(RequestHandler handler) {
		return handler.handleRequest(this);
	}
	
}
