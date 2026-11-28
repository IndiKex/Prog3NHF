package main.gui.panels.main.menu;

import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.JPanel;

import main.gui.panels.main.menu.config.MenuConfigPanel;
import main.gui.panels.main.menu.sidepanels.about.AboutSidePanel;
import main.gui.panels.main.menu.sidepanels.settings.SettingsMenuPanel;
import main.gui.panels.main.menu.sidepanels.user.UserMenuPanel;
import main.gui.panels.util.InvisibleJPanel;
import main.gui.panels.util.Refreshable;
import main.gui.panels.util.SidePanelContainer;

/**
 * Main panel of the menu. Holds the config panel and the side panels of the menu.
 */
public class MenuPanel extends InvisibleJPanel implements Refreshable {
	MenuSideMenus sideMenu = MenuSideMenus.USER;
	
	MenuConfigPanel configPanel;
	
	SidePanelContainer<MenuSideMenus> sidePanelContainer;
	
	/**
	 * Creates the panel, the config panel and the side panels.
	 */
	public MenuPanel() {
		this.setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
		
		configPanel = new MenuConfigPanel(() -> {updateSideMenu();});
		configPanel.setEnumValue(sideMenu);
		this.add(configPanel);
		
		List<JPanel> sidePanels = List.of(
				new UserMenuPanel(),
				new SettingsMenuPanel(),
				new AboutSidePanel()
		);
		
		List<MenuSideMenus> sidePanelIDs = List.of(
				MenuSideMenus.USER,
				MenuSideMenus.SETTINGS,
				MenuSideMenus.ABOUT
		);
		sidePanelContainer = new SidePanelContainer<>(sidePanels, sidePanelIDs);
		sidePanelContainer.switchPanel(sideMenu);
		this.add(sidePanelContainer);
		
	}
	
	/**
	 * Switches to a side menu.
	 * @param sideMenu the side menu to show
	 */
	public void setEnumValue(MenuSideMenus sideMenu) {
		configPanel.setEnumValue(sideMenu);
		updateSideMenu();
	}
	
	/**
	 * Switches the side panel to the one chosen on the config panel.
	 */
	private void updateSideMenu() {
		if (configPanel.getEnumValue().equals(sideMenu)) {
			return;
		}
		
		sideMenu = configPanel.getEnumValue();
		sidePanelContainer.switchPanel(sideMenu);
		System.out.println("Menu panel changed to " + sideMenu.name());
	}
	
	/**
	 * Implements the Refreshable refreshColors method, refreshes the config panel and the side panels.
	 */
	public void refreshColors() {
		configPanel.refreshColors();
		sidePanelContainer.refreshColors();
	}

	/**
	 * Implements the Refreshable refreshLanguage method, refreshes the config panel and the side panels.
	 */
	@Override
	public void refreshLanguage() {
		configPanel.refreshLanguage();
		sidePanelContainer.refreshLanguage();
	}
}
