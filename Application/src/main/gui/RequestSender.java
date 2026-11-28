package main.gui;

import main.backend.Backend;
import main.comm.asnwer.Answer;
import main.comm.request.Request;

/**
 * Class to send requests to the given backend. Holds the overarching data for the program.
 */
public class RequestSender {
	public static Backend backend;
	public static String username;
	
	/**
	 * Sends a request to the backend.
	 * @param request
	 * @return answer to the request by the backend
	 */
	public static Answer sendRequest(Request request) {
		return backend.postRequest(request);
	}
}
