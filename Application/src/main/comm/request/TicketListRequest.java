package main.comm.request;

import java.time.LocalDateTime;

import main.backend.continuos.RequestHandler;
import main.comm.asnwer.Answer;

/**
 * Request for the tickets that can be purchased between two stops.
 */
public class TicketListRequest implements Request {
	public String startStopName;
	public String destStopName;
	public LocalDateTime startTime;
	public int peopleNum;
	
	/**
	 * Creates the request.
	 * @param startStopName name of the stop to start from
	 * @param destStopName name of the stop to arrive to
	 * @param startTime the earliest time of departure
	 * @param peopleNum number of people the tickets are for
	 */
	public TicketListRequest(String startStopName, String destStopName, LocalDateTime startTime, int peopleNum) {
		this.startStopName = startStopName;
		this.destStopName = destStopName;
		this.startTime = startTime;
		this.peopleNum = peopleNum;
	}
	
	/**
	 * Lets the handler execute the request.
	 * @param handler the handler that executes the request
	 * @return the answer of the handler
	 */
	public Answer accept(RequestHandler handler) {
		return handler.handleRequest(this);
	}
}
