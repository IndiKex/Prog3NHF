package main.gui.panels.util;

import java.awt.CardLayout;
import java.util.List;

import javax.swing.JPanel;

/**
 * Container of side panels. Shows one of them at a time.
 */
public class SidePanelContainer<E extends Enum<E>> extends InvisibleJPanel implements Refreshable {
	private List<JPanel> panels;
	
	/**
	 * Creates the container.
	 * @param panels the panels to hold
	 * @param panelEnumIDs the identifiers of the panels, in the same order
	 */
	public SidePanelContainer(List<JPanel> panels, List<E> panelEnumIDs) {
		this.panels = panels;
		
		this.setLayout(new CardLayout());
		
		for (int i = 0; i < panelEnumIDs.size(); i++) {
			E enumID = panelEnumIDs.get(i);
			JPanel panel = panels.get(i);
			this.add(panel, enumID.name());
		}
	}
	
	/**
	 * Implements the Refreshable refreshColors method, refreshes the colors of every panel.
	 */
	public void refreshColors() {
		for (JPanel panel : panels) {
			((Refreshable)panel).refreshColors();
		}
	}
	
	/**
	 * Shows a panel.
	 * @param enumID identifier of the panel to show
	 */
	public void switchPanel(E enumID) {
		CardLayout cl = (CardLayout)this.getLayout();
		cl.show(this, enumID.name());
	}

	/**
	 * Implements the Refreshable refreshLanguage method, refreshes the language of every panel.
	 */
	@Override
	public void refreshLanguage() {
		for (JPanel panel : panels) {
			((Refreshable)panel).refreshLanguage();
		}
	}
}
