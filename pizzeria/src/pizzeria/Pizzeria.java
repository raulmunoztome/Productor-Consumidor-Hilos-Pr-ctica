package pizzeria;

import java.util.ArrayList;
import java.util.List;

public class Pizzeria {

	protected static final String[] PIZZAS = { "Margherita", "Pepperoni", "Prosciutto e Funghi", "Quattro Formaggi",
			"Barbacoa", "Hawaiana", "Carbonara", "Diavola", "Vegetariana", "Frutti di Mare", "Capricciosa", "Bufalina",
			"Napolitana", "Trufa Negra", "Calzone", "Tartufo e Speck", "Gorgonzola e Noci", "Tonno e Cipolla",
			"Spinaci e Ricotta", "Boscaiola" };
	public static final String END_OF_DUTY = "🔚";

	// Simulation parameters
	public static final int TOTAL_CLIENTS = 20;
	public static final int MAX_ORDERS = 5;
	public static final int WAITERS = 5;
	public static final int CHEFS = 3;

	// Timing configuration (milliseconds)
	public static final int CLIENT_ARRIVAL_MIN = 1000;
	public static final int CLIENT_ARRIVAL_MAX = 2500;
	public static final int ORDER_TIME_MIN = 1000;
	public static final int ORDER_TIME_MAX = 2000;
	public static final int PREPARE_TIME_MIN = 2000;
	public static final int PREPARE_TIME_MAX = 4000;

	// Shared client counter
	public static int remainingClients = TOTAL_CLIENTS;

	// TODO take in advice that this method is accessed by multiple waiters
	// concurrently
	public static boolean takeClient() {
		// TODO decrease the number of remaining clients. When there are no more
		// clients, return false
		return remainingClients > 0;
	}

	public static void main(String[] args) throws InterruptedException {
		OrderBoard board = new OrderBoard();
		List<Thread> workers = new ArrayList<>();

		System.out.println("🍕 Pizzeria open!");

		// TODO: Create and start all chef threads

		// TODO: Create and start all waiter threads

		// TODO: Wait for all waiters to finish using join()

		// TODO: Send END_OF_DUTY signal to each chef (enqueueOrder)

		// TODO: Wait for all chefs to finish using join()

		System.out.println("🍕 All customers served. Pizzeria closed!");
	}
}
