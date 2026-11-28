package main.gui.panels.util;

import javax.swing.BorderFactory;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;

import main.gui.Window;
import main.gui.config.theme.Theme;

/**
 * Popup that shows the search results.
 */
public class SearchPopup extends JPopupMenu implements Refreshable {
	/**
	 * Creates the popup.
	 */
	public SearchPopup() {
		Theme theme = Window.getConfig().theme;
		
		this.setBackground(theme.baseColor);
		this.setBorder(BorderFactory.createLineBorder(theme.secondaryColor, 2));
		
		
	}
	
	/**
	 * Adds a menu item to the popup, and sets its colors.
	 * @param item the item to add
	 * @return the added item
	 */
	@Override
	public JMenuItem add(JMenuItem item) {
		Theme theme = Window.getConfig().theme;
		item.setOpaque(false);
		item.setForeground(theme.textColor);
		super.add(item);
		return item;
	}
	
	/**
	 * Implements the Refreshable refreshColors method, there is nothing to refresh.
	 */
	@Override
	public void refreshColors() {
		// TODO Auto-generated method stub
		
	}

	/**
	 * Implements the Refreshable refreshLanguage method, there is nothing to refresh.
	 */
	@Override
	public void refreshLanguage() {
		// TODO Auto-generated method stub
		
	}
	
}
