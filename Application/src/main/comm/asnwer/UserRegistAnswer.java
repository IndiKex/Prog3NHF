package main.comm.asnwer;

/**
 * Answer to a registration request.
 */
public class UserRegistAnswer implements Answer {
	public boolean successful;
	public boolean recieved;
	public String username;
	
	/**
	 * Creates the answer.
	 * @param recieved if the request was received
	 * @param successful if the request was successful
	 * @param username the username of the registered user
	 */
	public UserRegistAnswer(boolean recieved, boolean successful, String username) {
		this.successful = successful;
		this.recieved = recieved;
		this.username = username;
	}
}
