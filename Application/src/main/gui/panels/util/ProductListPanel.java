package main.gui.panels.util;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.List;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import main.gui.panels.main.tickets.sidepanels.product_panels.ProductDataPanel;

/**
 * Panel that lists the data panels of products in a scroll pane.
 */
public class ProductListPanel extends VisibleJPanel implements Refreshable {
	private List<ProductDataPanel> dataPanels = new ArrayList<>();
	private JPanel dataHolderPanel;
	private JScrollPane scrollPane;
	
	protected VisibleJLabel emptyListText;
	private JPanel emptyListTextPanel;
	
	/**
	 * Creates the panel.
	 */
	public ProductListPanel() {
		initPanels();
	}
	
	/**
	 * Removes everything from the list.
	 */
	protected void clearPanel() {
		dataHolderPanel.removeAll();
	}
	
	/**
	 * Adds a panel to the list.
	 * @param panel the panel to add
	 */
	protected void addToDataHolderPanel(JPanel panel) {
		dataHolderPanel.add(panel);
	}
	
	/**
	 * Adds the data panel of a product to the list.
	 * @param dataPanel the panel to add
	 */
	protected void addProductDataPanel(ProductDataPanel dataPanel) {
		dataHolderPanel.add(dataPanel);
		dataPanels.add(dataPanel);
	}
	
	/**
	 * Adds the data panel of a product to a panel that holds it. The holder panel has to be added to the list separately.
	 * @param holderPanel the panel that holds the data panel
	 * @param dataPanel the panel to add
	 */
	protected void addProductDataPanel(JPanel holderPanel, ProductDataPanel dataPanel) {
		holderPanel.add(dataPanel);
		dataPanels.add(dataPanel);
	}
	
	/**
	 * Adds the text that is shown for an empty list.
	 */
	protected void addEmptyListText() {
		dataHolderPanel.add(emptyListTextPanel);
	}
	
	/**
	 * Initializes the scroll pane and the panel of the empty list text.
	 */
	private void initPanels() {
		dataHolderPanel = new InvisibleJPanel();
		dataHolderPanel.setLayout(new BoxLayout(dataHolderPanel, BoxLayout.Y_AXIS));
		
		scrollPane = new VisibleJScrollPane(dataHolderPanel);
		scrollPane.setPreferredSize(this.getSize());
		
		this.setLayout(new BorderLayout());
		this.add(scrollPane, BorderLayout.CENTER);
		
		
		emptyListTextPanel = new InvisibleJPanel();
		emptyListTextPanel.setLayout(new BoxLayout(emptyListTextPanel, BoxLayout.Y_AXIS));
		emptyListTextPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
		emptyListText = new VisibleJLabel("");
		emptyListText.setAlignmentX(Component.CENTER_ALIGNMENT);
		emptyListTextPanel.add(Box.createRigidArea(new Dimension(0, 30)));
		emptyListTextPanel.add(emptyListText);
	}
	
	/**
	 * Implements the Refreshable refreshColors method, refreshes the colors of the data panels and the empty list text.
	 */
	public void refreshColors() {
		super.refreshColors();
		
		for (ProductDataPanel panel : dataPanels) {
			panel.refreshColors();
		}
		emptyListText.refreshColors();
	}
}
