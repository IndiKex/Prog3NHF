package main.comm.asnwer;

import java.util.List;

/**
 * Answer to a stop name request. Holds the names of the stops.
 */
public class StopNameAnswer implements Answer {
	public boolean recieved;
	public boolean successful;
	public List<String> stopNames;
	
	/**
	 * Creates the answer.
	 * @param recieved if the request was received
	 * @param successful if the request was successful
	 * @param stopNames the names of the stops
	 */
	public StopNameAnswer(boolean recieved, boolean successful, List<String> stopNames) {
		this.recieved = recieved;
		this.successful = successful;
		this.stopNames = stopNames;
	}
}
