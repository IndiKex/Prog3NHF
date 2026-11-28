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
	 * Loads the view data from a folder. Reads every border file in the folder.
	 * @param dataFolder the folder of the border data files
	 * @return the loaded view data
	 */
	public static ViewData loadViewData(File dataFolder) {
		List<BorderData> borderDatas = new ArrayList<>();
		
		File[] folders = dataFolder.listFiles();
		for (int i = 0; i < folders.length; i++) {
			File file = folders[i];
			if (file.isDirectory()) {
				continue;
			}
			if (file.getName().contains("hatar")) {
				borderDatas.add(BorderData.load(file));
			}
			
		}
		
		return new ViewData(borderDatas);
	}
}
