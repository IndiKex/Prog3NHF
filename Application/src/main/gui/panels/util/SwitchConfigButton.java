package main.gui.panels.util;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.SwingConstants;

import main.gui.Window;
import main.gui.config.theme.Theme;


/**
 * Button of a config panel. Has an icon and a text, and it is highlighted when it is chosen.
 */
public class SwitchConfigButton extends JButton implements Refreshable {
	private boolean chosen = false;
	private ImageIcon baseIcon;
	private ImageIcon chosenIcon;
	private Dimension buttonSize;
	private File iconFile;
	
	/**
	 * Creates the button.
	 * @param text the text of the button
	 * @param iconFile the file of the icon
	 * @param onClickFunction what function to run when the button is clicked
	 * @param buttonSize the size of the button
	 */
	public SwitchConfigButton(String text, File iconFile, Runnable onClickFunction, Dimension buttonSize) {
		this.buttonSize = buttonSize;
		this.iconFile = iconFile;
		
		this.setMaximumSize(buttonSize);
		this.setPreferredSize(buttonSize);
		this.setMinimumSize(buttonSize);
		this.setAlignmentX(Component.CENTER_ALIGNMENT);
		this.setHorizontalAlignment(SwingConstants.LEFT);
		
		//this.setBackground(Window.getConfig().theme.secondaryColor);
		
		Dimension iconSize = new Dimension((int)(buttonSize.getHeight() * 0.8), (int)(buttonSize.getHeight() * 0.8));
		
		Theme theme = Window.getConfig().theme;
		ImageIcon baseIconDefault = Theme.recolorIcon(new ImageIcon(iconFile.getPath()), theme.buttonColor);
		ImageIcon hoverIconDefault = Theme.recolorIcon(new ImageIcon(iconFile.getPath()), theme.buttonHoverColor);
		ImageIcon clickIconDefault = Theme.recolorIcon(new ImageIcon(iconFile.getPath()), theme.buttonClickColor);
		
		ImageIcon baseResized = Theme.resizeIcon(baseIconDefault, (int)(iconSize.getWidth() * 0.8), (int)(iconSize.getHeight() * 0.8));
		ImageIcon chosenResized = Theme.resizeIcon(baseIconDefault, (int)iconSize.getWidth(), (int)iconSize.getHeight());
		ImageIcon hoverResized = Theme.resizeIcon(hoverIconDefault, (int)iconSize.getWidth(), (int)iconSize.getHeight());
		ImageIcon clickResized = Theme.resizeIcon(clickIconDefault, (int)iconSize.getWidth(), (int)iconSize.getHeight());
		
		baseIcon = Theme.drawOnFixCanvas(baseResized, (int)(iconSize.getWidth() * 0.1), (int)(iconSize.getHeight() * 0.1), (int)iconSize.getWidth(), (int)iconSize.getHeight());
		chosenIcon = chosenResized;
		
		//this.setIcon(drawOnFixCanvas(baseIcon, (int)(buttonSize * 0.1), (int)(buttonSize * 0.1), buttonSize, buttonSize));
		this.setIcon(baseIcon);
		this.setRolloverIcon(hoverResized);
		this.setPressedIcon(clickResized);
		
		this.setBorderPainted(false);
		this.setContentAreaFilled(false);
		this.setFocusPainted(false);
		
		this.setText(text);
		this.setFont(new Font("Arial", Font.PLAIN, 20));
		this.setForeground(theme.textColor);
		
		this.setIconTextGap((int)(baseIcon.getIconWidth() * 0.25));
		
		addClickFunction(onClickFunction);
		addHoverListener();
	}
	
	/**
	 * Implements the Refreshable refreshColors method, recolors the icons and the text.
	 */
	public void refreshColors() {
		Dimension iconSize = new Dimension((int)(buttonSize.getHeight() * 0.8), (int)(buttonSize.getHeight() * 0.8));
		
		Theme theme = Window.getConfig().theme;
		ImageIcon baseIconDefault = Theme.recolorIcon(new ImageIcon(iconFile.getPath()), theme.buttonColor);
		ImageIcon hoverIconDefault = Theme.recolorIcon(new ImageIcon(iconFile.getPath()), theme.buttonHoverColor);
		ImageIcon clickIconDefault = Theme.recolorIcon(new ImageIcon(iconFile.getPath()), theme.buttonClickColor);
		
		ImageIcon baseResized = Theme.resizeIcon(baseIconDefault, (int)(iconSize.getWidth() * 0.8), (int)(iconSize.getHeight() * 0.8));
		ImageIcon chosenResized = Theme.resizeIcon(baseIconDefault, (int)iconSize.getWidth(), (int)iconSize.getHeight());
		ImageIcon hoverResized = Theme.resizeIcon(hoverIconDefault, (int)iconSize.getWidth(), (int)iconSize.getHeight());
		ImageIcon clickResized = Theme.resizeIcon(clickIconDefault, (int)iconSize.getWidth(), (int)iconSize.getHeight());
		
		baseIcon = Theme.drawOnFixCanvas(baseResized, (int)(iconSize.getWidth() * 0.1), (int)(iconSize.getHeight() * 0.1), (int)iconSize.getWidth(), (int)iconSize.getHeight());
		chosenIcon = chosenResized;
		
		//this.setIcon(drawOnFixCanvas(baseIcon, (int)(buttonSize * 0.1), (int)(buttonSize * 0.1), buttonSize, buttonSize));
		this.setIcon(baseIcon);
		this.setRolloverIcon(hoverResized);
		this.setPressedIcon(clickResized);
		
		this.setForeground(theme.textColor);
	}
	
	/**
	 * Sets the function to run when the button is clicked.
	 * @param onClickFunction the function to run
	 */
	private void addClickFunction(Runnable onClickFunction) {
		this.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent event) {
				onClickFunction.run();
			}
		});
	}
	
	/**
	 * Adds the listener that makes the icon bigger when the mouse is over the button.
	 */
	private void addHoverListener() {
		this.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				setIconTextGap((int)(chosenIcon.getIconWidth() * 0.25));
			}
			
			@Override
            public void mouseExited(MouseEvent e) {
				if (!chosen) {
					setIconTextGap((int)(baseIcon.getIconWidth() * 0.1));
				}
            }
		});
	}
	
	/**
	 * Sets the chosen attribute of the object
	 * @param chosen
	 */
	public void setChosen(boolean chosen) {
		this.chosen = chosen;
	}
	
	/**
	 * Updates the icon and the gap of the button to show if it is chosen.
	 */
	public void updateChosen() {
		if (chosen) {
			this.setIcon(chosenIcon);
			this.setIconTextGap((int)(chosenIcon.getIconWidth() * 0.25));
		} else {
			this.setIcon(baseIcon);
			this.setIconTextGap((int)(baseIcon.getIconWidth() * 0.1));
		}
	}

	/**
	 * Implements the Refreshable refreshLanguage method, there is nothing to refresh.
	 */
	@Override
	public void refreshLanguage() {
		// TODO Auto-generated method stub
		
	}
	
	
	
	
}
