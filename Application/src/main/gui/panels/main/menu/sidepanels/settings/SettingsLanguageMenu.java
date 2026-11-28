package main.gui.panels.main.menu.sidepanels.settings;

import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;

import main.gui.Window;
import main.gui.config.lang.Language;
import main.gui.panels.util.Refreshable;

/**
 * Menu for choosing the language.
 */
public class SettingsLanguageMenu extends SettingsMenu implements Refreshable {
	private File folder = new File("assets/configs/languages");
	
	
	/**
	 * Action listener of the menu items, loads the language of the file that belongs to the item.
	 */
	private class MenuItemActionListener extends AbstractMenuItemActionListener {
		/**
		 * Loads the chosen language and refreshes the language of the window.
		 * @param e
		 */
		@Override
		public void actionPerformed(ActionEvent e) {
			try {
				Window.getConfig().language = Language.load(file);
				Window.get_instance().refreshLanguage();
			} catch (IOException err) {
				err.printStackTrace();
			}
		}
	}
	
	/**
	 * Creates the menu.
	 * @param text the label of the menu
	 */
	public SettingsLanguageMenu(String text) {
		super(text);
	}
	
	/**
	 * Adds the languages of the language folder as menu items.
	 */
	public void addMenuItems() {
		super.addMenuItems(folder);
	}

	/**
	 * @return a listener that loads the chosen language
	 */
	public AbstractMenuItemActionListener createActionListener() {
		return new MenuItemActionListener();
	}
}
