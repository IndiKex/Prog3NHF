package main.comm.request;

import main.backend.continuos.RequestHandler;
import main.comm.asnwer.Answer;

/**
 * Request for deleting a user.
 */
public class UserDeleteRequest implements Request {
	public String username;
	
	/**
	 * Creates the request.
	 * @param username the username of the user
	 */
	public UserDeleteRequest(String username) {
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
