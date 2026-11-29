package main.backend.continuos.dbm;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.HashMap;
import java.util.Map;

/**
 * Manages the databases of the program. Loads them from files, gives them out by name and writes them back when the program closes.
 */
public class DataBaseManager {
	private static DataBaseManager _instance;
	
	private File dataFolder = new File("data");
	private Map<String, Database> databases = new HashMap<>();
	
	/**
	 * Gets the only instance of the class in the program
	 * @return the only instance of the class that can exist in the program
	 */
	public static DataBaseManager get_instance() {
		if (_instance == null) {
			_instance = new DataBaseManager();
		}
		return _instance;
	}
	
	/**
	 * Creates the manager and loads the user, the ticket and the fare databases.
	 */
	public DataBaseManager() {
		initUserDatabase();
		initTicketDatabase();
		initFareDatabase();
	}
	
	/**
	 * Loads the user database from its file. Creates an empty database if the file cannot be read.
	 */
	private void initUserDatabase() {
		File dataFile = new File("data/user.dat");
		Database db;
		try {
			ObjectInputStream in = new ObjectInputStream(new FileInputStream(dataFile));
			db = (UserDatabase) in.readObject();
		} catch (IOException e) {
			db = new UserDatabase(dataFile);
		} catch (ClassNotFoundException cryAboutIt) {
			db = null;
		}
		databases.put("user",  db);
	}
	
	/**
	 * Loads the ticket database from its file. Creates an empty database if the file cannot be read.
	 */
	private void initTicketDatabase() {
		File dataFile = new File("data/ticket.dat");
		Database db;
		try {
			ObjectInputStream in = new ObjectInputStream(new FileInputStream(dataFile));
			db = (TicketDatabase) in.readObject();
		} catch (IOException e) {
			db = new TicketDatabase(dataFile);
		} catch (ClassNotFoundException cryAboutIt) {
			db = null;
		}
		databases.put("ticket",  db);
	}
	
	/**
	 * Loads the fare database from its file. Creates an empty database if the file cannot be read.
	 */
	private void initFareDatabase() {
		File dataFile = new File("data/fare.dat");
		Database db;
		try {
			ObjectInputStream in = new ObjectInputStream(new FileInputStream(dataFile));
			db = (FareDatabase) in.readObject();
		} catch (IOException e) {
			db = new FareDatabase(dataFile);
		} catch (ClassNotFoundException cryAboutIt) {
			db = null;
		}
		databases.put("fare",  db);
	}
	
	/**
	 * Gets a database by its name.
	 * @param databaseName name of the database: user, ticket or fare
	 * @return the database, null if there is no database with that name
	 */
	public Database getDatabase(String databaseName) {
		return databases.get(databaseName);
	}
	
	/**
	 * Initializes every database, creates the data folder if it does not exist.
	 */
	public void init() {
		if (!dataFolder.exists()) {
			dataFolder.mkdir();
		}
		
		for (Database db : databases.values()) {
			db.init();
		}
	}
	
	/**
	 * Closes every database, writes them into their files.
	 */
	public void close() {
		for (Database db : databases.values()) {
			db.close();
		}
	}
}
