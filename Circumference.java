// Team 13
// Problem 9

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;

public class Circumference extends JFrame{
	
	static Circumference circumference;
	static JLabel x1, x2, y1, y2, circum;
	static JButton calc;
	static JTextField tx1, tx2, ty1, ty2, tcircum;
	static double ix1, ix2, iy1, iy2, icircum, d, r, s;
	public static void main(String[] args){
		circumference = new Circumference();
		circumference.setVisible(true);
	}
	
	Circumference(){
		super("circumference");
		setSize(300,300);
		this.getContentPane().setLayout(new GridLayout(7,2));
		x1 = new JLabel("X1");
		x2 = new JLabel("X2");
		y1 = new JLabel("Y1");
		y2 = new JLabel("Y2");
		circum = new JLabel("Circumference");
		calc = new JButton("Calculate");
		tx1 = new JTextField();
		tx2 = new JTextField();
		ty1 = new JTextField();
		ty2 = new JTextField();
		tcircum = new JTextField();
		
		this.getContentPane().add(x1);
		this.getContentPane().add(y1);
		this.getContentPane().add(tx1);
		this.getContentPane().add(ty1);
		this.getContentPane().add(x2);
		this.getContentPane().add(y2);
		this.getContentPane().add(tx2);
		this.getContentPane().add(ty2);
		this.getContentPane().add(circum);
		this.getContentPane().add(calc);
		this.getContentPane().add(tcircum);
		
		calc.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == calc){
					ix1 = Double.parseDouble(tx1.getText());
					iy1 = Double.parseDouble(ty1.getText());
					ix2 = Double.parseDouble(tx2.getText());
					iy2 = Double.parseDouble(ty2.getText());
					d = Math.sqrt((double)((ix1 - ix2)*(ix1 - ix2) + (iy1 - iy2)*(iy1 - iy2)));
					//d = d / 2;
					//r = d / Math.cos(Math.sqrt(3) / 2);
					//s = 2 * Math.PI * r;
					//tcircum.setText(Double.toString(s));
					tcircum.setText(Double.toString(((2 * Math.PI * d) / Math.sqrt(3))) );					
				}
			}
		});
		
		
	}
	
}