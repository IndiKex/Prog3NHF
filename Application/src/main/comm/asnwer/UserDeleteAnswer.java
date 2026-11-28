package main.comm.asnwer;

/**
 * Answer to a user delete request.
 */
public class UserDeleteAnswer implements Answer {
	public boolean recieved;
	public boolean successful;
	
	/**
	 * Creates the answer.
	 * @param recieved if the request was received
	 * @param successful if the request was successful
	 */
	public UserDeleteAnswer(boolean recieved, boolean successful) {
		this.recieved = recieved;
		this.successful = successful;
	}
}
