package Semana2.race;

import java.util.Observable;

public class Car extends Observable implements Runnable {
	private int id;
	private int limit;
	private int position=0;

	public int getId() {
		return id;
	}

	public int getPosition() {
		return position;
	}

	public Car(int id, int limit) {
		super();
		this.id = id;
		this.limit = limit;
	}


	@Override
	public void run() {
		try {
			while (position < limit) {
				Thread.sleep((int)(Math.random() * 200));
				position++;
				setChanged();
				notifyObservers();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
