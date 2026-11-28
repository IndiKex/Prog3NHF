package main.gui.panels.main.menu.sidepanels.user;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;

import main.comm.asnwer.UserChangePasswordAnswer;
import main.comm.request.UserChangePasswordRequest;
import main.gui.RequestSender;
import main.gui.Window;
import main.gui.config.lang.Language;
import main.gui.config.theme.Theme;
import main.gui.panels.util.InvisibleJPanel;
import main.gui.panels.util.Refreshable;
import main.gui.panels.util.TextButton;
import main.gui.panels.util.TextField;
import main.gui.panels.util.WrongLabel;

/**
 * Panel for changing the password. Pressing the button shows the text field, pressing it again changes the password.
 */
public class NewPasswordPanel extends InvisibleJPanel implements Refreshable {
	private JButton passwordButton;
	private TextField passwordTextfield;
	private JLabel wrongLabel;
	private boolean pressed = false;
	
	/**
	 * Creates the panel.
	 * @param buttonSize the size of the button
	 */
	public NewPasswordPanel(Dimension buttonSize) {
		this.setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
		this.setAlignmentX(Component.LEFT_ALIGNMENT);

		Language lang = Window.getConfig().language;
		Theme theme = Window.getConfig().theme;
		
		String newPasswordButtonLabel = lang.get("menuSideUserButtonNewPassword");
		passwordButton = new TextButton();
		passwordButton.setText(newPasswordButtonLabel);
		passwordButton.setMinimumSize(buttonSize);
		passwordButton.setPreferredSize(buttonSize);
		passwordButton.setMaximumSize(buttonSize);
		passwordButton.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		addListener();
		
		Dimension textfieldSize = new Dimension(200, 40);
		
		String passwordTextfieldLabel = lang.get("menuSideUserTextfieldNewPassword");
		passwordTextfield = new TextField(50);
		passwordTextfield.setPlaceholderText(passwordTextfieldLabel);
		passwordTextfield.setMaximumSize(textfieldSize);
		passwordTextfield.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		wrongLabel = new WrongLabel("");
		wrongLabel.setForeground(theme.warningColor);
		wrongLabel.setOpaque(false);
		wrongLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		this.add(passwordButton);
		this.add(Box.createRigidArea(new Dimension(10, 0)));
		this.add(passwordTextfield);
		this.add(Box.createRigidArea(new Dimension(10, 0)));
		this.add(wrongLabel);
		
		updatePasswordTextfield();
	}
	
	/**
	 * Shows or hides the text field of the password depending on the button being pressed.
	 */
	private void updatePasswordTextfield() {
		if (pressed) {
			passwordTextfield.setVisible(true);
		} else {
			passwordTextfield.setVisible(false);
			wrongLabel.setVisible(false);
		}
		
		revalidate();
		repaint();
	}
	
	/**
	 * Adds the listener to the button.
	 */
	private void addListener() {
		passwordButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent event) {
				if (pressed) {
					try {
						wrongLabel.setVisible(false);
						handleChangePassword();
						pressed = false;
					} catch (EmptyFieldException e) {
						handleError(e);
					} catch (SamePasswordException e) {
						handleError(e);
					}
				} else {
					pressed = true;
				}
				updatePasswordTextfield();
			}
		});
	}
	
	/**
	 * Shows the warning of an empty field.
	 * @param e the exception that happened
	 */
	private void handleError(EmptyFieldException e) {
		Language lang = Window.getConfig().language;
		wrongLabel.setText(lang.get("menuSideUserNewPasswordWarningEmptyField"));
		wrongLabel.setVisible(true);
	}
	
	/**
	 * Shows the warning of the new password being the same as the old.
	 * @param e the exception that happened
	 */
	private void handleError(SamePasswordException e) {
		Language lang = Window.getConfig().language;
		wrongLabel.setText(lang.get("menuSideUserNewPasswordWarningSamePassword"));
		wrongLabel.setVisible(true);
	}
	
	/**
	 * Tries to change the password. Fails with an exception if the field is empty or the new password is the same as the old.
	 */
	private void handleChangePassword() throws SamePasswordException, EmptyFieldException {
		if (passwordTextfield.getText().isEmpty()) {
			throw new EmptyFieldException();
		}
		
		UserChangePasswordAnswer answer = sendRequest();
		if (!answer.successful) {
			throw new SamePasswordException();
		}
	}
	
	/**
	 * Sends a password change request with the new password.
	 * @return the answer to the request
	 */
	private UserChangePasswordAnswer sendRequest() {
		String newPassword = passwordTextfield.getText();
		
		return (UserChangePasswordAnswer) RequestSender.sendRequest(new UserChangePasswordRequest(RequestSender.username, newPassword));
	}
	
	/**
	 * Exception that is thrown when the new password is the same as the old.
	 */
	private class SamePasswordException extends Exception {}
	/**
	 * Exception that is thrown when the field is empty.
	 */
	private class EmptyFieldException extends Exception {}
	
	/**
	 * Implements the Refreshable refreshColors method, there is nothing to refresh.
	 */
	@Override
	public void refreshColors() {
		
	}

	/**
	 * Implements the Refreshable refreshLanguage method, updates the texts and hides the warning.
	 */
	@Override
	public void refreshLanguage() {
		Language lang = Window.getConfig().language;
		
		String newPasswordButtonLabel = lang.get("menuSideUserButtonNewPassword");
		passwordButton.setText(newPasswordButtonLabel);
		
		String passwordTextfieldLabel = lang.get("menuSideUserTextfieldNewPassword");
		passwordTextfield.setPlaceholderText(passwordTextfieldLabel);
		
		wrongLabel.setVisible(false);
	}
}
