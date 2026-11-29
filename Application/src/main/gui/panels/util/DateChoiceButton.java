package main.gui.panels.util;

import java.time.LocalDate;


/**
 * Button that shows a date. Clicking it opens a calendar to choose another date.
 */
public class DateChoiceButton extends TextButton {
	private LocalDate date = LocalDate.now();
	
	/**
	 * Creates the button with the current date.
	 */
	public DateChoiceButton() {
		this.setText(date.toString());
		this.addActionListener(e -> {
			CalendarPopup popup = new CalendarPopup(date, d -> {date = d; setText(date.toString());});
			popup.showPopupBelow(this);
		});
	}
	
	/**
	 * Get the chosen date
	 * @return the chosen date
	 */
	public LocalDate getDate() {
		return date;
	}
}
