package main.gui.panels.util;

import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

/**
 * Config panel that holds buttons, one of which is chosen. The buttons are identified by the values of an enum.
 */
public class SwitchConfigPanel<E extends Enum<E>> extends VisibleJPanel {
	private E enumValue;
	
	private Dimension panelSize = new Dimension(275, 720);
	
	private JPanel buttonPanel;
	private List<SwitchConfigButton> buttons;
	
	private Runnable onChooseFunction;
	private List<String> buttonTexts;
	private List<File> iconFiles;
	private List<E> buttonEnumValues;
	
	/**
	 * Creates the panel.
	 * @param initEnumValue the value that is chosen at the start
	 * @param onChooseFunction what function to run when a button is chosen
	 * @param buttonTexts the texts of the buttons
	 * @param iconFiles the files of the icons of the buttons
	 * @param buttonEnumValues the values that belong to the buttons
	 */
	public SwitchConfigPanel(E initEnumValue, Runnable onChooseFunction, List<String> buttonTexts, List<File> iconFiles, List<E> buttonEnumValues) {
		this.onChooseFunction = onChooseFunction;
		this.buttonTexts = buttonTexts;
		this.iconFiles = iconFiles;
		this.buttonEnumValues = buttonEnumValues;
		this.enumValue = initEnumValue;
		
		this.setPreferredSize(panelSize);
		this.setMaximumSize(panelSize);
		this.setMinimumSize(panelSize);
		
		this.setLayout(new GridBagLayout());
		
		initializeButtons();
	}
	
	/**
	 * Initializes the panel of the buttons.
	 */
	private void initializeButtons() {
		buttonPanel = new JPanel();
		
		Dimension buttonPanelSize = new Dimension((int)(panelSize.getWidth() * 0.9), 250);
		
		buttonPanel.setPreferredSize(buttonPanelSize);
		buttonPanel.setMaximumSize(buttonPanelSize);
		buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
		buttonPanel.setOpaque(false);
		
		Dimension buttonSize = new Dimension((int)(buttonPanelSize.getWidth()), 70);
		
		ArrayList<Runnable> onClickFunctions = new ArrayList<>();
		onClickFunctions.ensureCapacity(buttonEnumValues.size());
		
		for (E buttonEnumValue : buttonEnumValues) {
			onClickFunctions.add(() -> {
				setEnumValue(buttonEnumValue);
				updateButtons();
				onChooseFunction.run();
			});
		}
		
		addButtons(buttonPanelSize, buttonSize, buttonTexts, iconFiles, onClickFunctions);
		updateButtons();
		
		this.add(buttonPanel);
	}
	
	/**
	 * Adds the buttons to the panel, evenly spread.
	 * @param buttonPanelSize the size of the panel of the buttons
	 * @param buttonSize the size of a button
	 * @param buttonTexts the texts of the buttons
	 * @param iconFiles the files of the icons of the buttons
	 * @param onClickFunctions what functions to run when the buttons are clicked
	 */
	private void addButtons(Dimension buttonPanelSize, Dimension buttonSize, List<String> buttonTexts, List<File> iconFiles, List<Runnable> onClickFunctions) {
		buttons = new ArrayList<>();
		
		int padding = 0;
		if (iconFiles.size() > 1) {
			padding = (int)(buttonPanelSize.getHeight() - buttonSize.getHeight() * iconFiles.size()) / (iconFiles.size() - 1);
		}
		
		for (int i = 0; i < iconFiles.size(); i++) {
			SwitchConfigButton button = new SwitchConfigButton(buttonTexts.get(i), iconFiles.get(i), onClickFunctions.get(i), buttonSize);
			buttonPanel.add(button);
			buttons.add(button);
			
			if (i < iconFiles.size() - 1) {
				buttonPanel.add(Box.createRigidArea(new Dimension((int)buttonPanelSize.getWidth(), padding)));
			}
		}
	}
	
	/**
	 * Shows only the button of the chosen value as chosen.
	 */
	private void updateButtons() {
		for (SwitchConfigButton button : buttons) {
			if (buttons.get(buttonEnumValues.indexOf(enumValue)) == button) {
				button.setChosen(true);
			} else {
				button.setChosen(false);
			}
			
			button.updateChosen();
		}
	}
	
	/**
	 * Sets the chosen value and updates the buttons.
	 * @param sideMenu the value to choose
	 */
	public void setEnumValue(E sideMenu) {
		this.enumValue = sideMenu;
		updateButtons();
	}
	
	/**
	 * @return the chosen value
	 */
	public E getEnumValue() {
		return enumValue;
	}
	
	/**
	 * Implements the Refreshable refreshColors method, refreshes the colors of the buttons.
	 */
	public void refreshColors() {
		super.refreshColors();
		
		for (JButton button : buttons) {
			Refreshable refreshableButton = (Refreshable) button;
			refreshableButton.refreshColors();
		}
	}
	
	/**
	 * Sets the texts of the buttons. They are shown after the language is refreshed.
	 * @param buttonTexts the new texts of the buttons
	 */
	public void setButtonTexts(List<String> buttonTexts) {
		this.buttonTexts = buttonTexts;
	}
	
	/**
	 * Implements the Refreshable refreshLanguage method, updates the texts of the buttons.
	 */
	@Override
	public void refreshLanguage() {
		for (int i = 0; i < buttons.size(); i++) {
			buttons.get(i).setText(buttonTexts.get(i));
		}
	}
	
}
