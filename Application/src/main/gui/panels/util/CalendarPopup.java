package main.gui.panels.util;

import java.awt.Component;
import java.time.LocalDate;

import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.border.EmptyBorder;

import main.gui.panels.util.CalendarPanel.CalendarDateListener;

/**
 * Popup that shows a calendar. It closes when a day is chosen.
 */
public class CalendarPopup extends JPanel {
	private JPopupMenu popup;
	private CalendarPanel calendarPanel;
	
	/**
	 * Creates the popup.
	 * @param date a day of the month to show
	 * @param calendarDateListener what to do when a day is chosen
	 */
	public CalendarPopup(LocalDate date, CalendarDateListener calendarDateListener) {
		calendarPanel = new CalendarPanel(date, data -> {
			calendarDateListener.onCalendarDateClicked(data);
			popup.setVisible(false);
			popup = null;
		});
	}
	
	/**
	 * Creates a popup that shows the current month.
	 * @param calendarDateListener what to do when a day is chosen
	 */
	public CalendarPopup(CalendarDateListener calendarDateListener) {
		this(LocalDate.now(), calendarDateListener);
	}
	
	/**
	 * Shows the popup below a component.
	 * @param invoker the component the popup is shown below
	 */
	public void showPopupBelow(Component invoker) {
		if (popup == null) {
			popup = new JPopupMenu();
			popup.setOpaque(false);
			popup.setBorder(new EmptyBorder(0, 0, 0, 0));
			popup.add(calendarPanel);
		}
		popup.show(invoker, 0, invoker.getHeight());
	}
}
