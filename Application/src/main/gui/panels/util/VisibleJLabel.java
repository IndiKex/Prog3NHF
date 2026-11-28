package main.gui.panels.util;

import java.awt.Font;

import javax.swing.JLabel;

import main.gui.Window;
import main.gui.config.theme.Theme;

/**
 * Label with the colors of the theme.
 */
public class VisibleJLabel extends JLabel implements Refreshable {
	/**
	 * Creates the label.
	 * @param text the text of the label
	 */
	public VisibleJLabel(String text) {
		super(text);
		this.setOpaque(false);
		
		Font font = new Font("Arial", Font.PLAIN, 20);
		this.setFont(font);
		
		Theme theme = Window.getConfig().theme;
		this.setForeground(theme.textColor);
	}
	
	/**
	 * Implements the Refreshable refreshColors method
	 */
	public void refreshColors() {
		Theme theme = Window.getConfig().theme;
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
