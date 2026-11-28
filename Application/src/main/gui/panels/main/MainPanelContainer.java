package main.gui.panels.main;

import java.awt.CardLayout;
import java.util.List;

import javax.swing.JPanel;

import main.gui.Window;
import main.gui.config.theme.Theme;
import main.gui.enums.MainPanels;
import main.gui.panels.main.map.MapPanel;
import main.gui.panels.main.menu.MenuPanel;
import main.gui.panels.main.menu.MenuSideMenus;
import main.gui.panels.main.tickets.TicketsPanel;
import main.gui.panels.util.InvisibleJPanel;
import main.gui.panels.util.Refreshable;

/**
 * Container of the main panels. Shows one of them at a time.
 */
public class MainPanelContainer extends InvisibleJPanel implements Refreshable {
	private List<JPanel> mainPanels;
	
	private MenuPanel menuPanel;
	private MapPanel mapPanel;
	
	/**
	 * Creates the container and the main panels: the map, the tickets and the menu.
	 */
	public MainPanelContainer() {
		this.setLayout(new CardLayout());
		
		Theme theme = Window.getConfig().theme;
		//this.setBackground(theme.baseColor);
		
		menuPanel = new MenuPanel();
		mapPanel = new MapPanel();
		mainPanels = List.of(
			mapPanel,
			//new TempMainPanel("Tickets"),
			new TicketsPanel(),
			menuPanel
		);
		
		for (MainPanels panelID : MainPanels.values()) {
			JPanel panel = mainPanels.get(panelID.ordinal());
			this.add(panel, panelID.name());
		}
	}
	
	/**
	 * Sets which side menu the menu panel shows.
	 * @param sideMenu the side menu to show
	 */
	public void setMenuPanelEnumValue(MenuSideMenus sideMenu) {
		menuPanel.setEnumValue(sideMenu);
	}
	
	/**
	 * Implements the Refreshable refreshColors method, refreshes the colors of every main panel.
	 */
	public void refreshColors() {
		for (JPanel mainPanel : mainPanels) {
			Refreshable panel = (Refreshable)mainPanel;
			panel.refreshColors();
		}
	}
	
	/**
	 * Shows a main panel.
	 * @param panelID identifier of the panel to show
	 */
	public void switchPanel(MainPanels panelID) {
		CardLayout cl = (CardLayout) this.getLayout();
		cl.show(this, panelID.name());
	}

	/**
	 * Implements the Refreshable refreshLanguage method, refreshes the menu panel and recreates the tickets panel.
	 */
	@Override
	public void refreshLanguage() {
		menuPanel.refreshLanguage();
		this.add(new TicketsPanel(), MainPanels.TICKET.name());
	}
}
