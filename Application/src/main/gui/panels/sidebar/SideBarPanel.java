package main.gui.panels.sidebar;

import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.io.File;
import java.util.List;

import main.gui.Window;
import main.gui.enums.MainPanels;
import main.gui.panels.util.VisibleJPanel;

/**
 * Sidebar of the window. Holds the buttons that switch the main panels.
 */
public class SideBarPanel extends VisibleJPanel {
	Window window;
	ButtonPanel buttonPanel;
	
	MainPanels chosenPanel = MainPanels.MAP;
	
	private Dimension panelSize = new Dimension(60,720);
	
	/**
	 * Creates the sidebar.
	 * @param window the window the sidebar belongs to
	 */
	public SideBarPanel(Window window) {
		this.window = window;
		
		//this.setBackground(Window.getConfig().theme.baseColor);
		this.setOpaque(false);
		
		this.setLayout(new GridBagLayout());
		initializeButtons();
	}
	
	/**
	 * Refreshes the colors of the sidebar and its buttons
	 */
	public void refreshColors() {
		super.refreshColors();
		buttonPanel.refreshColors();
	}
	
	/**
	 * Initializes the buttons of the map, the tickets and the menu.
	 */
	private void initializeButtons() {
		buttonPanel = new ButtonPanel(window, new Dimension(60, 200));
		List<File> iconPaths = List.of(
			new File("assets/graphics/sidebar/map_button_icon.png"),
			new File("assets/graphics/sidebar/ticket_button_icon.png"),
			new File("assets/graphics/sidebar/menu_button_icon.png")
		);
		List<Runnable> onClickFunctions = List.of(
			() -> {setChosenPanel(MainPanels.MAP); window.updateMainPanels();},
			() -> {setChosenPanel(MainPanels.TICKET); window.updateMainPanels();},
			() -> {setChosenPanel(MainPanels.MENU); window.updateMainPanels();}
		);
		buttonPanel.addButtons(iconPaths, onClickFunctions);
		this.add(buttonPanel);
	}
	
	/**
	 * @return chosenPanel attribute of the object
	 */
	public MainPanels getChosenPanel() {
		return chosenPanel;
	}
	
	/**
	 * Sets the chosenPanel attribute of the object
	 * @param panel
	 */
	public void setChosenPanel(MainPanels panel) {
		chosenPanel = panel;
	}
	
	/**
	 * @return the fixed size of the panel
	 */
	@Override
	public Dimension getPreferredSize() {
		return panelSize;
	}
	
	/**
	 * @return the fixed size of the panel
	 */
	@Override
	public Dimension getMinimumSize() {
		return panelSize;
	}
	
	/**
	 * @return the fixed size of the panel
	 */
	@Override
	public Dimension getMaximumSize() {
		return panelSize;
	}
	
	
	
}
