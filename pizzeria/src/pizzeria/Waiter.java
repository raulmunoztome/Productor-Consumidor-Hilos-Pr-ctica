package pizzeria;

public class Waiter extends Thread {

	private final OrderBoard board;

	public Waiter(String name, OrderBoard board) {
		super(name);
		this.board = board;
	}

	@Override
	public void run() {
		while (Pizzeria.takeClient()) {
			waitClient();
			String order = getOrder();
			board.addOrder(order);
		}
		System.out.printf("💁‍♂️ %-11s 👋 finalizada jornada%n", getName());
	}

	private void waitClient() {
		try {
			int t = randomTime(Pizzeria.CLIENT_ARRIVAL_MIN, Pizzeria.CLIENT_ARRIVAL_MAX);
			sleep(t);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		System.out.printf("💁‍♂️ %-11s 🙋 atiende a un nuevo cliente...%n", getName());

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
		System.out.printf("💁‍♂️ %-11s 📝 toma orden:%s%n", getName(), order);

		return order;
	}

	private int randomTime(int min, int max) {
		return min + (int) (Math.random() * (max - min + 1));
	}
}
