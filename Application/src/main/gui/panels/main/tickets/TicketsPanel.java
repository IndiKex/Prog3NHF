package main.gui.panels.main.tickets;

import java.awt.BorderLayout;
import java.util.List;

import javax.swing.JPanel;

import main.gui.RequestSender;
import main.gui.panels.main.tickets.config.TicketsConfigPanel;
import main.gui.panels.main.tickets.sidepanels.ticket_config.TicketSearchPanel;
import main.gui.panels.main.tickets.sidepanels.ticket_config.TicketSearchPanel.SearchData;
import main.gui.panels.main.tickets.sidepanels.ticket_invalid.TicketInvalidPanel;
import main.gui.panels.main.tickets.sidepanels.ticket_list.TicketListPanel;
import main.gui.panels.main.tickets.sidepanels.ticket_valid.TicketValidPanel;
import main.gui.panels.util.InvisibleJPanel;
import main.gui.panels.util.Refreshable;
import main.gui.panels.util.SidePanelContainer;

/**
 * Main panel of the tickets.
 * Holds the config panel and the side panels of the valid and invalid products, the purchase and the search results.
 */
public class TicketsPanel extends InvisibleJPanel implements Refreshable {
	private TicketsSidePanels sidePanel = TicketsSidePanels.VALID;
	
	private TicketsConfigPanel configPanel;
	
	private SidePanelContainer<TicketsSidePanels> sidePanelContainer;
	private TicketListPanel ticketListPanel;
	private TicketSearchPanel ticketSearchPanel;
	private TicketValidPanel ticketValidPanel;
	private TicketInvalidPanel ticketInvalidPanel;
	
	/**
	 * Creates the panel, the config panel and the side panels.
	 */
	public TicketsPanel() {
		this.setLayout(new BorderLayout());
		
		configPanel = new TicketsConfigPanel(() -> {updateSidePanels();});
		this.add(configPanel, BorderLayout.WEST);
		
		ticketListPanel = new TicketListPanel(() -> {changeToSearchPanel();});
		ticketSearchPanel = new TicketSearchPanel(() -> {changeSearchResultPanel();});
		ticketValidPanel = new TicketValidPanel();
		ticketInvalidPanel = new TicketInvalidPanel();
		List<JPanel> sidePanels = List.of(
			ticketValidPanel,
			ticketInvalidPanel,
			ticketSearchPanel,
			ticketListPanel
		);
		List<TicketsSidePanels> sidePanelIDs = List.of(
			TicketsSidePanels.VALID,
			TicketsSidePanels.INVALID,
			TicketsSidePanels.PURCHASE,
			TicketsSidePanels.SEARCHRESULT
		);
		sidePanelContainer = new SidePanelContainer<>(sidePanels, sidePanelIDs);
		sidePanelContainer.switchPanel(sidePanel);
		this.add(sidePanelContainer);
		
		ticketValidPanel.addDataPanels(RequestSender.username);
		ticketInvalidPanel.addDataPanels(RequestSender.username);
	}
	
	/**
	 * Switches the side panel to the one chosen on the config panel. Refreshes the list of products if needed.
	 */
	public void updateSidePanels() {
		if (configPanel.getEnumValue().equals(sidePanel)) {
			return;
		}
		sidePanel = configPanel.getEnumValue();
		
		if (sidePanel == TicketsSidePanels.VALID) {
			ticketValidPanel.addDataPanels(RequestSender.username);
		} else if (sidePanel == TicketsSidePanels.INVALID) {
			ticketInvalidPanel.addDataPanels(RequestSender.username);
		}
		
		sidePanelContainer.switchPanel(sidePanel);
		System.out.println("Tickets panel changed to " + sidePanel.name());
	}
	
	/**
	 * Switches to the purchase panel.
	 */
	public void changeToSearchPanel() {
		sidePanel = TicketsSidePanels.PURCHASE;
		sidePanelContainer.switchPanel(sidePanel);
		System.out.println("Tickets panel changed to " + sidePanel.name());
	}
	
	/**
	 * Switches to the search result panel and lists the tickets for the data of the last search.
	 */
	public void changeSearchResultPanel() {
		sidePanelContainer.switchPanel(TicketsSidePanels.SEARCHRESULT);
		SearchData searchData = ticketSearchPanel.getSearchData();
		
		ticketListPanel.addDataPanels(searchData.startStopName, searchData.destStopName, searchData.startTime, searchData.peopleNum);
	}
	
	/**
	 * Implements the Refreshable refreshColors method, refreshes the config panel and the side panels.
	 */
	public void refreshColors() {
		configPanel.refreshColors();
		sidePanelContainer.refreshColors();
	}
	
	/**
	 * Implements the Refreshable refreshLanguage method, there is nothing to refresh.
	 */
	@Override
	public void refreshLanguage() {
		// TODO Auto-generated method stub
		
	}
}
