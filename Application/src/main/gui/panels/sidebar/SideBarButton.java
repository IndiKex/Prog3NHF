package main.gui.panels.sidebar;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.ImageIcon;
import javax.swing.JButton;

import main.gui.Window;
import main.gui.config.theme.Theme;


/**
 * Button of the sidebar with an icon. The icon gets bigger when the mouse is over it.
 */
public class SideBarButton extends JButton {
	private File iconFile;
	private int buttonSize;
	
	/**
	 * Creates the button.
	 * @param iconFile the file of the icon
	 * @param onClickFunction what function to run when the button is clicked
	 * @param buttonSize the size of the button
	 */
	public SideBarButton(File iconFile, Runnable onClickFunction, int buttonSize) {
		this.buttonSize = buttonSize;
		this.iconFile = iconFile;
		
		this.setMaximumSize(new Dimension(buttonSize, buttonSize));
		this.setPreferredSize(new Dimension(buttonSize, buttonSize));
		this.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		//this.setBackground(Window.getConfig().theme.secondaryColor);
		
		Theme theme = Window.getConfig().theme;
		ImageIcon baseIcon = Theme.recolorIcon(new ImageIcon(iconFile.getPath()), theme.buttonColor);
		ImageIcon hoverIcon = Theme.recolorIcon(new ImageIcon(iconFile.getPath()), theme.buttonHoverColor);
		ImageIcon clickIcon = Theme.recolorIcon(new ImageIcon(iconFile.getPath()), theme.buttonClickColor);
		
		ImageIcon baseResized = Theme.resizeIcon(baseIcon, (int)(buttonSize * 0.8), (int)(buttonSize * 0.8));
		ImageIcon hoverResized = Theme.resizeIcon(hoverIcon, buttonSize, buttonSize);
		ImageIcon clickResized = Theme.resizeIcon(clickIcon, buttonSize, buttonSize);
		
		//this.setIcon(drawOnFixCanvas(baseIcon, (int)(buttonSize * 0.1), (int)(buttonSize * 0.1), buttonSize, buttonSize));
		this.setIcon(Theme.drawOnFixCanvas(baseResized, (int)(buttonSize * 0.1), (int)(buttonSize * 0.1), buttonSize, buttonSize));
		this.setRolloverIcon(hoverResized);
		this.setPressedIcon(clickResized);
		
		this.setBorderPainted(false);
		this.setContentAreaFilled(false);
		this.setFocusPainted(false);
		
		addClickFunction(onClickFunction);
	}
	
	/**
	 * Refreshes the colors of the icons.
	 */
	public void refreshColors() {
		Theme theme = Window.getConfig().theme;
		ImageIcon baseIcon = Theme.recolorIcon(new ImageIcon(iconFile.getPath()), theme.buttonColor);
		ImageIcon hoverIcon = Theme.recolorIcon(new ImageIcon(iconFile.getPath()), theme.buttonHoverColor);
		ImageIcon clickIcon = Theme.recolorIcon(new ImageIcon(iconFile.getPath()), theme.buttonClickColor);
		
		ImageIcon baseResized = Theme.resizeIcon(baseIcon, (int)(buttonSize * 0.8), (int)(buttonSize * 0.8));
		ImageIcon hoverResized = Theme.resizeIcon(hoverIcon, buttonSize, buttonSize);
		ImageIcon clickResized = Theme.resizeIcon(clickIcon, buttonSize, buttonSize);
		
		//this.setIcon(drawOnFixCanvas(baseIcon, (int)(buttonSize * 0.1), (int)(buttonSize * 0.1), buttonSize, buttonSize));
		this.setIcon(Theme.drawOnFixCanvas(baseResized, (int)(buttonSize * 0.1), (int)(buttonSize * 0.1), buttonSize, buttonSize));
		this.setRolloverIcon(hoverResized);
		this.setPressedIcon(clickResized);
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
	
	
	
	
}
