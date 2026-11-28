package main.gui.config;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;

import main.gui.config.lang.Language;
import main.gui.config.theme.Theme;

/**
 * Holds the configuration of the application: the theme and the language. It is saved when the application closes.
 */
public class Config implements Serializable {
	public static final File dataFolder = new File("data");
	public static final File configFolder = new File(dataFolder, "configs");
	public static final File configFile = new File(configFolder, "config.dat");
	public Theme theme;
	public Language language;
	
	/**
	 * Creates the default configuration. Loads the dark theme and the Hungarian language, creates the data folders if they do not exist.
	 */
	public Config() {
		try {
			if (!dataFolder.exists()) {
				dataFolder.mkdir();
			}
			if (!configFolder.exists()) {
				configFolder.mkdir();
			}
			
			theme = Theme.load(new File("assets/configs/themes/dark.thm"));
			language = Language.load(new File("assets/configs/languages/hu.lang"));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
