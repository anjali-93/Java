package com.gui.app;

import javax.swing.*;

public class LearningGui extends JFrame {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public LearningGui() {} //for who doesn't pass the argument
	public LearningGui(String s) { // passing the argument
		super(s); // calling the parent Class :
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LearningGui jsGui = new LearningGui("Swing Example");
		
		jsGui.setSize(500,600); // set the dimension of the GUI Height / width
		
		jsGui.setVisible(true); // for Visibility on screen- by default its false
		
		jsGui.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//JFrame calling the static variable when we click on X it close the GUI.
		
	
	
	
	
	
	
	
	}

}
