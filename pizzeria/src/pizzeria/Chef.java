package pizzeria;

public class Chef extends Thread {

	private final OrderBoard board;

	public Chef(String name, OrderBoard board) {
		super(name);
		this.board = board;
	}

	@Override
	public void run() {
		// TODO Implement the chef's main loop to take orders from the board and prepare
		// them until we get an END_OF_DUTY advice
		System.out.printf("👨‍🍳 %-11s 👋 finished for today%n", getName());
	}

	private void prepareDish(String order) {
		System.out.printf("👨‍🍳 %-11s 🔥 preparing '%s'%n", getName(), order);

		try {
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
