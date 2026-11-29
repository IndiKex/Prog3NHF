package main.gui.panels.util;

import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.time.LocalTime;

/**
 * Text field for typing a time in hh:mm format. Starts with the current time.
 */
public class TimeField extends TextField {
	private LocalTime time = LocalTime.now();
	
	/**
	 * Creates the field with the current time. When the focus is lost, the typed text is turned into a time.
	 */
	public TimeField() {
		super(5);
		
		this.setText(LocalTime.now().toString().substring(0, 5));
		
		this.addFocusListener(new FocusListener() {
			public void focusGained(FocusEvent e) {
				// sigma
			}
			
			public void focusLost(FocusEvent e) {
				String text = getText();
				String[] textSplit = text.split(":");
				
				int hour = LocalTime.now().getHour();
				int minute = LocalTime.now().getMinute();
				
				if (textSplit.length == 1) {
					try {
						hour = Integer.parseInt(textSplit[0]);
					} catch (Exception err) {}
				} else if (textSplit.length >= 2) {
					try {
						int hourWannabee = Integer.parseInt(textSplit[0]);
						if (0 <= hourWannabee && hourWannabee <= 23) {
							hour = hourWannabee;
						}
						int minuteWannabee = Integer.parseInt(textSplit[1]);
						if (0 <= minuteWannabee && minuteWannabee <= 59) {
							minute = minuteWannabee;
						}
					} catch (Exception err) {}
				}
				
				time = LocalTime.of(hour, minute, 0, 0);
				setText(time.toString().substring(0, 5));
			}
		});
	}
	
	/**
	 * @return the time in the field
	 */
	public LocalTime getTime() {
		return time;
	}
}
