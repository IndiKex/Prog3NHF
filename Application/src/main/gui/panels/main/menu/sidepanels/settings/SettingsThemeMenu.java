package main.gui.panels.main.menu.sidepanels.settings;

import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;

import main.gui.Window;
import main.gui.config.theme.Theme;
import main.gui.panels.util.Refreshable;

/**
 * Menu for choosing the theme.
 */
public class SettingsThemeMenu extends SettingsMenu implements Refreshable {
	private File themesFolder = new File("assets/configs/themes");
	
	
	/**
	 * Action listener of the menu items, loads the theme of the file that belongs to the item.
	 */
	private class MenuItemActionListener extends AbstractMenuItemActionListener {
		/**
		 * Loads the chosen theme and refreshes the colors of the window.
		 * @param e
		 */
		@Override
		public void actionPerformed(ActionEvent e) {
			try {
				Window.getConfig().theme = Theme.load(file);
				Window.get_instance().refreshColors();
			} catch (IOException err) {
				err.printStackTrace();
			}
		}
	}
	
	/**
	 * Creates the menu.
	 * @param text the label of the menu
	 */
	public SettingsThemeMenu(String text) {
		super(text);
	}
	
	/**
	 * Adds the themes of the theme folder as menu items.
	 */
	public void addMenuItems() {
		super.addMenuItems(themesFolder);
	}
	
	/**
	 * @return a listener that loads the chosen theme
	 */
	public AbstractMenuItemActionListener createActionListener() {
		return new MenuItemActionListener();
	}

}
