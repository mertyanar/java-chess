package edu.beykent.chessproject.ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import edu.beykent.chessproject.game.Game;
import edu.beykent.chessproject.game.GameEventListener;

public class GameHistoryText extends JPanel implements GameEventListener{
	Game game;
	JPanel gridPanel;
	
	public GameHistoryText(Game game) {	
		this.game = game;
		game.addGameEventListener(this);
		
		this.setLayout(new BorderLayout());
		
		gridPanel = new JPanel();
		gridPanel.setLayout(new GridLayout(0,3,5,2));
		gridPanel.setOpaque(false);
		
		JPanel wrapper = new JPanel();
		wrapper.setLayout(new BorderLayout());
		wrapper.setOpaque(false);
		wrapper.add(gridPanel,BorderLayout.NORTH);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setViewportView(wrapper);
		scrollPane.setOpaque(false);
		scrollPane.getViewport().setOpaque(false);
		scrollPane.setBorder(null);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		
		this.add(scrollPane,BorderLayout.CENTER);
		this.setPreferredSize(new Dimension(75,0));
		
		refresh();
	}

	public void refresh() {
		gridPanel.removeAll();
		
		int gridColumn = 0;
		
		String gameHistory = game.getMoveHistoryAsPgi();
		for (String part : gameHistory.split("\\s+")) {
			if (!part.isEmpty()) {
				JLabel pgnTextLabel = new JLabel();
				char firstChar = part.charAt(0);
				if(Character.isUpperCase(firstChar) && firstChar != 'O') {
					Image pieceImage = game.getImageFromChar(firstChar,(gridColumn == 1));
					Image scaledImage = pieceImage.getScaledInstance(32, 32, Image.SCALE_SMOOTH);
					pgnTextLabel.setIcon(new ImageIcon(scaledImage));
				}
				pgnTextLabel.setText(part);
				gridPanel.add(pgnTextLabel);
				gridColumn ++;
				gridColumn = gridColumn % 3;
			}
		}
		
		gridPanel.revalidate();
		gridPanel.repaint();
	}
	
	@Override
	public void onPieceTaken(String takenOn) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onGameStart(String fen) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String onPromotion() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void onGameOver(String gameState) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onUnderCheck(String team) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onPieceMoved(String movedFrom, String movedTo, String promotedTo, boolean isWhite) {
		refresh();
		
	}

	@Override
	public void onUndoMove(String undoneMove, String lastMove) {
		refresh();
		
	}

	@Override
	public void onRedoMove(String moveRedone) {
		// TODO Auto-generated method stub
		
	}
}
