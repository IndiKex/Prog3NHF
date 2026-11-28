package main.comm.asnwer;

import java.util.List;

import main.comm.products.FareData;
import main.comm.products.TicketData;

/**
 * Answer to a valid product list request. Holds the tickets and fares that are still valid.
 */
public class TicketValidListAnswer implements Answer {
	public boolean recieved;
	public boolean successful;
	public List<TicketData> ticketDatas;
	public List<FareData> fareDatas;
	
	/**
	 * Creates the answer.
	 * @param recieved if the request was received
	 * @param successful if the request was successful
	 * @param ticketDatas the valid tickets
	 * @param fareDatas the valid fares
	 */
	public TicketValidListAnswer(boolean recieved, boolean successful, List<TicketData> ticketDatas, List<FareData> fareDatas) {
		this.recieved = recieved;
		this.successful = successful;
		this.ticketDatas = ticketDatas;
		this.fareDatas = fareDatas;
	}
}
