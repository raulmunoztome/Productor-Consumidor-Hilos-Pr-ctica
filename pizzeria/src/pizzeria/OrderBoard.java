
package pizzeria;

import java.util.LinkedList;
import java.util.Queue;

public class OrderBoard {

	private final Queue<String> orders = new LinkedList<>();

	public void addOrder(String order) {

		synchronized (this) {
			while (isFull()) {
				try {
					wait();
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
					return;
				}
			}

			orders.add(order);
			notifyAll();
		}
	}

	public String takeOrder() {

		synchronized (this) {
			while (isEmpty()) {
				try {
					wait();
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
					return null;
				}
			}

			String order = orders.poll();
			notifyAll();

			return order;
		}
	}

	private boolean isEmpty() {
		return orders.isEmpty();
	}

	private boolean isFull() {
		return orders.size() == Pizzeria.MAX_ORDERS;
	}
}
