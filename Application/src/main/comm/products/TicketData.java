package main.comm.products;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Data of a ticket.
 */
public class TicketData implements ProductData {
	private String ticketID;
	private String departureStopName;
	private String arrivalStopName;
	private LocalDateTime departureTime;
	private LocalDateTime arrivalTime;
	private int price;
	
	/**
	 * Creates the data of a ticket.
	 * @param ticketID the ID of the train
	 * @param departureStopName name of the stop of the departure
	 * @param arrivalStopName name of the stop of the arrival
	 * @param departureTime time of the departure
	 * @param arrivalTime time of the arrival
	 * @param price the price of the ticket
	 */
	public TicketData(String ticketID, String departureStopName, String arrivalStopName, LocalDateTime departureTime, LocalDateTime arrivalTime, int price) {
		this.ticketID = ticketID;
		this.departureStopName = departureStopName;
		this.arrivalStopName = arrivalStopName;
		this.departureTime = departureTime;
		this.arrivalTime = arrivalTime;
		this.price = price;
	}
	
	/**
	 * @return the data as strings: the ID of the train, the names of the departure and arrival stops, the departure and arrival times and the price
	 */
	public List<String> getData() {
		return List.of(ticketID, departureStopName, arrivalStopName, departureTime.toString(), arrivalTime.toString(), Integer.toString(price));
	}
}
