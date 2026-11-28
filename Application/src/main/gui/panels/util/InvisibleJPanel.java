package main.gui.panels.util;

import javax.swing.JPanel;

/**
 * Panel that is not opaque, so it does not have a background.
 */
public class InvisibleJPanel extends JPanel {
	/**
	 * Creates the panel.
	 */
	public InvisibleJPanel() {
		this.setOpaque(false);
	}
}
