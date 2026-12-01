package main;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;
import java.time.Duration;
import java.time.Instant;

import javax.swing.JLabel;

public class Bot implements Runnable {

	private Robot r;
	private int clickGauche = InputEvent.BUTTON1_DOWN_MASK;
	private int nb;
	private int d;
	private Thread t;

	public Bot(int n, int id) {
		try {
			r = new Robot();
			nb = n;
			d = id;
		} catch (AWTException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void click() {

		for (int i = 1; i < nb + 1; i++) {

			r.mousePress(clickGauche);
			r.delay(15);
			r.mouseRelease(clickGauche);
			r.delay(15);

			System.out.println("bot " + d + " click n° : " + i);

		}

		// System.out.println();
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		click();
	}

	public void start() {
		Instant start = Instant.now();

		System.out.println("Starting Bot thread " + d);
		if (t == null) {
			t = new Thread(this);
			t.start();
		}
		/*try {
			t.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Instant end = Instant.now();

		Duration interval = Duration.between(start, end);
		System.out.println("Done in : " + interval.getSeconds() + " seconds");*/
	}
	
	public void join() {
		try {
			t.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}

