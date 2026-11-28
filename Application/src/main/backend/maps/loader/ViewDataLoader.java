package main.backend.maps.loader;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import main.backend.maps.data.BorderData;
import main.backend.maps.view.ViewData;

/**
 * Static class for loading the view data of the map.
 */
public class ViewDataLoader {
	/**
	 * Loads the view data from a folder. Reads the border file of every subfolder.
	 * @param dataFolder the folder of the border data folders
	 * @return the loaded view data
	 */
	public static ViewData loadViewData(File dataFolder) {
		List<BorderData> borderDatas = new ArrayList<>();
		
		File[] folders = dataFolder.listFiles();
		for (int i = 0; i < folders.length; i++) {
			File folder = folders[i];
			if (!folder.isDirectory()) {
				continue;
			}
			
			borderDatas.add(BorderData.load(new File(folder, "Hatar.geojson")));
		}
		
		return new ViewData(borderDatas);
	}
}
