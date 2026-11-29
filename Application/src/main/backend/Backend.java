package main.backend;

import main.comm.asnwer.Answer;
import main.comm.request.Request;

/**
 * Interface the backend provides for the outside
 */
public interface Backend {
	/**
	 * Initializes the backend, loads objects.
	 */
	public void init();
	
	/**
	 * Closes the backend, destroys objects.
	 */
	public void close();
	
	/**
	 * Executes the request and sends an answer back.
	 * @param request request the backend should execute
	 * @return an answer for the requester
	 */
	public Answer postRequest(Request request);
}
