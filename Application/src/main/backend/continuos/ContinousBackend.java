package main.backend.continuos;

import java.io.File;

import main.backend.Backend;
import main.backend.continuos.dbm.DataBaseManager;
import main.backend.maps.loader.MapLoader;
import main.backend.maps.loader.ViewDataLoader;
import main.backend.maps.model.MapModel;
import main.backend.maps.view.ViewData;
import main.comm.asnwer.Answer;
import main.comm.request.Request;

/**
 * Implements Backend interface, does everything continously in the same thread.
 */
public class ContinousBackend implements Backend {
	private static ContinousBackend _instance;
	
	private RequestHandler requestHandler = new RequestHandler();
	private DataBaseManager dbm = DataBaseManager.get_instance();
	private MapModel mapModel;
	private ViewData viewData;
	
	/**
	 * Gets only instance of the class in the program
	 * @return the only instance of the class that can exist in the program
	 */
	public static ContinousBackend get_instance() {
		if (_instance == null)
			_instance = new ContinousBackend();
		return _instance;
	}
	
	/**
	 * Gets map model
	 * @return mapModel attribute of the object
	 */
	public MapModel getMapModel() {
		return mapModel;
	}
	
	/**
	 * Sets the mapModel attribute of the object
	 * @param mapModel value to set mapModel attribute to
	 */
	public void setMapModel(MapModel mapModel) {
		this.mapModel = mapModel;
	}

	/**
	 * Hides the contructor from the outside, so only the one static instance can be used in the program.
	 */
	private ContinousBackend() {
		
	}
	
	/**
	 * Initializes the backend, loads the MapModel and ViewData from files.
	 */
	public void init() {
		dbm.init();
		mapModel = MapLoader.loadMap(new File("assets/mav_data"));
		viewData = ViewDataLoader.loadViewData(new File("assets/map_data"));
	}
	
	/**
	 * Closes the backend, writes every database to memory.
	 */
	public void close() {
		dbm.close();
	}
	
	/**
	 * Executes the sent request.
	 */
	public Answer postRequest(Request request) {
		return request.accept(requestHandler);
	}

	/**
	 * Gets view data
	 * @return viewData attribute of the object
	 */
	public ViewData getViewData() {
		return viewData;
	}

	/**
	 * Sets the viewData attribute of the object
	 * @param viewData value to set viewData attribute to
	 */
	public void setViewData(ViewData viewData) {
		this.viewData = viewData;
	}
}
