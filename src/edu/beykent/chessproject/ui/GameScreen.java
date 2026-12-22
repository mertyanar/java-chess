package edu.beykent.chessproject.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import edu.beykent.chessproject.engine.Engine;
import edu.beykent.chessproject.engine.externalengine.StockfishBasedExternalEngine;
import edu.beykent.chessproject.game.Game;
import edu.beykent.chessproject.ui.components.*;

public class GameScreen extends JPanel{
	private JPanel optionsBar;
	private GameBoardRenderer gameBoard;
	private GameHistoryText ght;
	private EvalBar evalBar;
	
	public GameScreen(Game game, Runnable onNewGame) {
		optionsBar = new JPanel();
		gameBoard = new GameBoardRenderer(game);
		ght = new GameHistoryText(game);
		evalBar = new EvalBar(game);
		this.setLayout(new GridBagLayout());
		GridBagConstraints c = new GridBagConstraints();
		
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

		optionsBar.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		
		optionsBar.setLayout(new BoxLayout(optionsBar,BoxLayout.X_AXIS));
		JButton jb = new JButton("New Game");
		optionsBar.add(jb);
		jb.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				onNewGame.run();
			}
		});
		
		JButton undo = new JButton("Undo");
		optionsBar.add(undo);
		undo.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				game.undoMove();
				if (!gameBoard.isMultiplayer()) {
					game.undoMove();
				}
				gameBoard.refresh();
			}
		});
		
		JButton redo = new JButton("Redo");
		optionsBar.add(redo);
		redo.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				game.redoMove();
				if (!gameBoard.isMultiplayer()) {
					game.redoMove();
				}
				gameBoard.refresh();
			}
		});
	}
	
	public GameBoardRenderer getBoard() {
		return gameBoard;
	}
	
	public EvalBar getEvalBar() {
		return evalBar;
	}
}
