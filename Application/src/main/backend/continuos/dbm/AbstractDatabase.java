package main.backend.continuos.dbm;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Base class of the databases. Holds the records in memory as lists of strings, finds them by the value of their key field, and saves itself into a file by serialization.
 */
public class AbstractDatabase implements Database, Serializable {
	private List<List<String>> data = new ArrayList<>();
	private Map<String, Integer> cache = new HashMap<>();
	protected List<String> fieldNames;
	protected int keyField;
	
	protected File dataFile;
	
	/**
	 * Creates a database.
	 * @param fieldNames names of the fields of a record
	 * @param keyField index of the field that identifies a record
	 * @param dataFile the file the database is saved to
	 */
	public AbstractDatabase(List<String> fieldNames, int keyField, File dataFile) {
		this.fieldNames = fieldNames;
		this.keyField = keyField;
		this.dataFile = dataFile;
	}
	
	/**
	 * Initializes the database, creates the data file if it does not exist.
	 */
	public void init() {
		try {
			if (!dataFile.exists()) {
				dataFile.createNewFile();
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Closes the database, writes it into the data file.
	 */
	public void close() {
		try {
			if (!dataFile.exists()) {
				init();
			}
			
			ObjectOutputStream w = new ObjectOutputStream(new FileOutputStream(dataFile));
			w.writeObject(this);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Adds a new record to the database. Fails with an exception if the key of the record is already in the database.
	 * @param record values of the fields of the record
	 */
	public void addRecord(List<String> record) throws KeyExistsException {
		String key = record.get(keyField);
		Integer id = cache.get(key);
		if (id != null) {
			throw new KeyExistsException();
		}
		
		data.add(record);
		cache.put(key, data.size() - 1);
	}
	
	/**
	 * Gets a record from the database. Fails with an exception if the key is not in the database.
	 * @param key value of the key field of the record
	 * @return the record
	 */
	public List<String> getRecord(String key) throws KeyNotExistsException {
		Integer id = cache.get(key);
		if (id == null) {
			throw new KeyNotExistsException();
		}
		
		return data.get(id);
	}
	
	/**
	 * Replaces a record in the database. Fails with an exception if the key is not in the database.
	 * @param key value of the key field of the record
	 * @param newRecord values of the fields of the new record
	 */
	public void changeRecord(String key, List<String> newRecord) throws KeyNotExistsException {
		Integer id = cache.get(key);
		if (id == null) {
			throw new KeyNotExistsException();
		}
		
		data.set(id, newRecord);
	}

	/**
	 * Deletes a record from the database. Fails with an exception if the key is not in the database.
	 * @param key value of the key field of the record
	 */
	public void deleteRecord(String key) throws KeyNotExistsException {
		Integer id = cache.get(key);
		if (id == null) {
			throw new KeyNotExistsException();
		}
		
		cache.put(key, null);
	}
	
	/**
	 * Gets the index of a field.
	 * @param fieldName name of the field
	 * @return index of the field in a record, -1 if there is no such field
	 */
	public int getFieldID(String fieldName) {
		return fieldNames.indexOf(fieldName);
	}
}
