package com.pm.lab8;

import java.util.HashMap;

public class InventoryMgmt {
	
	private HashMap<String, Integer> inventory = new HashMap<String, Integer>();

	public InventoryMgmt() { }
	
	public synchronized void addStock(String productId, int quantity) {
		int previousQuantity = inventory.getOrDefault(productId, 0);

		inventory.put(productId, previousQuantity + quantity);
	}
	
	public synchronized boolean removeStock(String productId, int quantity) {

		int currentStock = inventory.getOrDefault(productId, 0);

		if (currentStock >= quantity) {
			inventory.put(productId, currentStock - quantity);
			return true;
		} else {
			return false;
		}
		
	}

	public synchronized int getStock(String productId) {
		return inventory.getOrDefault(productId, 0);
	}
	
}
