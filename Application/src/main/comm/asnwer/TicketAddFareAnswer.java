package main.comm.asnwer;

/**
 * Answer to a fare purchase request.
 */
public class TicketAddFareAnswer implements Answer {
	public boolean recieved;
	public boolean successful;
	
	/**
	 * Creates the answer.
	 * @param recieved if the request was received
	 * @param successful if the request was successful
	 */
	public TicketAddFareAnswer(boolean recieved, boolean successful) {
		this.recieved = recieved;
		this.successful = successful;
	}
}
