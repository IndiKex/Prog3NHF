package main.gui.panels.main.map;

import java.awt.BorderLayout;

import main.gui.panels.util.InvisibleJPanel;
import main.gui.panels.util.Refreshable;

/**
 * Main panel that holds the map.
 */
public class MapPanel extends InvisibleJPanel implements Refreshable {
	private MapCanvas mapCanvas;
	
	/**
	 * Creates the panel and the canvas of the map.
	 */
	public MapPanel() {
		this.setLayout(new BorderLayout());
		
		mapCanvas = new MapCanvas();
		this.add(mapCanvas, BorderLayout.CENTER);
	}

	/**
	 * Implements the Refreshable refreshColors method, there is nothing to refresh.
	 */
	public void refreshColors() {
		
	}

	/**
	 * Implements the Refreshable refreshLanguage method, there is nothing to refresh.
	 */
	public void refreshLanguage() {
		
	}
}
