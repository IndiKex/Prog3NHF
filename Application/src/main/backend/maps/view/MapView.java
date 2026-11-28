package main.backend.maps.view;

import main.backend.maps.model.MapModel;

/**
 * Connects the map model with the view data of the map.
 */
public class MapView {
	private MapModel mapModel;
	private ViewData viewData;
	
	/**
	 * Creates a map view.
	 * @param mapModel the model of the map
	 * @param viewData the data used to display the map
	 */
	public MapView(MapModel mapModel, ViewData viewData) {
		this.mapModel = mapModel;
		this.viewData = viewData;
	}
	
	/**
	 * @return mapModel attribute of the object
	 */
	public MapModel getMapModel() {
		return mapModel;
	}
	/**
	 * Sets the mapModel attribute of the object
	 * @param mapModel
	 */
	public void setMapModel(MapModel mapModel) {
		this.mapModel = mapModel;
	}
	/**
	 * @return viewData attribute of the object
	 */
	public ViewData getViewData() {
		return viewData;
	}
	/**
	 * Sets the viewData attribute of the object
	 * @param viewData
	 */
	public void setViewData(ViewData viewData) {
		this.viewData = viewData;
	}
}
