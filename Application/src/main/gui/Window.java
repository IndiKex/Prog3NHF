package main.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import javax.swing.JFrame;
import javax.swing.JPanel;

import main.backend.Backend;
import main.gui.config.Config;
import main.gui.enums.MainPanels;
import main.gui.panels.main.MainPanelContainer;
import main.gui.panels.main.menu.MenuSideMenus;
import main.gui.panels.sidebar.SideBarPanel;
import main.gui.panels.util.InvisibleJPanel;
import main.gui.panels.util.Refreshable;

/**
 * Class that implements the GUI interface.
 */
public class Window implements GUI, Refreshable {
	private static Window _instance;
	
	private MainPanels currentMainPanelID = MainPanels.MAP;
	private SideBarPanel sideBarPanel;
	private JPanel mainPanelContainerHolder;
	private MainPanelContainer mainPanelContainer;
	
	private static Config config;
	
	private JFrame mainFrame;
	
	/**
	 * @return currently active Config class of the Window class
	 */
	public static Config getConfig() {
		return config;
	}
	
	/**
	 * Implements the Refreshable refreshColors method
	 */
	public void refreshColors() {
		mainFrame.setBackground(config.theme.gradientSecondColor);
		mainFrame.getContentPane().setBackground(config.theme.gradientSecondColor);
		sideBarPanel.refreshColors();
		mainPanelContainer.refreshColors();
	}
	
	/**
	 * Implements the Refreshable refreshLanguage method
	 */
	public void refreshLanguage() {
		mainPanelContainerHolder.removeAll();
		this.initializeMainPanels();
		mainPanelContainer.setMenuPanelEnumValue(MenuSideMenus.SETTINGS);
		mainPanelContainerHolder.revalidate();
		mainPanelContainerHolder.repaint();
	}
	
	/**
	 * @return the only working window in the whole a program
	 */
	public static Window get_instance() {
		if (_instance == null)
			_instance = new Window();
		return _instance;
	}
	
	/**
	 * Initializes the window, reads the config file and initializes panels.
	 */
	public void initialize(Backend backend, Runnable onExitFunction) {
		try {
			if (Config.configFile.exists()) {
				ObjectInputStream in = new ObjectInputStream(new FileInputStream(Config.configFile));
				config = (Config) in.readObject();
				in.close();
			} else {
				config = new Config();
			}
		} catch (IOException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		RequestSender.backend = backend;
		mainFrame = new JFrame("MAVEnd");
		mainFrame.setSize(new Dimension(1280, 720));
		mainFrame.setResizable(false);
		
		
		addFunctionToClose(onExitFunction);
		
		initializePanels();
		
		refreshColors();
	}
	
	/**
	 * Starts the window, shows the frame
	 */
	public void start() {
		mainFrame.setVisible(true);
	}
	
	/**
	 * Closes the program, saves config file.
	 */
	public void close() {
		try {
			ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(Config.configFile));
			out.writeObject(config);
			out.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Sets the given function to run when the window closes.
	 * @param onExitFunction the function to run
	 */
	private void addFunctionToClose(Runnable onExitFunction) {
		mainFrame.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				close();
				onExitFunction.run();
			}
		});
	}
	
	/**
	 * Initializes the panels recirsively. Sidebar panel, then main panels.
	 */
	private void initializePanels() {
		initializeSideBarPanel();
		
		mainPanelContainerHolder = new InvisibleJPanel();
		mainPanelContainerHolder.setLayout(new BorderLayout());
		initializeMainPanels();
		mainFrame.add(mainPanelContainerHolder, BorderLayout.CENTER);
	}
	
	/**
	 * Initializes the sidebar panel.
	 */
	private void initializeSideBarPanel() {
		sideBarPanel = new SideBarPanel(this);
		sideBarPanel.setChosenPanel(currentMainPanelID);
		mainFrame.add(sideBarPanel, BorderLayout.WEST);
		
	}
	
	/**
	 * Initializes the main panel container.
	 */
	private void initializeMainPanels() {
		mainPanelContainer = new MainPanelContainer();
		mainPanelContainer.switchPanel(currentMainPanelID);
		mainPanelContainerHolder.add(mainPanelContainer);
	}
	
	/**
	 * Switches the main panel to the chosen one.
	 */
	public void updateMainPanels() {
		if (currentMainPanelID.equals(sideBarPanel.getChosenPanel())) {
			return;
		}
		
		currentMainPanelID = sideBarPanel.getChosenPanel();
		mainPanelContainer.switchPanel(currentMainPanelID);
		System.out.println("Main panel changed to " + sideBarPanel.getChosenPanel());
	}
}
