package main.gui.panels.main.tickets.sidepanels.ticket_valid;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import main.comm.asnwer.TicketValidListAnswer;
import main.comm.products.FareData;
import main.comm.products.TicketData;
import main.comm.request.TicketValidListRequest;
import main.gui.RequestSender;
import main.gui.Window;
import main.gui.config.lang.Language;
import main.gui.panels.main.tickets.sidepanels.product_panels.FareDataPanel;
import main.gui.panels.main.tickets.sidepanels.product_panels.TicketDataPanel;
import main.gui.panels.util.ProductListPanel;
import main.util.FareCalculator.FareValidityLength;

/**
 * Side panel that lists the tickets and fares that are still valid.
 */
public class TicketValidPanel extends ProductListPanel {
	
	
	/**
	 * Lists the valid products of a user.
	 * @param username the username of the user
	 */
	public void addDataPanels(String username) {
		TicketValidListAnswer answer = (TicketValidListAnswer) RequestSender.sendRequest(new TicketValidListRequest(username));
		Language lang = Window.getConfig().language;
		
		clearPanel();
		
		if (answer.fareDatas.size() == 0 && answer.ticketDatas.size() == 0) {
			emptyListText.setText(lang.get("ticketsSideValidEmptyList"));
			this.addEmptyListText();
			return;
		}
		
		for (FareData fareData : answer.fareDatas) {
			addFareDataPanel(fareData);
		}
		
		for (TicketData ticketData : answer.ticketDatas) {
			addTicketDataPanel(ticketData);
		}
	}
	
	/**
	 * Adds the panel of a ticket to the list.
	 * @param ticketData the data of the ticket
	 */
	private void addTicketDataPanel(TicketData ticketData) {
		List<String> data = ticketData.getData();
		TicketDataPanel panel = new TicketDataPanel(data.get(0), data.get(1), data.get(2), LocalDateTime.parse(data.get(3)), LocalDateTime.parse(data.get(4)), Integer.parseInt(data.get(5)));
		this.addProductDataPanel(panel);
	}
	
	/**
	 * Adds the panel of a fare to the list.
	 * @param fareData the data of the fare
	 */
	private void addFareDataPanel(FareData fareData) {
		List<String> data = fareData.getData();
		FareDataPanel panel = new FareDataPanel(data.get(0), LocalDate.parse(data.get(1)), FareValidityLength.valueOf(data.get(2)), Integer.parseInt(data.get(3)));
		addProductDataPanel(panel);
	}
	
}
