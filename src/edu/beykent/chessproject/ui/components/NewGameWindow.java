package edu.beykent.chessproject.ui.components;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.border.BevelBorder;

import edu.beykent.chessproject.game.Game;

public class NewGameWindow extends JPanel {
	private Game game;
	
	private JTextField fenStringInput;
	private JButton confirmButton;
	private JSlider difficultySlider;
	private JTextField difficultyTextInput;
	private JRadioButton isWhite,isBlack,isMultiplayer;
	
	public NewGameWindow(Game game, GameBoardRenderer gameBoard) {
		this.game = game;
		this.setBackground(Color.LIGHT_GRAY);
		this.setBorder(BorderFactory.createBevelBorder(BevelBorder.LOWERED));
		this.setLayout(new BorderLayout());
		
		JLabel textLabel = new JLabel("New Game Window");
		fenStringInput = new JTextField();
		difficultySlider = new JSlider();
		difficultyTextInput = new JTextField();
		confirmButton = new JButton("Submit");
		isWhite = new JRadioButton("Team: White");
		isBlack = new JRadioButton("Team: Black");
		isMultiplayer = new JRadioButton("Local Game");
		
		fenStringInput.setFocusable(false);
		difficultySlider.setFocusable(false);
		difficultyTextInput.setFocusable(false);
		confirmButton.setFocusable(false);
		isWhite.setFocusable(false);
		isBlack.setFocusable(false);
		isMultiplayer.setFocusable(false);
		
		confirmButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				submit();
			}
		});
		
		isWhite.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				isWhite.setSelected(true);
				isBlack.setSelected(false);
				isMultiplayer.setSelected(false);
				gameBoard.setWhiteTeam();
				gameBoard.setMultiplayer(false);
			}
		});
		isBlack.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				isBlack.setSelected(true);
				isWhite.setSelected(false);
				isMultiplayer.setSelected(false);
				gameBoard.setBlackTeam();
				gameBoard.setMultiplayer(false);
			}
		});
		isMultiplayer.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				isMultiplayer.setSelected(true);
				isBlack.setSelected(false);
				isWhite.setSelected(false);
				gameBoard.setWhiteTeam();
				gameBoard.setMultiplayer(true);
			}
		});
		isMultiplayer.setSelected(true);
		
		add(textLabel,BorderLayout.NORTH);
		
		JPanel contentPanel = new JPanel();
		contentPanel.setLayout(new BoxLayout(contentPanel,BoxLayout.Y_AXIS));
		contentPanel.add(Box.createHorizontalStrut(3));
		
		JPanel fenPanel = new JPanel(new BorderLayout());
		fenPanel.add(new JLabel("Enter a valid FEN string (Leave it blank for default):"),BorderLayout.NORTH);
		fenPanel.add(fenStringInput,BorderLayout.CENTER);
		fenPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, fenPanel.getPreferredSize().height));
		contentPanel.add(fenPanel);
		contentPanel.add(Box.createHorizontalStrut(3));
		
		JPanel eloPanel = new JPanel(new BorderLayout());
		eloPanel.add(new JLabel("Elo settings for Stockfish: "),BorderLayout.WEST);
		difficultyTextInput.setColumns(4);
		eloPanel.add(difficultySlider,BorderLayout.CENTER);
		eloPanel.add(difficultyTextInput,BorderLayout.EAST);
		eloPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, eloPanel.getPreferredSize().height));
		contentPanel.add(eloPanel);
		contentPanel.add(Box.createHorizontalStrut(3));
		
		JPanel gameModePanel = new JPanel(new BorderLayout());
		gameModePanel.add(new JLabel("Select game mode:"),BorderLayout.NORTH);
		JPanel modeGrid = new JPanel(new GridLayout(1,3,0,0));
		modeGrid.add(isWhite);
		modeGrid.add(isBlack);
		modeGrid.add(isMultiplayer);
		gameModePanel.add(modeGrid,BorderLayout.CENTER);
		gameModePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, gameModePanel.getPreferredSize().height));
		contentPanel.add(gameModePanel);
		contentPanel.add(Box.createHorizontalStrut(3));
		
		add(contentPanel);
		add(confirmButton,BorderLayout.SOUTH);
	}
	
	public void submit() {
		game.createBoardFromFen(fenStringInput.getText());
		this.setVisible(false);
	}
}
