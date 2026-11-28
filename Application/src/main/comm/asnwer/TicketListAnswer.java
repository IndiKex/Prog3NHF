package main.comm.asnwer;

import java.util.List;

import main.comm.products.TicketData;

/**
 * Answer to a ticket list request. Holds the found tickets.
 */
public class TicketListAnswer implements Answer {
	public boolean recieved;
	public boolean successful;
	public List<TicketData> data;
	
	/**
	 * Creates the answer.
	 * @param recieved if the request was received
	 * @param successful if the request was successful
	 * @param data the found tickets
	 */
	public TicketListAnswer(boolean recieved, boolean successful, List<TicketData> data) {
		this.recieved = recieved;
		this.successful = successful;
		this.data = data;
	}
}
