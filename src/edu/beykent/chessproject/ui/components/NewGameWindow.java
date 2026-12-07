package edu.beykent.chessproject.ui.components;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSlider;
import javax.swing.JTextField;

import edu.beykent.chessproject.game.Game;

public class NewGameWindow extends JPanel {
	private Game game;
	
	private JTextField fenStringInput;
	private JButton confirmButton;
	private JSlider difficultySlider;
	private JRadioButton isWhite,isBlack,isMultiplayer;
	
	public NewGameWindow(Game game, GameBoardRenderer gameBoard) {
		this.game = game;
		JLabel textLabel = new JLabel("New Game Window");
		fenStringInput = new JTextField();
		fenStringInput.setPreferredSize(new Dimension(400,20));
		difficultySlider = new JSlider();
		difficultySlider.setFocusable(false);
		confirmButton = new JButton("Submit");
		confirmButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				submit();
			}
		});
		isWhite = new JRadioButton("Team: White");
		isBlack = new JRadioButton("Team: Black");
		isMultiplayer = new JRadioButton("Local Game");
		
		isWhite.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				isBlack.setSelected(false);
				isMultiplayer.setSelected(false);
				gameBoard.setWhiteTeam();
				gameBoard.setMultiplayer(false);
			}
		});
		isBlack.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				isWhite.setSelected(false);
				isMultiplayer.setSelected(false);
				gameBoard.setBlackTeam();
				gameBoard.setMultiplayer(false);
			}
		});
		isMultiplayer.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				isBlack.setSelected(false);
				isWhite.setSelected(false);
				gameBoard.setWhiteTeam();
				gameBoard.setMultiplayer(true);
			}
		});
		isMultiplayer.setSelected(true);
		
		add(textLabel);
		add(fenStringInput);
		add(difficultySlider);
		this.setBackground(Color.LIGHT_GRAY);
		add(isWhite);
		add(isBlack);
		add(isMultiplayer);
		
		
		add(confirmButton);
	}
	
	public void submit() {
		game.createBoardFromFen(fenStringInput.getText());
		this.setVisible(false);
	}
}
