package main.comm.asnwer;

import java.util.List;

import main.comm.products.FareData;
import main.comm.products.TicketData;

/**
 * Answer to an invalid product list request. Holds the tickets and fares that are not valid anymore.
 */
public class TicketInvalidListAnswer implements Answer {
	public boolean recieved;
	public boolean successful;
	public List<TicketData> ticketDatas;
	public List<FareData> fareDatas;
	
	/**
	 * Creates the answer.
	 * @param recieved if the request was received
	 * @param successful if the request was successful
	 * @param ticketDatas the invalid tickets
	 * @param fareDatas the invalid fares
	 */
	public TicketInvalidListAnswer(boolean recieved, boolean successful, List<TicketData> ticketDatas, List<FareData> fareDatas) {
		this.recieved = recieved;
		this.successful = successful;
		this.ticketDatas = ticketDatas;
		this.fareDatas = fareDatas;
	}
}
