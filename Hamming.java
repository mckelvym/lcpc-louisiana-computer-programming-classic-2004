// Team 13
// Problem 8

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;

public class Hamming extends JFrame{
	
	static Hamming hm;
	static JLabel linput, loutput;
	static JButton calc;
	static JTextField tinput, toutput;
	static double bit1, bit2, bit4, sum1, sum2, sum4, sum;
	static int i1 = -1, i2 = -1, i4 = -1;
	static String bitstring, correct;
	boolean c = true;
	
	public static void main(String[] args){
		hm = new Hamming();
		hm.setVisible(true);
	}
	
	Hamming(){
		super("Hamming");
		setSize(300,300);
		this.getContentPane().setLayout(new GridLayout(5,2));
		
		linput = new JLabel("Input String");
		loutput =  new JLabel();
		calc = new JButton("Calculate");
		tinput = new JTextField();
		toutput = new JTextField();
		
		this.getContentPane().add(linput);
		this.getContentPane().add(tinput);
		this.getContentPane().add(calc);
		this.getContentPane().add(loutput);
		this.getContentPane().add(toutput);
		
		calc.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == calc){
					bitstring = new String(tinput.getText());
					sum1 = Double.parseDouble(bitstring.substring(2,3)) + Double.parseDouble(bitstring.substring(4,5)) + Double.parseDouble(bitstring.substring(6,7));
					sum2 = Double.parseDouble(bitstring.substring(2,3)) + Double.parseDouble(bitstring.substring(5,6)) + Double.parseDouble(bitstring.substring(6,7));
					sum4 = Double.parseDouble(bitstring.substring(4,5)) + Double.parseDouble(bitstring.substring(5,6)) + Double.parseDouble(bitstring.substring(6,7));

					if((sum1 % 2) == 0){
						bit1 = 0;
					}
					else{
						bit1 = 1;
					}
					if((sum2 % 2) == 0){
						bit2 = 0;
					}
					else{
						bit2 = 1;
					}
					if((sum4 % 2) == 0){
						bit4 = 0;
					}
					else{
						bit4 = 1;
					}
					if(!(Double.parseDouble(bitstring.substring(0,1)) == bit1)){
						System.out.println("Error");
							i1 = 1;
					}
					if(!(Double.parseDouble(bitstring.substring(1,2)) == bit2)){
						System.out.println("Error");
							i2 = 2;
					}
					if(!(Double.parseDouble(bitstring.substring(3,4)) == bit4)){
						System.out.println("Error");
							i4 = 4;
					}
					if(i1 > 0){
						c=false;
						sum = i1;
					}
					if(i2 > 0){
						c=false;
						sum = i2;
					}
					if(i4 > 0){
						c=false;
						sum = i4;
					}
					if((i1 > 0) && (i2 > 0)){
						c = false;
						sum = i1 + i2;
					}
					if((i1 > 0) && (i4 > 0)){
						c = false;
						sum = i1 + i4;
					}
					if((i2 > 0) && (i4 > 0)){
						c = false;
						sum = i2 + i4;
					}
					if((i1 > 0) && (i2 > 0) && (i4 > 0)){
						c = false;
						sum = i1 + i2 + i4;
					}
					if(c == false){
						System.out.println(sum);
						sum -= 1;
						if(bitstring.charAt((int)sum) == '0'){
							bitstring = new String(bitstring.substring(0, (int)sum) + "1" + bitstring.substring((int)sum + 1, bitstring.length()));
						}
						else{
							bitstring = new String(bitstring.substring(0, (int)sum) + "0" + bitstring.substring((int)sum + 1, bitstring.length()));
						}
						loutput.setText("Incorrect");
					}
					else{
						loutput.setText("Correct");
					}
					toutput.setText(bitstring);
					
				}
			}
		});
		
		
	}
	
}