package edu.beykent.chessproject.ui;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.*;

import edu.beykent.chessproject.game.Game;

public class GameScreen extends JPanel {
	JPanel optionsBar,gameBoard,rightSideMenu;
	JProgressBar evalBar;
	
	public GameScreen(Game game) {
		this.setLayout(new BorderLayout());
		
		optionsBar = new JPanel();
		gameBoard = new GameBoardRenderer(game);
		rightSideMenu = new JPanel();
		evalBar = new JProgressBar();

		optionsBar.setBackground(Color.YELLOW);
		rightSideMenu.setBackground(Color.CYAN);
		evalBar.setBackground(Color.GREEN);
		
		this.add(evalBar, BorderLayout.EAST);
		this.add(optionsBar, BorderLayout.NORTH);
		this.add(gameBoard, BorderLayout.CENTER);
		this.add(rightSideMenu, BorderLayout.WEST);
		
	}
}
