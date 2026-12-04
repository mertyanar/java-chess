package edu.beykent.chessproject.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.*;

import edu.beykent.chessproject.game.Game;

public class GameScreen extends JPanel {
	JPanel optionsBar,gameBoard;
	JSlider slider;
	GameHistoryText ght;
	JProgressBar evalBar;
	
	public GameScreen(Game game) {
		optionsBar = new JPanel();
		gameBoard = new GameBoardRenderer(game);
		ght = new GameHistoryText(game);
		evalBar = new JProgressBar();
		slider = new JSlider();
		
		this.setLayout(new GridBagLayout());
		GridBagConstraints c = new GridBagConstraints();
		
		c.fill = GridBagConstraints.HORIZONTAL;
		c.gridwidth = 3;
		c.gridx = 0;
		c.gridy = 0;
		this.add(slider,c);
		
		c.fill = GridBagConstraints.HORIZONTAL;
		c.gridwidth = 3;
		c.gridx = 0;
		c.gridy = 0;
		this.add(optionsBar,c);
		
		c.fill = GridBagConstraints.BOTH;
		c.gridwidth = 1;
		c.weightx = 0.02;
		c.weighty = 1;
		c.gridx = 0;
		c.gridy = 1;
		this.add(evalBar,c);
		
		c.fill = GridBagConstraints.BOTH;
		c.weightx = 0.75;
		c.gridx = 1;
		c.gridy = 1;
		this.add(gameBoard,c);
		
		c.fill = GridBagConstraints.BOTH;
		c.weightx = 0.2;
		c.gridx = 2;
		c.gridy = 1;
		this.add(ght,c);

		slider.setBackground(Color.RED);
		optionsBar.setBackground(Color.YELLOW);
		ght.setBackground(Color.CYAN);
		evalBar.setBackground(Color.GREEN);
		evalBar.setOrientation(SwingConstants.VERTICAL);
		
		optionsBar.setLayout(new BoxLayout(optionsBar,BoxLayout.X_AXIS));
		JButton jb = new JButton("Click meh");
		optionsBar.add(jb);
	}
}
