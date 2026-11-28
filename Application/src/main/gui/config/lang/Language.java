package main.gui.config.lang;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Serializable;
import java.time.DayOfWeek;
import java.time.Month;
import java.util.HashMap;
import java.util.Map;

/**
 * A language of the gui. Holds the texts by their IDs.
 */
public class Language implements Serializable {
	public Map<String, String> data;
	
	/**
	 * Loads a language from a file. Every line of the file holds an ID and a text.
	 * @param languageFile the file to load from
	 * @return the loaded language
	 */
	public static Language load(File languageFile) throws IOException {
		Language language = new Language();
		Map<String, String> data = new HashMap<>();
		
		BufferedReader br = new BufferedReader(new FileReader(languageFile));
		
		String line;
		while ((line = br.readLine()) != null) {
			if (contains(line, ':')) {
				String[] lineData = parseDataLine(line);
				data.put(lineData[0], lineData[1]);
			}
		}
		
		language.data = data;
		
		br.close();
		
		System.out.println(language.data);
		
		return language;
	}
	
	/**
	 * Parses a line of a language file.
	 * @param line the line to parse
	 * @return an array of the ID and the text
	 */
	public static String[] parseDataLine(String line) {
		String[] res = new String[2];
		
		boolean isInQuotation = false;
		int lastQuotationMarkIdx = -1;
		boolean didFirstData = false;
		
		for (int i = 0; i < line.length(); i++) {
			char c = line.charAt(i);
			
			if (!isInQuotation && c == '"') {
				isInQuotation = true;
				lastQuotationMarkIdx = i;
			}
			
			if (didFirstData && !isInQuotation && c == '"') {
				lastQuotationMarkIdx = i;
				break;
			}
			
			if (isInQuotation && c == '"' && line.length() > i + 1 && line.charAt(i+1) == ':') {
				isInQuotation = false;
				res[0] = line.substring(lastQuotationMarkIdx + 1, i);
				didFirstData = true;
			}
		}
		
		if (line.length() > lastQuotationMarkIdx + 1) {
			res[1] = line.substring(lastQuotationMarkIdx + 1, line.length() - 1);
		} else {
			res[1] = "";
		}
		
		return res;
	}
	
	/**
	 * Checks if a text contains a character.
	 * @param s the text
	 * @param c the character
	 * @return true if the text contains the character
	 */
	private static boolean contains(String s, char c) {
		for (char cs : s.toCharArray()) {
			if (cs == c) {
				return true;
			}
		}
		return false;
	}
	
	/**
	 * Gets a text by its ID.
	 * @param dataID the ID of the text
	 * @return the text, null if there is no text with that ID
	 */
	public String get(String dataID) {
		return data.get(dataID);
	}
	
	/**
	 * Gets the name of a month.
	 * @param month the month
	 * @return the name of the month in the language
	 */
	public String get(Month month) {
		return data.get(month.name());
	}
	
	/**
	 * Gets the name of a day of the week.
	 * @param dayOfWeek the day of the week
	 * @return the name of the day in the language
	 */
	public String get(DayOfWeek dayOfWeek) {
		return data.get(dayOfWeek.name());
	}
}
