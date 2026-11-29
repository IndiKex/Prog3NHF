package main.comm.products;

import java.util.List;

/**
 * Interface of the data of the products that can be purchased.
 */
public interface ProductData {
	/**
	 * Get the data of the product
	 * @return the data of the product as strings
	 */
	public List<String> getData();
}
