package com.pm.lab8;

import java.util.Scanner;

public class MainDriver {

	public static void main(String[] args) {
		
		int threadCount = 3;
		Thread[] threads = new Thread[threadCount];
		
		InventoryMgmt salesTask = new InventoryMgmt();
		
		System.out.println("\n┌──────────── Inputting Inventory Management Threads ────────────┐\n" +
							 "├────────────────────────────────────────────────────────────────┘");
		
		Scanner scanner = new Scanner(System.in);

		for (int i = 0; i < threadCount; i++) {

			System.out.print("│ Are you adding stock or removing stock? (+/-): ");
			String input = scanner.nextLine();
			
			int quantity = 0;
			int threadId = i + 1;

			try {
				switch (input) {
					case "+":
						System.out.print("│ Enter quantity to add: ");
						quantity = Integer.parseInt(scanner.nextLine());

						ThreadAdd add = new ThreadAdd(salesTask, "Sales-Thread", quantity, threadId);
						threads[i] = add;

						System.out.println("│ Thread #" + threadId + " Added Successfully.");
						break;
					case "-":
						System.out.print("│ Enter quantity to remove: ");
						quantity = Integer.parseInt(scanner.nextLine());

						ThreadRemove remove = new ThreadRemove(salesTask, "Sales-Thread", quantity, threadId);
						threads[i] = remove;

						System.out.println("│ Thread #" + threadId + " Added Successfully.");
						break;
					default:
						System.out.println("│ Invalid input. Please enter + or -.");

						i--; 
						break;
				}
			} catch (NumberFormatException exception) {
				System.out.printf("│ Number Format Exception: %s%n", exception.getMessage());
				i--; 
			}
					
			System.out.println("├────────────────────────────────────────────────────────────────┤");
		}

		scanner.close();
		System.out.println("└────────────────────────────────────────────────────────────────┘");



		System.out.println(
			"\n┌──────────── Starting Inventory Management Threads ─────────────┐\n" +
			  "├───┬─────────┬──────────────┬───────────┬───────────┬───────────┤\n" +
			  "│ # │   TYPE  │   STOCK ID   │ INVENTORY │  REQUEST  │  NEW INV  │\n" +
			  "├───┼─────────┼──────────────┼───────────┼───────────┼───────────┤"
		);

		for (Thread thread : threads) thread.start();

		try {
			for (Thread thread : threads) thread.join();
		} catch (InterruptedException exception) {
			System.out.printf("Interrupted Exception: %s%n", exception.getMessage());
		}

		for (Thread thread : threads) thread.interrupt();
		
		System.out.println("└───┴─────────┴──────────────┴───────────┴───────────┴───────────┘\n");
	}

}
