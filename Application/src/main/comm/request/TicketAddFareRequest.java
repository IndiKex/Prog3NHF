package main.comm.request;

import main.backend.continuos.RequestHandler;
import main.comm.asnwer.Answer;
import main.comm.products.FareData;

/**
 * Request for purchasing a fare.
 */
public class TicketAddFareRequest implements Request {
	public String username;
	public FareData fareData;
	
	/**
	 * Creates the request.
	 * @param username the user who purchases the fare
	 * @param fareData the data of the fare
	 */
	public TicketAddFareRequest(String username, FareData fareData) {
		this.username = username;
		this.fareData = fareData;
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
