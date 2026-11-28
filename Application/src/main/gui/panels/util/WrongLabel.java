package main.gui.panels.util;

import java.awt.Font;

import main.gui.Window;
import main.gui.config.theme.Theme;

/**
 * Label that shows warnings, in the warning color of the theme.
 */
public class WrongLabel extends VisibleJLabel {

	/**
	 * Creates the label.
	 * @param text the text of the label
	 */
	public WrongLabel(String text) {
		super(text);
		
		Theme theme = Window.getConfig().theme;
		Font font = new Font("Arial", Font.BOLD, 15);
		
		this.setForeground(theme.warningColor);
		this.setFont(font);
	}
	
}
