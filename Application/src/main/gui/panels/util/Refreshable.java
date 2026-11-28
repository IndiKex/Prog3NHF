package main.gui.panels.util;

/**
 * Interface of the objects that can refresh their colors and their language.
 */
public interface Refreshable {
	/**
	 * Refreshes the colors to the ones of the current theme.
	 */
	public void refreshColors();
	/**
	 * Refreshes the texts to the ones of the current language.
	 */
	public void refreshLanguage();
}
