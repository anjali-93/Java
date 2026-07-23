package com.gui.app;

import java.awt.Color;
import java.awt.Frame;
import java.awt.event.*;

public class LearningAwtFrames extends Frame {

	public LearningAwtFrames() {
		// TODO Auto-generated constructor stub
		this.setVisible(true);
		this.setSize(500,500);
		this.setTitle("AWT FRAMES");
		
//		Color color = Color.red;
		Color color = new Color(255,0,0);
		this.setBackground(color);
		
		 this.addWindowListener(new WindowAdapter() {
			    public void windowClosing(WindowEvent e) {
			        System.exit(0);
			    }
			});
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LearningAwtFrames lAwtFrames = new LearningAwtFrames();

	}

}
