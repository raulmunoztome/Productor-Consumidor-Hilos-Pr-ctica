package pizzeria;

public class Waiter extends Thread {

	private final OrderBoard board;

	public Waiter(String name, OrderBoard board) {
		super(name);
		this.board = board;
	}

	@Override
	public void run() {
		// TODO Implement the waiter's main loop to wait for clients, take their orders
		// and put them on the board until we get an END_OF_DUTY advice
		System.out.printf("💁‍♂️ %-11s 👋 finished duty%n", getName());
	}

	private void waitClient() {
		try {
			int t = randomTime(Pizzeria.CLIENT_ARRIVAL_MIN, Pizzeria.CLIENT_ARRIVAL_MAX);
			sleep(t);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		System.out.printf("💁‍♂️ %-11s 🙋 attends a new customer...%n", getName());

	}

	private String getOrder() {
		try {
			int t = randomTime(Pizzeria.ORDER_TIME_MIN, Pizzeria.ORDER_TIME_MAX);
			sleep(t);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		int pizza = (int) (Math.random() * Pizzeria.PIZZAS.length);
		String order = Pizzeria.PIZZAS[pizza];
		System.out.printf("💁‍♂️ %-11s 📝 takes order:%s%n", getName(), order);

		return order;
	}

	private int randomTime(int min, int max) {
		return min + (int) (Math.random() * (max - min + 1));
	}
}
