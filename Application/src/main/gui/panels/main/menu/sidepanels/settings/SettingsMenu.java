package main.gui.panels.main.menu.sidepanels.settings;

import java.awt.Dimension;
import java.awt.Font;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.AbstractAction;
import javax.swing.JMenuItem;

import main.gui.Window;
import main.gui.config.theme.Theme;
import main.gui.panels.util.Refreshable;

/**
 * Base class of the settings menus whose items belong to files.
 */
public abstract class SettingsMenu extends SideMenu implements Refreshable {
	private List<MenuItem> menuItems = new ArrayList<>();
	private Map<String, File> fileMap = new HashMap<>();
	
	/**
	 * Action listener of a menu item that belongs to a file.
	 */
	protected abstract class AbstractMenuItemActionListener extends AbstractAction {
		protected File file;
		
		/**
		 * Sets the file that belongs to the menu item.
		 * @param file
		 */
		public void setFile(File file) {
			this.file = file;
		}
	}
	
	/**
	 * Menu item of the menu.
	 */
	private class MenuItem extends JMenuItem implements Refreshable {
		/**
		 * Creates the menu item.
		 * @param text the label of the item
		 * @param menuItemSize the size of the item
		 * @param font the font of the item
		 */
		public MenuItem(String text, Dimension menuItemSize, Font font) {
			super(text);
			this.setBorderPainted(false);
			this.setPreferredSize(menuItemSize);
			this.setFont(font);
			refreshColors();
		}
		
		/**
		 * Implements the Refreshable refreshColors method
		 */
		public void refreshColors() {
			Theme theme = Window.getConfig().theme;
			this.setBackground(theme.baseColor);
			this.setForeground(theme.textColor);
		}

		/**
		 * Implements the Refreshable refreshLanguage method, there is nothing to refresh.
		 */
		@Override
		public void refreshLanguage() {
			// TODO Auto-generated method stub
			
		}
	}
	
	/**
	 * Creates the menu.
	 * @param text the label of the menu
	 */
	public SettingsMenu(String text) {
		super(text);
	}
	
	/**
	 * Adds the menu items to the menu.
	 */
	public abstract void addMenuItems();
	/**
	 * Creates the listener for a menu item.
	 * @return the created listener
	 */
	public abstract AbstractMenuItemActionListener createActionListener();
	
	/**
	 * Adds a menu item for every file of a folder.
	 * @param folder the folder of the files
	 */
	public void addMenuItems(File folder) {
		loadFiles(folder);
		
		Dimension menuItemSize = new Dimension(120, 40);
		Font font = new Font("Arial", Font.PLAIN, 20);
		
		for (String menuItemLabel : fileMap.keySet()) {
			
			MenuItem menuItem = new MenuItem(menuItemLabel, menuItemSize, font);
			AbstractMenuItemActionListener actionListener = createActionListener();
			actionListener.setFile(fileMap.get(menuItemLabel));
			menuItem.addActionListener(actionListener);
			
			menuItems.add(menuItem);
			this.add(menuItem);
		}
	}
	
	/**
	 * Implements the Refreshable refreshColors method, refreshes the colors of the menu items.
	 */
	public void refreshColors() {
		super.refreshColors();
		for (MenuItem menuItem : menuItems) {
			menuItem.refreshColors();
		}
	}
	
	/**
	 * Implements the Refreshable refreshLanguage method, there is nothing to refresh.
	 */
	public void refreshLanguage() {
		
	}
	
	/**
	 * Loads the files of a folder by their names.
	 * @param folder the folder of the files
	 */
	private void loadFiles(File folder) {
		File[] files = folder.listFiles();
		for (File file : files) {
			fileMap.put(getFileName(file), file);
		}
	}
	
	/**
	 * Gets the name of a file without its extension.
	 * @param file the file
	 * @return the name of the file without its extension
	 */
	private String getFileName(File file) {
		String bomboclat = file.getName();
		String[] bomboclatSplit = bomboclat.split("\\.");
		String res = "";
		for (int i = 0; i < bomboclatSplit.length - 1; i++) {
			res += bomboclatSplit[i];
		}
		return res;
	}
}
