package main.comm.request;

import main.backend.continuos.RequestHandler;
import main.comm.asnwer.Answer;
import main.comm.products.TicketData;

/**
 * Request for purchasing a ticket.
 */
public class TicketAddTicketRequest implements Request {
	public String username;
	public TicketData ticketData;
	
	/**
	 * Creates the request.
	 * @param username the user who purchases the ticket
	 * @param ticketData the data of the ticket
	 */
	public TicketAddTicketRequest(String username, TicketData ticketData) {
		this.username = username;
		this.ticketData = ticketData;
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
