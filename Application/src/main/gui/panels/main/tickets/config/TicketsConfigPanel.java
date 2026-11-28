package main.gui.panels.main.tickets.config;

import java.io.File;
import java.util.List;

import main.gui.Window;
import main.gui.config.lang.Language;
import main.gui.panels.main.tickets.TicketsSidePanels;
import main.gui.panels.util.SwitchConfigPanel;

/**
 * Config panel of the tickets. Holds the buttons that choose the side panel.
 */
public class TicketsConfigPanel extends SwitchConfigPanel<TicketsSidePanels> {
	/**
	 * Creates the panel with the valid, invalid and purchase buttons.
	 * @param onChooseFunction what function to run when a button is chosen
	 */
	public TicketsConfigPanel(Runnable onChooseFunction) {
		Language lang = Window.getConfig().language;
		List<String> buttonTexts = List.of(
				lang.get("ticketsConfigButtonValid"),
				lang.get("ticketsConfigButtonInvalid"),
				lang.get("ticketsConfigButtonPurchase")
		);
		
		List<File> iconFiles = List.of(
				new File("assets/graphics/tickets/valid_button_icon.png"),
				new File("assets/graphics/tickets/invalid_button_icon.png"),
				new File("assets/graphics/tickets/purchase_button_icon.png")
		);
		
		List<TicketsSidePanels> buttonEnumValues = List.of(
				TicketsSidePanels.VALID,
				TicketsSidePanels.INVALID,
				TicketsSidePanels.PURCHASE
		);
		
		super(TicketsSidePanels.VALID, onChooseFunction, buttonTexts, iconFiles, buttonEnumValues);
	}
	
	/**
	 * Implements the Refreshable refreshLanguage method, updates the texts of the buttons.
	 */
	@Override
	public void refreshLanguage() {
		Language lang = Window.getConfig().language;
		this.setButtonTexts(List.of(
				lang.get("ticketsConfigButtonValid"),
				lang.get("ticketsConfigButtonInvalid"),
				lang.get("ticketsConfigButtonPurchase")
		));
		super.refreshLanguage();
	}
}
