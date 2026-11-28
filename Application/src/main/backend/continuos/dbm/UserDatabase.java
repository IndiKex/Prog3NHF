package main.backend.continuos.dbm;

import java.io.File;
import java.io.Serializable;
import java.util.List;

/**
 * Database of the registered users. A record holds the username, the password, the date of birth, the ID number and the address.
 */
public class UserDatabase extends AbstractDatabase implements Serializable {
	private List<String> fieldNames = List.of("username", "password", "dateOfBirth", "IDNumber", "address");
	private int keyField = 0;
	
	/**
	 * Creates the user database.
	 * @param dataFile the file the database is saved to
	 */
	public UserDatabase(File dataFile) {
		super(List.of("username", "password", "dateOfBirth", "IDNumber", "address"), 0, dataFile);
	}
	
}
