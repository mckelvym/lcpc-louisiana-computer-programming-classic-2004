// Team 13
// Problem 5

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;

public class Growth extends JFrame{
	
	static Growth gr;
	static JLabel linitial, lrate, lusage;
	static JButton calc;
	static JTextField tinitial, trate;
	static JTextArea tusage;
	static double initial, rate, usage;
	
	public static void main(String[] args){
		gr = new Growth();
		gr.setVisible(true);
	}
	
	Growth(){
		super("Growth");
		setSize(500,500);
		this.getContentPane().setLayout(new GridLayout(7,2));
		
		linitial = new JLabel("Initial");
		lrate = new JLabel("Rate");
		lusage = new JLabel("Usage");
		calc = new JButton("Calculate");
		tinitial = new JTextField();
		trate = new JTextField();
		tusage = new JTextArea();
		
		this.getContentPane().add(linitial);
		this.getContentPane().add(tinitial);
		this.getContentPane().add(lrate);
		this.getContentPane().add(trate);
		this.getContentPane().add(calc);
		this.getContentPane().add(lusage);
		this.getContentPane().add(tusage);
				
		calc.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == calc){
					initial = Double.parseDouble(tinitial.getText());
					rate = Double.parseDouble(trate.getText());
					usage = Math.random();
					for(int x = 0; x < 100; x++){
						usage = rate * usage * (1 - usage);
						tusage.append("(" + Double.toString(usage) + ")");
						if(usage >= 1){
							x = 100;
						}
					}
					
				}
			}
		});
		
		
	}
	
}