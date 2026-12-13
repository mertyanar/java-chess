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
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import edu.beykent.chessproject.engine.Engine;
import edu.beykent.chessproject.game.Game;

public class NewGameWindow extends JPanel {
	private final int MIN_ELO = 1320;
	private final int MAX_ELO = 3190;
	
	private Game game;
	private GameBoardRenderer gameBoard;
	private Engine engine;
	
	private JTextField fenStringInput;
	private JButton confirmButton;
	private JSlider difficultySlider;
	private JTextField difficultyTextInput;
	private JRadioButton isWhite,isBlack,isMultiplayer;
	
	private int elo;
	private boolean isGameWhite;
	private boolean isGameMultiplayer;
	
	public NewGameWindow(Game game, GameBoardRenderer gameBoard, Engine engine) {
		this.game = game;
		this.gameBoard = gameBoard;
		this.engine = engine;
		this.setBackground(Color.LIGHT_GRAY);
		this.setBorder(BorderFactory.createBevelBorder(BevelBorder.LOWERED));
		this.setLayout(new BorderLayout());
		
		this.isGameMultiplayer = true;
		this.isGameWhite = true;
		
		JLabel textLabel = new JLabel("New Game Window");
		fenStringInput = new JTextField();
		difficultySlider = new JSlider();
		difficultyTextInput = new JTextField();
		confirmButton = new JButton("Submit");
		isWhite = new JRadioButton("Team: White");
		isBlack = new JRadioButton("Team: Black");
		isMultiplayer = new JRadioButton("Local Game");
		
		fenStringInput.setFocusable(true);
		difficultySlider.setFocusable(false);
		difficultyTextInput.setFocusable(false);
		confirmButton.setFocusable(false);
		isWhite.setFocusable(false);
		isBlack.setFocusable(false);
		isMultiplayer.setFocusable(false);

		elo = difficultySlider.getValue() * (MAX_ELO - MIN_ELO) / 100 + MIN_ELO;
		difficultyTextInput.setText(String.valueOf(elo));
		difficultySlider.addChangeListener(new ChangeListener() {
			@Override
			public void stateChanged(ChangeEvent e) {
				JSlider source = (JSlider) e.getSource();
				if (!source.getValueIsAdjusting()) {
					elo = source.getValue() * (MAX_ELO - MIN_ELO) / 100 + MIN_ELO;
					difficultyTextInput.setText(String.valueOf(elo));
				}
			}
		});
		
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
				isGameWhite = true;
				isGameMultiplayer = false;
			}
		});
		isBlack.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				isBlack.setSelected(true);
				isWhite.setSelected(false);
				isMultiplayer.setSelected(false);
				isGameWhite = false;
				isGameMultiplayer = false;
			}
		});
		isMultiplayer.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				isMultiplayer.setSelected(true);
				isBlack.setSelected(false);
				isWhite.setSelected(false);
				isGameWhite = true;
				isGameMultiplayer = true;
			}
		});
		isMultiplayer.setSelected(true);
		
		add(textLabel,BorderLayout.NORTH);
		
		JPanel contentPanel = new JPanel();
		contentPanel.setLayout(new BoxLayout(contentPanel,BoxLayout.Y_AXIS));
		contentPanel.add(Box.createHorizontalStrut(3));
		
		//placeholder
		JPanel fenPanel = new JPanel(new BorderLayout());
		fenPanel.add(new JLabel("Enter a valid FEN string (Leave it blank for default):"),BorderLayout.NORTH);
		//fenPanel.add(new JLabel("Enter FEN: <pieces> <w|b> [KQkq] [-] [0] [1] (Leave blank for default):"), BorderLayout.NORTH);
		fenPanel.add(fenStringInput, BorderLayout.CENTER);
		//JLabel fenHint = new JLabel("Example: r1bqkbnr/pp1ppppp/2n5/2p5/4P3/5N2/PPPP1PPP/RNBQKB1R w KQkq - 2 3");
		//fenHint.setForeground(Color.DARK_GRAY);
		//fenPanel.add(fenHint, BorderLayout.SOUTH);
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
		this.setVisible(false);
		gameBoard.setMultiplayer(isGameMultiplayer);
		if (isGameWhite) {
			gameBoard.setWhiteTeam();
		}
		else {
			gameBoard.setBlackTeam();
		}
		engine.setElo(elo);
		engine.setGameLocal(isGameMultiplayer);
		engine.setIsWhite(!isGameWhite);
		game.createBoardFromFen(fenStringInput.getText());
	}
}
