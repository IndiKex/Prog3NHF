package main.backend.maps.view;

import java.util.List;

import main.backend.maps.data.BorderData;

/**
 * Data used to display the map. Holds the borders.
 */
public class ViewData {
	public List<BorderData> borderDatas;
	
	/**
	 * Creates the view data.
	 * @param borderDatas the borders of the map
	 */
	public ViewData(List<BorderData> borderDatas) {
		this.borderDatas = borderDatas;
	}

	/**
	 * @return borderDatas attribute of the object
	 */
	public List<BorderData> getBorderDatas() {
		return borderDatas;
	}

	/**
	 * Sets the borderDatas attribute of the object
	 * @param borderDatas
	 */
	public void setBorderDatas(List<BorderData> borderDatas) {
		this.borderDatas = borderDatas;
	}
}
