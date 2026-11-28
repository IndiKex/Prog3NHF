package main.backend.continuos.dbm;

import java.util.List;

/**
 * Interface of a database that holds records of strings, each identified by a key.
 */
public interface Database {
	
	/**
	 * Exception that is thrown when a record is added with a key that is already in the database.
	 */
	public class KeyExistsException extends Exception {}
	
	/**
	 * Exception that is thrown when the key that is searched for is not in the database.
	 */
	public class KeyNotExistsException extends Exception {}
	
	/**
	 * Initializes the database.
	 */
	public void init();
	
	/**
	 * Closes the database.
	 */
	public void close();
	
	/**
	 * Adds a new record to the database.
	 * @param record values of the fields of the record
	 */
	public void addRecord(List<String> record) throws KeyExistsException;
	
	/**
	 * Gets a record from the database.
	 * @param key value of the key field of the record
	 * @return the record
	 */
	public List<String> getRecord(String key) throws KeyNotExistsException;
	
	/**
	 * Replaces a record in the database.
	 * @param key value of the key field of the record
	 * @param newRecord values of the fields of the new record
	 */
	public void changeRecord(String key, List<String> newRecord) throws KeyNotExistsException;
	
	/**
	 * Deletes a record from the database.
	 * @param key value of the key field of the record
	 */
	public void deleteRecord(String key) throws KeyNotExistsException;
	
	/**
	 * Gets the index of a field.
	 * @param fieldName name of the field
	 * @return index of the field in a record, -1 if there is no such field
	 */
	public int getFieldID(String fieldName);
}
