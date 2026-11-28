package main.gui.panels.main.menu.sidepanels.user;

import java.awt.BorderLayout;
import java.awt.Component;

import main.gui.RequestSender;
import main.gui.panels.util.InvisibleJPanel;
import main.gui.panels.util.Refreshable;

/**
 * Side panel of the user menu. Shows the panel for a logged in or a logged out user.
 */
public class UserMenuPanel extends InvisibleJPanel implements Refreshable {
	private boolean loggedIn = false;
	
	private LoggedInUserMenuPanel loggedInPanel;
	private LoggedOutUserMenuPanel loggedOutPanel; 
	
	/**
	 * Creates the panel.
	 */
	public UserMenuPanel() {
		this.setLayout(new BorderLayout());
		
		if (RequestSender.username != null) {
			loggedIn = true;
		} else {
			loggedIn = false;
		}
		
		reInitPanel();
	}
	
	/**
	 * Switches between the logged in and the logged out panels.
	 * @param newLoggedIn true if the user is logged in
	 */
	public void switchPanel(boolean newLoggedIn) {
		if (loggedIn == newLoggedIn) {
			return;
		}
		loggedIn = newLoggedIn;
		
		reInitPanel();
		
	}
	
	/**
	 * Recreates the panel that is shown.
	 */
	public void reInitPanel() {
		
		if (this.contains(loggedInPanel)) this.remove(loggedInPanel);
		if (this.contains(loggedOutPanel)) this.remove(loggedOutPanel);
		
		if (loggedIn) {
			initLoggedIn();
			this.add(loggedInPanel);
		} else {
			initLoggedOut();
			this.add(loggedOutPanel);
		}
		
		this.revalidate();
		this.repaint();
	} 	
	
	/**
	 * Initializes the panel of a logged in user.
	 */
	public void initLoggedIn() {
		loggedInPanel = new LoggedInUserMenuPanel(() -> {switchPanel(false);});
	}
	
	/**
	 * Initializes the panel of a logged out user.
	 */
	public void initLoggedOut() {
		loggedOutPanel = new LoggedOutUserMenuPanel(() -> {switchPanel(true);});
	}
	
	/**
	 * Checks if a component is on the panel.
	 * @param component the component to look for
	 * @return true if the component is on the panel
	 */
	private boolean contains(Component component) {
		for (int i = 0; i < this.getComponents().length; i++) {
			if (component == this.getComponent(i)) {
				return true;
			}
		}
		return false;
	}
	
	/**
	 * Implements the Refreshable refreshColors method, recreates the panel.
	 */
	public void refreshColors() {
		reInitPanel();
	}

	/**
	 * Implements the Refreshable refreshLanguage method, recreates the panel.
	 */
	@Override
	public void refreshLanguage() {
		reInitPanel();
	}
}
