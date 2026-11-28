package main.comm.asnwer;

/**
 * Answer to a ticket purchase request.
 */
public class TicketAddTicketAnswer implements Answer {
	public boolean recieved;
	public boolean successful;
	
	/**
	 * Creates the answer.
	 * @param recieved if the request was received
	 * @param successful if the request was successful
	 */
	public TicketAddTicketAnswer(boolean recieved, boolean successful) {
		this.recieved = recieved;
		this.successful = successful;
	}
}
