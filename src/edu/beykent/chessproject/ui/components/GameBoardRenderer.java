package edu.beykent.chessproject.ui.components;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.JOptionPane;

import edu.beykent.chessproject.game.Game;
import edu.beykent.chessproject.game.GameEventAdapter;
import edu.beykent.chessproject.game.GameEventListener;
import edu.beykent.chessproject.game.GameEventListenerPriority;
import edu.beykent.chessproject.ui.UiUtils;

public class GameBoardRenderer extends JPanel{
	
	boolean isGamePlaying;
	boolean isPlayerWhite;
	boolean isGameMultiplayer;
	
	Game game;
	
	int rowAmount = 8;
	int columnAmount = 8;
	
	String selectedCell;
	String lastMoveFrom;
	String lastMoveTo;
	
	Color darkColor;
	Color lightColor;
	Color highlightColor;
	Color lastMoveHighlightColor;
	Color checkColor;
	
	private int squareSize;
	private int boardX;
	private int boardY;
	private int boardSize;
	
	//misc Images
	Image circleTake;
	Image circleValid;
	
	public GameBoardRenderer(Game game) {
		this.isGamePlaying = false;
		this.isPlayerWhite = true;
		this.isGameMultiplayer = true;
		
		this.darkColor = new Color(25,25,112);
		this.lightColor = new Color(224,255,255);
		this.highlightColor = new Color(65,105,225);
		this.lastMoveHighlightColor = new Color(65,105,225);
		this.checkColor = Color.RED;

		this.game = game;
		lastMoveFrom = "";
		lastMoveTo = "";
		selectedCell = "";
		game.addGameEventListener(GameEventListenerPriority.HIGH_PRIORITY, new GameEventAdapter() {
			@Override
			public void onGameStart(String boardFen) {
				isGamePlaying = true;
				refresh();
			}

			@Override
			public String onPromotion() {
				return promotion();
			}

			@Override
			public void onGameOver(String gameState) {
				refresh();
				isGamePlaying = false;
				String gameOverString = "";
				if(gameState.equals("WW")) {
					gameOverString = "White won";
				}
				else if(gameState.equals("BW")) {
					gameOverString = "Black won";
				}
				else if(gameState.equals("D")) {
					gameOverString = "Draw";
				}
				JOptionPane.showMessageDialog(null, gameOverString);
			}
			
			@Override
			public void onUndoMove(String undoneMove, String lastMove) {
				isGamePlaying = true;
				lastMoveFrom = undoneMove;
				lastMoveTo = lastMove;
			}
			
			@Override
			public void onPieceMoved(String movedFrom, String movedTo, String promotedTo, boolean isWhite) {
				lastMoveFrom = movedFrom;
				lastMoveTo = movedTo;
				refreshImmediatly();
			}
		});
		
		circleTake = UiUtils.loadImage("/sprites/misc/circleTake.png"); 
		circleValid = UiUtils.loadImage("/sprites/misc/validCircle.png");
		
		addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				if (e.getButton() == MouseEvent.BUTTON1) {
				handleClick(e.getX(),e.getY());
				} else if (e.getButton() == MouseEvent.BUTTON3) {
					System.out.println("RightClick");
				}
			}
		});
	}
	
	public void refresh() {
		if (!isGamePlaying) {
			return;
		}
		this.repaint();
	}
	
	public void refreshImmediatly() {
		if (!isGamePlaying) {
			return;
		}
		this.paintImmediately(0, 0, getWidth(), getHeight());;
	}
	
	String promotion() {
		refresh();
		String[] buttons = {"Queen", "Rook", "Bishop", "Knight"};
		int choice = JOptionPane.showOptionDialog(null, "Select a piece to promote", "Promotion", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, buttons, null);
		switch(choice) {
		case 0:
			return "Q";
		case 1:
			return "R";
		case 2:
			return "B";
		case 3:
			return "N";
		}
		return "Q";
	}
	
	public void stopGame() {
		isGamePlaying = false;
	}
	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		Graphics2D g2 = (Graphics2D)g;
		
		int screenHeight = getSize().height;
		int screenWidth = getSize().width;
		
		squareSize = Math.min(screenWidth / 8, screenHeight / 8);
		boardSize = squareSize * 8;
		
		boardX = Math.abs(screenWidth - boardSize) / 2;
		boardY = Math.abs(screenHeight - boardSize) / 2;
		
		//Draw Board
		boolean color = false;
		for (int row = 0; row < rowAmount; row++) {
			for (int column = 0; column < columnAmount; column++) {
				if (color) {
					g2.setColor(darkColor);
				}
				else {
					g2.setColor(lightColor);
					
				}
				color = !color;
				g2.fillRect(boardX + column*squareSize, boardY + row*squareSize, squareSize , squareSize);
			}
			color = !color;
		}
		
		//Highlight Check
		if (game.isWhiteInCheck()) {
			String whiteKingPos = game.getWhiteKingPosition();
			g2.setColor(checkColor);
			g2.fillRect(boardX + game.uciToColumn(whiteKingPos) * squareSize, boardY + game.uciToRow(whiteKingPos) * squareSize, squareSize, squareSize);
		}
		
		if (game.isBlackInCheck()) {
			String blackKingPos = game.getBlackKingPosition();
			g2.setColor(checkColor);
			g2.fillRect(boardX + game.uciToColumn(blackKingPos) * squareSize, boardY + game.uciToRow(blackKingPos) * squareSize, squareSize, squareSize);
		}
		
		//Highlight Selected Square
		if (selectedCell != null || !selectedCell.isEmpty()) {
			g2.setColor(highlightColor);
			g2.fillRect(boardX + game.uciToColumn(selectedCell) * squareSize, boardY + game.uciToRow(selectedCell) * squareSize, squareSize, squareSize);
		}
		
		//Last Move highlight
		if (lastMoveFrom != null || !lastMoveFrom.isEmpty()) {
			g2.setColor(highlightColor);
			g2.fillRect(boardX + game.uciToColumn(lastMoveFrom) * squareSize, boardY + game.uciToRow(lastMoveFrom) * squareSize, squareSize, squareSize);
		}
		
		if (lastMoveTo != null || !lastMoveTo.isEmpty()) {
			g2.setColor(highlightColor);
			g2.fillRect(boardX + game.uciToColumn(lastMoveTo) * squareSize, boardY + game.uciToRow(lastMoveTo) * squareSize, squareSize, squareSize);
		}
			
		//Draw Pieces
		for (int row = 0; row < 8; row++) {
			for (int col = 0; col < 8; col++) {
				Image img = game.getPieceImage(game.positionToUci(row,col));
				if (img != null) {
					g2.drawImage(img, boardX + col * squareSize, boardY + row * squareSize, squareSize, squareSize, this);
				}
			}
		}
		
		//Draw isValidMove
		for (int row = 0; row < 8; row++) {
			for (int col = 0; col < 8; col ++) {
				String targetCell = game.positionToUci(row, col);
				String move = selectedCell + targetCell;
				if (selectedCell.isEmpty()) {
					continue;
				}
				if (!game.isMoveValid(move)) {
					continue;
				}
				String p = game.getPiece(targetCell);
				Image img = circleValid;
				if (p != null) {
					img = circleTake;
				}
				g2.drawImage(img, boardX + col * squareSize, boardY + row * squareSize, squareSize, squareSize, this);
				System.out.println("Valid square found at"+ " " + targetCell);
			}
		}
	}
	
	private boolean isOwnPiece(String square) {
		if (game.getPiece(square) == null) {
			return false;
		}
		boolean pieceIsWhite = game.getIsPieceWhite(square);
		if (isGameMultiplayer) {
			return pieceIsWhite == game.getIsWhitesTurn();
		}
		return isPlayerWhite == game.getIsPieceWhite(square);
	}
	
	public void handleClick(int x, int y) {
		if (!isGamePlaying) {
			return;
		}
		if (x < boardX || x > (boardX + boardSize)){
			return;
		}
		if (y < boardY || y > (boardY + boardSize)){
			return;
		}
		
		int column = (x - boardX) / squareSize;
		int row = (y - boardY) / squareSize;
		String currentCell = game.positionToUci(row, column);
		boolean isPieceMovable = isOwnPiece(currentCell);
		
		if (isPieceMovable) {
			selectedCell = currentCell;
		}
		else {
			if (selectedCell.isEmpty()) {
				return;
			}
			String movedToCell = game.positionToUci(row, column);
			String move = selectedCell + movedToCell;
			System.out.print("CLICKED " + selectedCell + " FROM: " + movedToCell);
			if (game.isMoveValid(move)) {
				game.playMove(move);
				selectedCell = "";
				System.out.println("AND MOVED: " + selectedCell);
			}
		}
		
		refresh();
	}
	public void handleRightClick() {
		System.out.println("RightClick");	
	}

	public void setWhiteTeam() {
		isPlayerWhite = true;
	}
	
	public void setBlackTeam() {
		isPlayerWhite = false;
	}
	
	public void setMultiplayer(boolean isMulti) {
		isGameMultiplayer = isMulti;
	}
	
	public boolean isMultiplayer(){
		return isGameMultiplayer;
	}
	
	public boolean isPlayerWhite() {
		return isPlayerWhite();
	}
}
	
	
