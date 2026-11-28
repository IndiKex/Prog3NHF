package main.gui.panels.main.menu.sidepanels.user;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import main.comm.asnwer.UserAuthAnswer;
import main.comm.request.UserAuthRequest;
import main.gui.RequestSender;
import main.gui.Window;
import main.gui.config.lang.Language;
import main.gui.config.theme.Theme;
import main.gui.panels.util.TextButton;
import main.gui.panels.util.TextField;
import main.gui.panels.util.WrongLabel;

/**
 * Panel for logging in.
 */
public class LoginPanel extends JPanel {
	private JButton loginButton;
	private TextField usernameField;
	private TextField passwordField;
	private JLabel wrongLabel;
	private JPanel buttonPanel;
	
	private Runnable onLoginFunction;
	
	/**
	 * Creates the panel.
	 * @param onLoginFunction what function to run when the login was successful
	 */
	public LoginPanel(Runnable onLoginFunction) {
		this.onLoginFunction = onLoginFunction;
		
		this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		this.setOpaque(false);
		
		Dimension textFieldSize = new Dimension(200, 40);
		
		Language lang = Window.getConfig().language;
		
		usernameField = new TextField(50);
		usernameField.setPlaceholderText(lang.get("menuSideUserLoginTextfieldUsername"));
		usernameField.setMaximumSize(textFieldSize);
		usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		passwordField = new TextField(50);
		passwordField.setPlaceholderText(lang.get("menuSideUserLoginTextfieldPassword"));
		passwordField.setMaximumSize(textFieldSize);
		passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		initButtonPanel();
		
		Dimension rigidAreaSize = new Dimension(this.getWidth(), 20);
		
		this.add(Box.createRigidArea(rigidAreaSize));
		this.add(usernameField);
		this.add(Box.createRigidArea(rigidAreaSize));
		this.add(passwordField);
		this.add(Box.createRigidArea(rigidAreaSize));
		this.add(buttonPanel);
	}
	
	/**
	 * Initializes the panel of the login button and the warning label.
	 */
	private void initButtonPanel() {
		Theme theme = Window.getConfig().theme;
		Language lang = Window.getConfig().language;
		
		buttonPanel = new JPanel();
		buttonPanel.setOpaque(false);
		buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
		buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
		buttonPanel.setOpaque(false);
		
		loginButton = new TextButton();
		String text = lang.get("menuSideUserLoginButtonLogin");
		loginButton.setText(text);
		Dimension loginButtonSize = new Dimension(text.length() * 15, 40);
		loginButton.setMaximumSize(loginButtonSize);
		
		addListener();
		
		wrongLabel = new WrongLabel(lang.get("menuSideUserLoginWarningWrongAuthData"));
		wrongLabel.setForeground(theme.warningColor);
		wrongLabel.setVisible(false);
		
		buttonPanel.add(loginButton);
		buttonPanel.add(Box.createRigidArea(new Dimension(10, 10)));
		buttonPanel.add(wrongLabel);
	}
	
	/**
	 * Adds the listener to the login button.
	 */
	private void addListener() {
		loginButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent event) {
				wrongLabel.setVisible(false);
				try {
					handleLogin();
				} catch (LoginException e) {
					handleError(e);
				} catch (EmptyFieldException e) {
					handleError(e);
				}
			}
		});
	}
	
	/**
	 * Shows the warning of wrong authentication data.
	 * @param e the exception that happened
	 */
	private void handleError(LoginException e) {
		Language lang = Window.getConfig().language;
		wrongLabel.setText(lang.get("menuSideUserLoginWarningWrongAuthData"));
		wrongLabel.setVisible(true);
	}
	
	/**
	 * Shows the warning of empty fields.
	 * @param e the exception that happened
	 */
	private void handleError(EmptyFieldException e) {
		Language lang = Window.getConfig().language;
		wrongLabel.setText(lang.get("menuSideUserLoginWarningEmptyFields"));
		wrongLabel.setVisible(true);
	}
	
	/**
	 * Tries to log in with the given data. Fails with an exception if a field is empty or the data is wrong. Runs the login function on success.
	 */
	private void handleLogin() throws LoginException, EmptyFieldException {
		if (usernameField.getText().isEmpty() || passwordField.getText().isEmpty()) {
			throw new EmptyFieldException();
		}
		
		UserAuthAnswer answer = sendRequest();
		if (!answer.successful) {
			throw new LoginException();
		}
		
		RequestSender.username = answer.username;
		onLoginFunction.run();
	}
	
	/**
	 * Sends an authentication request with the given data.
	 * @return the answer to the request
	 */
	private UserAuthAnswer sendRequest(){
		String username = this.usernameField.getText();
		String password = this.passwordField.getText();
		
		return (UserAuthAnswer)RequestSender.sendRequest(new UserAuthRequest(username, password));
	}
	
	/**
	 * Exception that is thrown when the authentication data is wrong.
	 */
	private class LoginException extends Exception {}
	/**
	 * Exception that is thrown when a field is empty.
	 */
	private class EmptyFieldException extends Exception {}
}
