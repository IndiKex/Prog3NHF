package main.gui.panels.util;

import java.awt.Font;
import java.awt.GridBagLayout;

import javax.swing.JLabel;

import main.gui.Window;
import main.gui.config.theme.Theme;

/**
 * Temporary main panel that shows a text.
 */
public class TempMainPanel extends VisibleJPanel implements Refreshable {
	public String text;
	private JLabel label;
	
	/**
	 * Creates the panel.
	 * @param text the text to show
	 */
	public TempMainPanel(String text) {
		this.text = text;
		
		this.setLayout(new GridBagLayout());
		
		Theme theme = Window.getConfig().theme;
		this.setBackground(theme.baseColor);
		
		label = new JLabel(text);
		
		label.setFont(new Font("Arial", Font.BOLD, 72));
		label.setForeground(theme.textColor);
		
		this.add(label);
	}
	
	/**
	 * Implements the Refreshable refreshColors method, refreshes the color of the text.
	 */
	public void refreshColors() {
		super.refreshColors();
		Theme theme = Window.getConfig().theme;
		label.setForeground(theme.textColor);
	}
	
}
