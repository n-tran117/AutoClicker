package main;

import java.awt.AWTException;
import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Robot;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.lang.reflect.Array;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.text.JTextComponent;

public class AutoClicker extends JFrame implements ActionListener{
	
	JButton go;
	JButton event;
	JTextField t;
	JLabel l;
	JLabel tl;
	/*Bot b0 = new Bot();
	Bot b1 = new Bot();
	Bot b2 = new Bot();
	Bot b3 = new Bot();*/
	
	public AutoClicker() {
		
		Container c = getContentPane();
		JPanel centerPane = new JPanel();
		JPanel southPane = new JPanel();
		
		go = new JButton("GO");
		event = new JButton("Event");
		tl = new JLabel("Click number");
		t = new JTextField(10);
		
		l = new JLabel();
		
		JButton exit = new JButton();
		/*exit.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                isButtonClicked = !isButtonClicked;
            }
        });*/
        t.addKeyListener(new KeyListener() {
			
			@Override
			public void keyTyped(KeyEvent e) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void keyReleased(KeyEvent e) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void keyPressed(KeyEvent e) {
				if(e.getKeyCode()==27) {
					System.out.println("exit");
					System.exit(ABORT);
				}
			}
		});
		exit.addKeyListener(new KeyListener() {
			
			@Override
			public void keyTyped(KeyEvent e) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void keyReleased(KeyEvent e) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void keyPressed(KeyEvent e) {
				if(e.getKeyCode()==27) {
					System.out.println("exit");
					System.exit(ABORT);
				}
			}
        });
		
		centerPane.add(tl);
		centerPane.add(t);
		centerPane.add(go);
		//centerPane.add(event);
		
		southPane.add(l);
		
		c.add(centerPane, BorderLayout.CENTER);
		c.add(southPane, BorderLayout.SOUTH);
		
		go.addActionListener(this);
		//event.addActionListener(this);
		
		setBounds(10, 10, 300, 125);
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
	}
	
	public static void main(String[] args) {

		new AutoClicker();

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object src = e.getSource();
		System.out.println(src);
		l.setText("");
		ArrayList<Bot> botList = new ArrayList<>();
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		Instant start = Instant.now();
		if(src == go) {
			for(int i = 0; i<2 ;i++) {
				botList.add(new Bot(Integer.parseInt(t.getText()),i)) ;
			}
			botList.stream().forEach(t -> t.start());
			botList.get(botList.size()-1).join();

			System.out.println("Done");
		}
		Instant end = Instant.now();
		 
        Duration interval = Duration.between(start, end);
        l.setText("Done in : " + interval.getSeconds()+" seconds");
		
	}
}
