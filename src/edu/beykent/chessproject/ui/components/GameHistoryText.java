package edu.beykent.chessproject.ui.components;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;

import edu.beykent.chessproject.game.Game;
import edu.beykent.chessproject.game.GameEventListener;

public class GameHistoryText extends JPanel implements GameEventListener{
	Font textFont = new Font(Font.MONOSPACED, Font.PLAIN, 24);
	
	Game game;
	JPanel gridPanel;
	JScrollPane scrollPane;
	
	GridBagConstraints gridSettings;
	
	public GameHistoryText(Game game) {	
		this.game = game;
		game.addGameEventListener(this);
		
		this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		this.setLayout(new BorderLayout());
		
		gridPanel = new JPanel();
		//gridPanel.setLayout(new GridLayout(0,3,5,2));
		gridPanel.setLayout(new GridBagLayout());
		gridPanel.setOpaque(false);
		
		gridSettings = new GridBagConstraints();
		gridSettings.fill = GridBagConstraints.HORIZONTAL;
		gridSettings.anchor = GridBagConstraints.WEST;
		
		JPanel wrapper = new JPanel();
		wrapper.setLayout(new BorderLayout());
		wrapper.setOpaque(false);
		wrapper.add(gridPanel,BorderLayout.NORTH);
		
		scrollPane = new JScrollPane();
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
		int gridRow = 0;
		
		String gameHistory = game.getMoveHistoryAsPgi();
		for (String part : gameHistory.split("\\s+")) {
			if (!part.isEmpty()) {
				JLabel pgnTextLabel = new JLabel();
				pgnTextLabel.setFont(textFont);
				char firstChar = part.charAt(0);
				Image pieceImage;
				if(Character.isUpperCase(firstChar)) {
					if(Character.toUpperCase(firstChar) == 'O') {
						if (gridColumn == 1) {
							pieceImage = game.getWhiteKingSprite();
						}
						else {
							pieceImage = game.getBlackKingSprite();
						}
					}
					else {
						pieceImage = game.getImageFromChar(firstChar,(gridColumn == 1));
					}
				}
				else {
					if (gridColumn == 1) {
						pieceImage = game.getWhitePawnSprite();
					}
					else {
						pieceImage = game.getBlackPawnSprite();
					}
				}
				if (!Character.isDigit(firstChar)) {
					Image scaledImage = pieceImage.getScaledInstance(32, 32, Image.SCALE_SMOOTH);
					pgnTextLabel.setIcon(new ImageIcon(scaledImage));
				}
				
				pgnTextLabel.setText(part);

				gridSettings.weightx = 0;
				if (gridColumn > 0) {
					gridSettings.weightx = 0.5;
				}
				gridSettings.gridx = gridColumn;
				gridSettings.gridy = gridRow;
				gridPanel.add(pgnTextLabel,gridSettings);
				gridColumn ++;
				if (gridColumn >= 3) {
					gridColumn = gridColumn % 3;
					gridRow ++;
				}
			}
		}
		
		gridPanel.revalidate();
		gridPanel.repaint();
		
		SwingUtilities.invokeLater(()->{
			JScrollBar verticalBar = scrollPane.getVerticalScrollBar();
			verticalBar.setValue(verticalBar.getMaximum());
		});
	}
	
	@Override
	public void onPieceTaken(String takenOn) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onGameStart(String fen) {
		refresh();
		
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
		refresh();
		
	}
}
