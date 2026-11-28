package main.comm.request;

import main.backend.continuos.RequestHandler;
import main.comm.asnwer.Answer;

/**
 * Request for the tickets and fares of a user that are not valid anymore.
 */
public class TicketInvalidListRequest implements Request {
	public String username;
	
	/**
	 * Creates the request.
	 * @param username the user whose products are listed
	 */
	public TicketInvalidListRequest(String username) {
		this.username = username;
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
