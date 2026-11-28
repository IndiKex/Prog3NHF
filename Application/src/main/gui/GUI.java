package main.gui;

import main.backend.Backend;

/**
 * Interface that defines a GUI to the outside.
 */
public interface GUI {
	/**
	 * Initializes the gui.
	 * @param backend which backend to use when sending requests
	 * @param onExitFunction what function to run when the application is closed 
	 */
	public void initialize(Backend backend, Runnable onExitFunction);
	
	/**
	 * Starts the gui, shows the window.
	 */
	public void start();
	
	/**
	 * Runs when the window is closed.
	 */
	public void close();
}
