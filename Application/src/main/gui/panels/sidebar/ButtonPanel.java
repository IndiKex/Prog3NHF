package main.gui.panels.sidebar;

import java.awt.Dimension;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.swing.Box;
import javax.swing.BoxLayout;

import main.gui.Window;
import main.gui.panels.util.InvisibleJPanel;

/**
 * Panel that holds the buttons of the sidebar.
 */
public class ButtonPanel extends InvisibleJPanel {
	Dimension preferredSize;
	
	private List<SideBarButton> buttons = new ArrayList<>();
	
	/**
	 * Creates the panel.
	 * @param window the window of the sidebar
	 * @param preferredSize the preferred size of the panel
	 */
	public ButtonPanel(Window window, Dimension preferredSize) {
		this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		this.preferredSize = preferredSize;
		
		this.setOpaque(false);
	}
	
	/**
	 * Implements the Refreshable refreshColors method, refreshes the colors of the buttons.
	 */
	public void refreshColors() {
		for (SideBarButton button : buttons) {
			button.refreshColors();
		}
	}
	
	/**
	 * Adds buttons to the panel, evenly spread.
	 * @param paths the files of the icons of the buttons
	 * @param onClickFunctions what functions to run when the buttons are clicked
	 */
	public void addButtons(List<File> paths, List<Runnable> onClickFunctions) {
		int buttonSize = (int)(preferredSize.width * 0.8);
		
		int padding = 0;
		if (paths.size() > 1)
			padding = (preferredSize.height - buttonSize * paths.size()) / (paths.size() - 1);
		
		for (int i = 0; i < paths.size(); i++) {
			SideBarButton button = new SideBarButton(paths.get(i), onClickFunctions.get(i), buttonSize);
			buttons.add(button);
			this.add(button);
			
			if (i < paths.size() - 1) {
				this.add(Box.createRigidArea(new Dimension(0, padding))); // distance between buttons
			}
		}
	}
	
	/**
	 * @return the preferred size of the panel
	 */
	@Override
	public Dimension getPreferredSize() {
		return preferredSize;
	}
	
}
