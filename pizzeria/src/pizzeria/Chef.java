package pizzeria;

public class Chef extends Thread {

	private final OrderBoard board;

	public Chef(String name, OrderBoard board) {
		super(name);
		this.board = board;
	}

	@Override
	public void run() {

		String order = board.takeOrder();

		while (!order.equals(Pizzeria.END_OF_DUTY)) {
			prepareDish(order);
			order = board.takeOrder();
		}
		System.out.printf("👨‍🍳 %-11s 👋 finished for today%n", getName());
	}

	private void prepareDish(String order) {
		System.out.printf("👨‍🍳 %-11s 🔥 preparing '%s'%n", getName(), order);

		try {
			// seleccion entre los tiempos de min y max
			int t = randomTime(Pizzeria.PREPARE_TIME_MIN, Pizzeria.PREPARE_TIME_MAX);
			sleep(t);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		System.out.printf("👨‍🍳 %-11s 🛎️ finished '%s'%n", getName(), order);

	}

	private int randomTime(int min, int max) {
		return min + (int) (Math.random() * (max - min + 1));
	}
}
