package main.gui.panels.util;

import java.awt.Font;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

import javax.swing.BorderFactory;
import javax.swing.JTextField;
import javax.swing.border.Border;

import main.gui.Window;
import main.gui.config.theme.Theme;

/**
 * Text field with a placeholder text. The placeholder is shown while the field is empty and does not have focus.
 */
public class TextField extends JTextField implements Refreshable {
	private String placeholder = "";
	private boolean usesPlaceholder = true;
	boolean changingColor = false;
	
	/**
	 * @return changingColor attribute of the object
	 */
	public boolean isChangingColor() {
		return changingColor;
	}

	/**
	 * Creates the text field.
	 * @param n the number of columns of the field
	 */
	public TextField(int n) {
		super(n);
		
		Font font = new Font("Arial", Font.PLAIN, 20);
		this.setFont(font);

		refreshColors();
		
		addListener();
	}
	
	/**
	 * Gets the text of the field.
	 * @return the text, empty if the placeholder is shown
	 */
	public String getText() {
		if (usesPlaceholder || super.getText().isEmpty()) {
			return "";
		}
		return super.getText();
	}
	
	/**
	 * Sets the text of the field.
	 * @param s the new text
	 */
	public void setText(String s) {
		super.setText(s);
		usesPlaceholder = s.isEmpty() || s.equals(placeholder);
		updateForeground();
	}
	
	/**
	 * Sets the placeholder text.
	 * @param placeholder the text to show while the field is empty
	 */
	public void setPlaceholderText(String placeholder) {
		this.placeholder = placeholder;
		updateForeground();
	}
	
	/**
	 * Implements the Refreshable refreshColors method
	 */
	public void refreshColors() {
		Theme theme = Window.getConfig().theme;
		
		this.setBackground(theme.baseColor);
		updateForegroundColors();
		
		Border border = BorderFactory.createLineBorder(theme.secondaryColor, 3);
		this.setBorder(border);
		
	}
	
	/**
	 * Sets the color of the text, the placeholder has a different color.
	 */
	private void updateForegroundColors() {
		Theme theme = Window.getConfig().theme;
		
		if (usesPlaceholder) {
			this.setForeground(theme.placeholderTextColor);
		} else {
			this.setForeground(theme.textColor);
		}
	}
	
	/**
	 * Updates the color of the text and the shown text to match if the placeholder is shown.
	 */
	private void updateForeground() {
		Theme theme = Window.getConfig().theme;
		
		if (usesPlaceholder) {
			this.setForeground(theme.placeholderTextColor);
			super.setText(placeholder);
		} else {
			this.setForeground(theme.textColor);
			if (super.getText().equals(placeholder))
				super.setText("");
			else
				super.setText(getText());
		}
	}
	
	/**
	 * Adds the focus listener that shows and hides the placeholder.
	 */
	private void addListener() {
		this.addFocusListener(new FocusListener() {
			@Override
			public void focusGained(FocusEvent e) {
				if (usesPlaceholder) {
					usesPlaceholder = false;
					updateForeground();
				}
			}
			
			@Override
			public void focusLost(FocusEvent e) {
				if (!usesPlaceholder && getText().isEmpty()) {
					usesPlaceholder = true;
					updateForeground();
				}
			}
		});
	}

	/**
	 * Implements the Refreshable refreshLanguage method, there is nothing to refresh.
	 */
	@Override
	public void refreshLanguage() {
		// TODO Auto-generated method stub
		
	}
}
