package main.comm.request;

import main.backend.continuos.RequestHandler;
import main.comm.asnwer.Answer;

/**
 * Interface of the requests that can be sent to the backend.
 */
public interface Request {
	/**
	 * Lets the handler execute the request.
	 * @param handler the handler that executes the request
	 * @return the answer of the handler
	 */
	public Answer accept(RequestHandler handler);
}
