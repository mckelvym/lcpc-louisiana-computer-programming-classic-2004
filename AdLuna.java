// Team 13
// Problem 6

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;

public class AdLuna extends JFrame{
	
	static AdLuna luna;
	
	static JLabel la, lx, lt;
	static JButton calc;
	static JTextField a, x, t;
	static double acc, dist, time;
	
	public static void main(String[] args){
		luna = new AdLuna();
		luna.setVisible(true);
	}
	
	AdLuna(){
		super("Ad Luna, Ad Astra");
		setSize(300,300);
		this.getContentPane().setLayout(new GridLayout(7,2));
		
		la = new JLabel("Acceleration");
		lx = new JLabel("Distance");
		lt = new JLabel("Time in Days");
		calc = new JButton("Calc");
		x = new JTextField();
		a = new JTextField();
		t = new JTextField();
		
		this.getContentPane().add(la);
		this.getContentPane().add(a);
		this.getContentPane().add(lx);
		this.getContentPane().add(x);
		this.getContentPane().add(calc);
		this.getContentPane().add(lt);
		this.getContentPane().add(t);
		
		calc.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == calc){
					acc = Double.parseDouble(a.getText());
					acc /= 2;
					dist = Double.parseDouble(x.getText());
					dist = dist * 1000;
					time = Math.sqrt(((2 * dist) / acc));
					time = time / (60 * 60 * 24);
					t.setText(Double.toString(time).substring(0,5));
					}
			}
		});
		
		
	}
	
}