package main.gui.panels.main.menu.sidepanels.user;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import main.gui.Window;
import main.gui.config.lang.Language;
import main.gui.panels.util.TextButton;
import main.gui.panels.util.VisibleJPanel;

/**
 * Side panel of the user menu when nobody is logged in. The user can switch between the login and the signup panels.
 */
public class LoggedOutUserMenuPanel extends VisibleJPanel {
	private JPanel buttonPanel;
	private JPanel dataPanel;
	
	private JPanel loginPanel;
	private JPanel signupPanel;

	private Dimension buttonSize = new Dimension(100, 40);
	private JButton loginButton;
	private JButton signupButton;
	
	private boolean loginPanelChosen = true;
	
	private Runnable onLoginFunction;

	/**
	 * Creates the panel.
	 * @param onLoginFunction what function to run when the user logged in or signed up
	 */
	public LoggedOutUserMenuPanel(Runnable onLoginFunction) {
		this.onLoginFunction = onLoginFunction;
		
		this.setLayout(new BorderLayout());
		this.setBorder(new EmptyBorder(120, 50, 0, 0));
		
		addPanels();
	}
	
	/**
	 * Adds the panels, the buttons and the login and signup panels.
	 */
	private void addPanels() {
		addButtonPanel();
		addDataPanel();
	}
	
	/**
	 * Adds the panel of the buttons that switch between login and signup.
	 */
	private void addButtonPanel() {
		buttonPanel = new JPanel();
		buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
		buttonPanel.setOpaque(false);
		

		Language lang = Window.getConfig().language;
		String loginButtonLabel = lang.get("menuSideUserButtonLogin");
		String signupButtonLabel = lang.get("menuSideUserButtonSignup");
		
		int maxLength = Integer.max(loginButtonLabel.length(), signupButtonLabel.length());
		buttonSize.width = maxLength * 15;
		
		initLoginButton(buttonSize);
		initSignupButton(buttonSize);
		
		buttonPanel.add(loginButton);
		buttonPanel.add(Box.createRigidArea(new Dimension(20, buttonSize.height)));
		buttonPanel.add(signupButton);
		
		this.add(buttonPanel, BorderLayout.NORTH);
	}
	
	/**
	 * Initializes the button that shows the login panel.
	 * @param buttonSize the size of the button
	 */
	private void initLoginButton(Dimension buttonSize) {
		Language lang = Window.getConfig().language;
		
		loginButton = new TextButton();
		String loginButtonLabel = lang.get("menuSideUserButtonLogin");
		loginButton.setText(loginButtonLabel);
		loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);
		loginButton.setMaximumSize(buttonSize);
		
		loginButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (!loginPanelChosen) {
					CardLayout cl = (CardLayout) dataPanel.getLayout();
					cl.show(dataPanel, "login");
					loginPanelChosen = true;
				}
			}
		});
	}
	
	/**
	 * Initializes the button that shows the signup panel.
	 * @param buttonSize the size of the button
	 */
	private void initSignupButton(Dimension buttonSize) {
		Language lang = Window.getConfig().language;
		
		signupButton = new TextButton();
		String signupButtonLabel = lang.get("menuSideUserButtonSignup");
		signupButton.setText(signupButtonLabel);
		signupButton.setAlignmentX(Component.LEFT_ALIGNMENT);
		signupButton.setMaximumSize(buttonSize);
		
		signupButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (loginPanelChosen) {
					CardLayout cl = (CardLayout) dataPanel.getLayout();
					cl.show(dataPanel, "signup");
					loginPanelChosen = false;
				}
			}
		});
	}
	
	/**
	 * Adds the panel that holds the login and the signup panels.
	 */
	private void addDataPanel() {
		dataPanel = new JPanel();
		dataPanel.setLayout(new CardLayout());
		dataPanel.setOpaque(false);
		
		initLoginPanel();
		initSignupPanel();
		
		dataPanel.add(loginPanel, "login");
		dataPanel.add(signupPanel, "signup");
		
		this.add(dataPanel);
	}
	
	/**
	 * Initializes the login panel.
	 */
	private void initLoginPanel() {
		loginPanel = new LoginPanel(onLoginFunction);
	}
	
	/**
	 * Initializes the signup panel.
	 */
	private void initSignupPanel() {
		signupPanel = new SignupPanel(onLoginFunction);
	}
	
	/**
	 * Implements the Refreshable refreshLanguage method, updates the texts and the sizes of the buttons.
	 */
	@Override
	public void refreshLanguage() {
		Language lang = Window.getConfig().language;
		
		String loginButtonLabel = lang.get("menuSideUserButtonLogin");
		String signupButtonLabel = lang.get("menuSideUserButtonSignup");
		
		int maxLength = Integer.max(loginButtonLabel.length(), signupButtonLabel.length());
		buttonSize.width = Integer.max(buttonSize.width, maxLength * 15);
		
		signupButton.setMaximumSize(buttonSize);
		loginButton.setMaximumSize(buttonSize);

		loginButton.setText(loginButtonLabel);
		signupButton.setText(signupButtonLabel);
	}
	
}
