package main.gui.panels.main.menu.config;

import java.io.File;
import java.util.List;

import main.gui.Window;
import main.gui.config.lang.Language;
import main.gui.panels.main.menu.MenuSideMenus;
import main.gui.panels.util.SwitchConfigPanel;

/**
 * Config panel of the menu. Holds the buttons that choose the side menu.
 */
public class MenuConfigPanel extends SwitchConfigPanel<MenuSideMenus> {
	/**
	 * Creates the panel with the user, settings and about buttons.
	 * @param onChooseFunction what function to run when a button is chosen
	 */
	public MenuConfigPanel(Runnable onChooseFunction) {
		Language lang = Window.getConfig().language;
		List<String> buttonTexts = List.of(
				lang.get("menuConfigButtonUser"),
				lang.get("menuConfigButtonSettings"),
				lang.get("menuConfigButtonAbout")
		);
		
		List<File> iconFiles = List.of(
				new File("assets/graphics/menu/user_button_icon.png"),
				new File("assets/graphics/menu/settings_button_icon.png"),
				new File("assets/graphics/menu/about_button_icon.png")
		);
		
		List<MenuSideMenus> buttonEnumValues = List.of(
				MenuSideMenus.USER,
				MenuSideMenus.SETTINGS,
				MenuSideMenus.ABOUT
		);
		
		super(MenuSideMenus.USER, onChooseFunction, buttonTexts, iconFiles, buttonEnumValues);
	}
	
	/**
	 * Implements the Refreshable refreshLanguage method, updates the texts of the buttons.
	 */
	@Override
	public void refreshLanguage() {
		Language lang = Window.getConfig().language;
		this.setButtonTexts(List.of(
				lang.get("menuConfigButtonUser"),
				lang.get("menuConfigButtonSettings"),
				lang.get("menuConfigButtonAbout")
		));
		super.refreshLanguage();
	}
}
