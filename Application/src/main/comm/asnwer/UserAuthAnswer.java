package main.comm.asnwer;

/**
 * Answer to a user authentication request.
 */
public class UserAuthAnswer implements Answer {
	public boolean recieved;
	public boolean successful;
	public String username;
	
	/**
	 * Creates the answer.
	 * @param recieved if the request was received
	 * @param successful if the request was successful
	 * @param username the username of the authenticated user
	 */
	public UserAuthAnswer(boolean recieved, boolean successful, String username) {
		this.recieved = recieved;
		this.successful = successful;
		this.username = username;
	}
}
