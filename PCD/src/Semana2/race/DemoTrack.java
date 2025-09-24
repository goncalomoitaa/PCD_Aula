package Semana2.race;

import javax.swing.JFrame;

public class DemoTrack {

	public static void main(String[] args) {
		// GUI usage example... Change to suit exercise
		JFrame frame = new JFrame("Demo Track");
		Track track = new Track(3, 100);
		Car c0=new Car(0, 100);
		Car c1=new Car(1, 100);
		Car c2=new Car(2, 100);
		c1.addObserver(track);
		c2.addObserver(track);
		c0.addObserver(track);
		
		frame.add(track);
		frame.setSize(500, 300);
		frame.setVisible(true);
		//RunnableClass rc = new RunnableClass();
		//
		//Thread t = new Thread(rc);
		//
		//t.start();
		Thread t1 = new Thread(c0); //ultimo slide da aula
		t1.start();
		Thread t2 = new Thread(c1);
		t2.start();
		Thread t3 = new Thread(c2);
		t3.start();

	}

}
