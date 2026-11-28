package main.comm.asnwer;

/**
 * Answer to a user data request. Holds the data of the user.
 */
public class UserDataAnswer implements Answer {
	public boolean recieved;
	public boolean successful;
	
	public String username;
	public String dateOfBirth;
	public String IDNumber;
	public String address;
	
	/**
	 * Creates the answer.
	 * @param recieved if the request was received
	 * @param successful if the request was successful
	 * @param username the username of the user
	 * @param dateOfBirth the date of birth of the user
	 * @param IDNumber the ID number of the user
	 * @param address the address of the user
	 */
	public UserDataAnswer(boolean recieved, boolean successful, String username, String dateOfBirth, String IDNumber, String address) {
		this.recieved = recieved;
		this.successful = successful;
		this.username = username;
		this.dateOfBirth = dateOfBirth;
		this.IDNumber = IDNumber;
		this.address = address;
	}
}
