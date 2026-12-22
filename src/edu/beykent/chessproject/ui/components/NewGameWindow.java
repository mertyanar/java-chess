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
import javax.swing.JComboBox;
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
import edu.beykent.chessproject.engine.EngineWithEloSettings;
import edu.beykent.chessproject.game.Game;

public class NewGameWindow extends JPanel {
	private final int MIN_ELO = 1320;
	private final int MAX_ELO = 3190;
	private final int COMPONENT_DISTANCE = 50;
	
	private Game game;
	private GameBoardRenderer gameBoard;
	private EvalBar evalBar;
	private Engine[] engines;
	private Engine selectedEngine;
	private JPanel eloSettingsPanel;
	
	private JTextField fenStringInput;
	private JTextField difficultyTextInput;
	
	private int elo;
	private boolean isGameWhite;
	private boolean isGameMultiplayer;
	
	public NewGameWindow(Game game, GameBoardRenderer gameBoard, EvalBar evalBar, Engine[] engines) {
		this.game = game;
		this.gameBoard = gameBoard;
		this.evalBar = evalBar;
		this.engines = engines;
		this.selectedEngine = engines[0];
		this.setBackground(Color.LIGHT_GRAY);
		this.setBorder(BorderFactory.createBevelBorder(BevelBorder.LOWERED));
		this.setLayout(new BorderLayout());
		
		this.isGameMultiplayer = true;
		this.isGameWhite = true;
		
		JLabel textLabel = new JLabel("New Game Window");
		add(textLabel,BorderLayout.NORTH);

		JPanel contentPanel = new JPanel();
		
		contentPanel.setLayout(new BoxLayout(contentPanel,BoxLayout.Y_AXIS));
		contentPanel.add(Box.createVerticalStrut(COMPONENT_DISTANCE));
		
		contentPanel.add(createEngineSelectionPanel());
		contentPanel.add(Box.createVerticalStrut(COMPONENT_DISTANCE));
		
		contentPanel.add(createFenPanel());
		contentPanel.add(Box.createVerticalStrut(COMPONENT_DISTANCE));
		
		eloSettingsPanel = createEloPanel();
		contentPanel.add(eloSettingsPanel);
		contentPanel.add(Box.createVerticalStrut(COMPONENT_DISTANCE));

		contentPanel.add(createGameModeSelectionPanel());
		contentPanel.add(Box.createVerticalStrut(COMPONENT_DISTANCE));
		
		add(contentPanel);
		
		JButton confirmButton = new JButton("Submit");
		confirmButton.setFocusable(false);
		confirmButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				submit();
			}
		});
		add(confirmButton,BorderLayout.SOUTH);
	}
	
	private JPanel createFenPanel() {
		JPanel fenPanel = new JPanel(new BorderLayout());
		
		fenStringInput = new JTextField();
		fenStringInput.setFocusable(true);
		
		fenPanel.add(new JLabel("Enter a valid FEN string (Leave it blank for default):"),BorderLayout.NORTH);
		fenPanel.add(fenStringInput, BorderLayout.CENTER);
		fenPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, fenPanel.getPreferredSize().height));
		return fenPanel;
	}
	
	private JPanel createEngineSelectionPanel() {
		JPanel engineSelectPanel = new JPanel(new BorderLayout());
		
		JComboBox engineSelectMenu = new JComboBox(engines);
		
		engineSelectMenu.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				JComboBox cb = (JComboBox)(e.getSource());
				System.out.print(cb.getSelectedIndex());
				selectedEngine = engines[cb.getSelectedIndex()];
				eloSettingsPanel.setVisible(selectedEngine instanceof EngineWithEloSettings);
			}
		});

		engineSelectPanel.add(new JLabel("Select an engine to use"),BorderLayout.NORTH);
		engineSelectPanel.add(engineSelectMenu);
		
		return engineSelectPanel;
	}
	
	private JPanel createEloPanel() {
		JPanel eloPanel = new JPanel(new BorderLayout());
		
		JSlider difficultySlider = new JSlider();
		difficultyTextInput = new JTextField();

		difficultySlider.setFocusable(false);
		difficultyTextInput.setFocusable(false);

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
		
		eloPanel.add(new JLabel("Elo settings for Stockfish: "),BorderLayout.WEST);
		difficultyTextInput.setColumns(4);
		eloPanel.add(difficultySlider,BorderLayout.CENTER);
		eloPanel.add(difficultyTextInput,BorderLayout.EAST);
		eloPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, eloPanel.getPreferredSize().height));
		
		eloPanel.setVisible(selectedEngine instanceof EngineWithEloSettings);
		return eloPanel;
	}
	
	private JPanel createGameModeSelectionPanel() {
		JPanel gameModePanel = new JPanel(new BorderLayout());
		
		JRadioButton isWhite = new JRadioButton("Team: White");
		JRadioButton isBlack = new JRadioButton("Team: Black");
		JRadioButton isMultiplayer = new JRadioButton("Local Game");
		
		isWhite.setFocusable(false);
		isBlack.setFocusable(false);
		isMultiplayer.setFocusable(false);
		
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
		
		gameModePanel.add(new JLabel("Select game mode:"),BorderLayout.NORTH);
		JPanel modeGrid = new JPanel(new GridLayout(1,3,0,0));
		modeGrid.add(isWhite);
		modeGrid.add(isBlack);
		modeGrid.add(isMultiplayer);
		gameModePanel.add(modeGrid,BorderLayout.CENTER);
		gameModePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, gameModePanel.getPreferredSize().height));
		return gameModePanel;
	}
	
	private void submit() {
		this.setVisible(false);
		gameBoard.setMultiplayer(isGameMultiplayer);
		if (isGameWhite) {
			gameBoard.setWhiteTeam();
		}
		else {
			gameBoard.setBlackTeam();
		}
		if(selectedEngine instanceof EngineWithEloSettings eloEngine) {
			eloEngine.setElo(elo);
		}
		selectedEngine.setIsWhite(!isGameWhite);
		for (Engine e: engines) {
			if(e.equals(selectedEngine)) {
				e.setActive(!isGameMultiplayer);
				continue;
			}
			e.setActive(false);
		}
		evalBar.setEngine(selectedEngine);
		game.createBoardFromFen(fenStringInput.getText());
	}
}
