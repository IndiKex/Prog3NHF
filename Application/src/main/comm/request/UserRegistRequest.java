package main.comm.request;

import main.backend.continuos.RequestHandler;
import main.comm.asnwer.Answer;


/**
 * Request for registering a new user.
 */
public class UserRegistRequest implements Request {
	public String username;
	public String password;
	public String dateOfBirth;
	public String IDNumber;
	public String address;
	
	/**
	 * Creates the request.
	 * @param username the username of the new user
	 * @param password the password of the new user
	 * @param dateOfBirth the date of birth of the new user
	 * @param IDNumber the ID number of the new user
	 * @param address the address of the new user
	 */
	public UserRegistRequest(String username, String password, String dateOfBirth, String IDNumber, String address) {
		this.username = username;
		this.password = password;
		this.dateOfBirth = dateOfBirth;
		this.IDNumber = IDNumber;
		this.address = address;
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
