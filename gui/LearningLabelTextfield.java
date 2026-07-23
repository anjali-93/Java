package com.gui.app;

import java.awt.Button;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Label;
import java.awt.TextField;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;



public class LearningLabelTextfield extends Frame {

	public LearningLabelTextfield() {
		// TODO Auto-generated constructor stub
		this.setVisible(true);
		this.setSize(600 , 600);
		this.setTitle("Registration Forms");
		
		//Important because you set the position of Layout -
		
		this.setLayout(null);
		
		Label l = new Label("Registration Form" , Label.CENTER);
		l.setFont(new Font("Arial", Font.BOLD , 24 ));
		
		Label l1  = new Label("First Name");
		TextField t1 = new TextField();
		
		Label l2 = new Label("Last Name");
		TextField t2 = new TextField();
		
		Label l3 = new Label("E-mail");
		TextField t3 = new TextField();
		
		
//		Button Create - 
		
		Button b = new Button();
		b.setLabel("Submit");
		//set the locations
		
		l.setBounds(150, 50, 210, 30);

        // First Name
        l1.setBounds(50, 100, 100, 30);
        t1.setBounds(170, 100, 200, 30);

        // Last Name
        l2.setBounds(50, 150, 100, 30);
        t2.setBounds(170, 150, 200, 30);

        // Email
        l3.setBounds(50, 200, 100, 30);
        t3.setBounds(170, 200, 200, 30);
        
        b.setBounds(170, 250, 150, 40);
	
		
//	adding label to Frame - 
		this.add(l);
		
		this.add(l1);
		this.add(t1);
		
		this.add(l2);
		this.add(t2);
		
		this.add(l3);
		this.add(t3);
		
		this.add(b);
		
		//For CLicking the Exit Button to End the Frame - 
		
		 this.addWindowListener(new WindowAdapter() {
			    public void windowClosing(WindowEvent e) {
			        System.exit(0);
			    }
			});
		
		
		
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LearningLabelTextfield llt = new LearningLabelTextfield();

	}

}
