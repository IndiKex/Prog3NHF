package main.comm.products;

import java.time.LocalDate;
import java.util.List;

/**
 * Data of a fare.
 */
public class FareData implements ProductData {
	private String area;
	private LocalDate validityDate;
	private String validityLength;
	private int price;
	
	/**
	 * Creates the data of a fare.
	 * @param area the area the fare is valid in
	 * @param validityDate the day the validity starts on
	 * @param validityLength the length of the validity
	 * @param price the price of the fare
	 */
	public FareData(String area, LocalDate validityDate, String validityLength, int price) {
		this.area = area;
		this.validityDate = validityDate;
		this.validityLength = validityLength;
		this.price = price;
	}
	
	/**
	 * @return the data as strings: the area, the start of the validity, the length of the validity and the price
	 */
	public List<String> getData() {
		return List.of(area, validityDate.toString(), validityLength, Integer.toString(price));
	}
}
