package main.backend.continuos.dbm;

import java.io.File;
import java.util.List;

/**
 * Database of the purchased fares. 
 * A record holds the username plus an ID, the area, the date the validity starts on and the length of the validity.
 */
public class FareDatabase extends AbstractDatabase implements Database {
	/**
	 * Creates the fare database.
	 * @param dataFile the file the database is saved to
	 */
	public FareDatabase(File dataFile) {
		super(List.of("username_plus_id", "area", "validity_date", "validity_length"), 0, dataFile);
	}
}
