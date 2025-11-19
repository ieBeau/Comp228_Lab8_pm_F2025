package com.pm.lab8;

import java.security.SecureRandom;

class ThreadAdd extends Thread {
    
    private InventoryMgmt inventoryMgmt;
    private String productId;
    private int request;
    private int threadId;

    private final int sleepTime;
    private final static SecureRandom g1 = new SecureRandom();
    
    ThreadAdd(InventoryMgmt inventoryMgmt, String productId, int request, int threadId) {
        this.inventoryMgmt = inventoryMgmt;
        this.productId = productId;
        this.request = request;
        this.threadId = threadId;

        sleepTime = g1.nextInt(10000);
    }

    public void run() {
        try {
			Thread.sleep(sleepTime);

            int previousQuantity = inventoryMgmt.getStock(productId);

            inventoryMgmt.addStock(productId, request);

            int updatedQuantity = inventoryMgmt.getStock(productId);
		
            System.out.println(String.format("│ %d │  ADDED  │ %12s │ %9d │ %9d │ %9d │\n" +
                                             "├───┼─────────┼──────────────┼───────────┼───────────┼───────────┤"
                                            , threadId, productId, previousQuantity, request, updatedQuantity));
		} catch (InterruptedException exception) {
			System.out.printf("Interrupted Exception: %s%n", exception.getMessage());
		}

    }

}

class ThreadRemove extends Thread {
    
    private InventoryMgmt inventoryMgmt;
    private String productId;
    private int request;
    private int threadId;
    
    private final int sleepTime;
    private final static SecureRandom g1 = new SecureRandom();
    
    ThreadRemove(InventoryMgmt inventoryMgmt, String productId, int request, int threadId) {
        this.inventoryMgmt = inventoryMgmt;
        this.productId = productId;
        this.request = Math.abs(request);
        this.threadId = threadId;

        sleepTime = g1.nextInt(10000);
    }

    public void run() {
        try {
			Thread.sleep(sleepTime);
            
            int currentStock = inventoryMgmt.getStock(productId);

            boolean success = inventoryMgmt.removeStock(productId, request);

            int updatedQuantity = inventoryMgmt.getStock(productId);

            if (success) {
                System.out.println(String.format("│ %d │ REMOVED │ %12s │ %9d │ %9d │ %9d │\n" + 
                                                 "├───┼─────────┼──────────────┼───────────┼───────────┼───────────┤"
                                                , threadId, productId, currentStock, request, updatedQuantity));
            } else {
                System.out.println(String.format("│ %d │  ERROR  │ %12s │ %9d │ %9d │ %9s │\n" +
                                                 "├───┼─────────┼──────────────┼───────────┼───────────┼───────────┤"
                                                , threadId, productId, currentStock, request, ""));
            }
		} catch (InterruptedException exception) {
			System.out.printf("Interrupted Exception: %s%n", exception.getMessage());
		}
    }

}