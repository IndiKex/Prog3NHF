package main.backend.continuos.dbm;

import java.io.File;
import java.io.Serializable;
import java.util.List;

/**
 * Database of the purchased tickets. A record holds the username plus an ID, the train ID, the names of the departure and arrival stops, and the departure and arrival times.
 */
public class TicketDatabase extends AbstractDatabase implements Serializable {
	private List<String> fieldNames = List.of("username_plus_id", "trainID", "departure_time", "arrival_time");
	private int keyField = 0;
	
	/**
	 * Creates the ticket database.
	 * @param dataFile the file the database is saved to
	 */
	public TicketDatabase(File dataFile) {
		super(List.of("username_plus_id", "trainID", "departure_stop_name", "arrival_stop_name", "departure_time", "arrival_time"), 0, dataFile);
	}
	
}
