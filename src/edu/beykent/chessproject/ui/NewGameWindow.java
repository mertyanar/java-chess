package edu.beykent.chessproject.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;

import edu.beykent.chessproject.game.Game;

public class NewGameWindow extends JPanel {
	private Game game;
	
	private JTextField fenStringInput;
	private JButton confirmButton;
	private JSlider difficultySlider;
	
	public NewGameWindow(Game game) {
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
		add(textLabel);
		add(fenStringInput);
		add(difficultySlider);
		add(confirmButton);
		this.setBackground(Color.LIGHT_GRAY);
	}
	
	public void submit() {
		game.createBoardFromFen(fenStringInput.getText());
		this.setVisible(false);
	}
}
