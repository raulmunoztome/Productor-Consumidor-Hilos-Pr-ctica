package pizzeria;

import java.util.LinkedList;
import java.util.Queue;

public class OrderBoard {

	private final Queue<String> orders = new LinkedList<>();

	public void addOrder(String order) {
		// TODO Add order to the board, if the board is not full
		// TODO wait if the board is full until there is space for the new order
		// TODO notify waiting threads that a new order has been added, if necessary
	}

	public String takeOrder() {
		// TODO Take an order from the board, if the board is not empty
		// TODO wait if the board is empty until there is an order to take
		// TODO notify waiting threads that an order has been taken, if necessary
		return null;
	}

	private boolean isEmpty() {
		return orders.isEmpty();
	}

	private boolean isFull() {
		return orders.size() == Pizzeria.MAX_ORDERS;
	}
}
