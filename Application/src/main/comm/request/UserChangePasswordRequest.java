package main.comm.request;

import main.backend.continuos.RequestHandler;
import main.comm.asnwer.Answer;

/**
 * Request for changing the password of a user.
 */
public class UserChangePasswordRequest implements Request {
	public String username;
	public String password;
	
	/**
	 * Creates the request.
	 * @param username the username of the user
	 * @param password the new password of the user
	 */
	public UserChangePasswordRequest(String username, String password) {
		this.username = username;
		this.password = password;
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
