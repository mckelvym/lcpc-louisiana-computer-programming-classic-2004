// Team 13
// Problem 10

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;

public class Rover extends JFrame{
	
	static Rover r;
	
	static JLabel ldensity;
	static JButton calc;
	static JTextField tdensity;
	static JTextArea darray, move;
	//static double ;
	static int density, roverx = 0, rovery = 0, counter = 1;
	static int array[][];
	
	public static void main(String[] args){
		r = new Rover();
		r.setVisible(true);
	}
	
	Rover(){
		super("Rover");
		setSize(300,300);
		this.getContentPane().setLayout(new GridLayout(3,3));
		
		ldensity = new JLabel("Density");
		calc = new JButton("Calculate");
		tdensity = new JTextField();
		darray = new JTextArea();
		move = new JTextArea();
		darray.setRows(10);
		move.setRows(10);
		darray.setColumns(20);
		move.setColumns(20);
		
		this.getContentPane().add(ldensity);
		this.getContentPane().add(tdensity);
		this.getContentPane().add(calc);
		this.getContentPane().add(darray);
		this.getContentPane().add(move);
		array = new int[10][10];
		
		/*for(int x = 0; x < 10; x++){
			for(int y = 0; y < 10; y++){
				if((x != 0 && y != 0) || (x != 10 && y != 10)){
				}
			}
		}*/
		calc.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				if(e.getSource() == calc){
					density = Integer.parseInt(tdensity.getText());
					for(int x = 0; x < density; x++){
						int temp1 = (int)(10 * Math.random());
						int temp2 = (int)(10 * Math.random());
						if(!(((temp1 == 0) && (temp2 == 0)) || ((temp1 == 9) && (temp2 == 9)))){
						if(array[temp1][temp2] != 1){
							array[temp1][temp2] = 1;
						}
						else{
							x--;
						}
						}
					}
					for(int x = 0; x < 10; x++){
						for(int y = 0; y < 10; y++){
							darray.append(Integer.toString(array[y][x]));
						}
						darray.append("\n");
					}
					while((roverx != 9) && (rovery != 9) && (counter != 100)){
						if(array[roverx + 1][rovery] != 1 && (roverx + 1) != 10){
							roverx++;
						}
						else if(array[roverx][rovery + 1] != 1 && (rovery + 1) != 10){
							rovery++;
						}
						else if(array[roverx - 1][rovery] != 1 && (roverx - 1) != -1){
							roverx++;
						}
						else if(array[roverx][rovery - 1] != 1 && (rovery - 1) != -1){
							rovery++;
						}
						move.append("(" + Integer.toString(roverx) + "," + Integer.toString(rovery) + ")");
						counter++;
					}
					
					
				}
			}
		});
		
		
	}
	
}