package main.comm.request;

import main.backend.continuos.RequestHandler;
import main.comm.asnwer.Answer;

/**
 * Request for the names of every stop.
 */
public class StopNameRequest implements Request {
	/**
	 * Lets the handler execute the request.
	 * @param handler the handler that executes the request
	 * @return the answer of the handler
	 */
	public Answer accept(RequestHandler handler) {
		return handler.handleRequest(this);
	}
}
