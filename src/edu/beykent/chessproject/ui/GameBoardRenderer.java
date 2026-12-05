package edu.beykent.chessproject.ui;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import edu.beykent.chessproject.game.Game;
import edu.beykent.chessproject.game.GameEventListener;

public class GameBoardRenderer extends JPanel implements GameEventListener{
	
	boolean isPlayerWhite;
	boolean isGameMultiplayer;
	
	Game game;
	
	int rowAmount = 8;
	int columnAmount = 8;
	
	String selectedCell;
	
	Color darkColor;
	Color lightColor;
	Color highlightColor;
	Color checkColor;
	
	private int squareSize;
	private int boardX;
	private int boardY;
	private int boardSize;
	
	//misc Images
	Image circleTake;
	Image circleValid;
	
	//TODO: Get rid of duplicate loadImage 
	public Image loadImage(String path) {
		java.net.URL url = getClass().getResource(path);
		if (url == null) {
			System.err.println("MISSING IMAGE: " + path);
			return null;
		}
		return new ImageIcon(url).getImage();
	}
	
	public GameBoardRenderer(Game game) {
		this.isPlayerWhite = true;
		this.isGameMultiplayer = true;
		
		this.darkColor = new Color(25,25,112);
		this.lightColor = new Color(224,255,255);
		this.highlightColor = new Color(65,105,225);
		this.checkColor = Color.RED;

		this.game = game;
		game.addGameEventListener(this);
		selectedCell = "";
		
		circleTake = loadImage("/sprites/misc/circleTake.png"); 
		circleValid = loadImage("/sprites/misc/validCircle.png");
		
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
		if (!selectedCell.isEmpty()) {
			g2.setColor(highlightColor);
			g2.fillRect(boardX + game.uciToColumn(selectedCell) * squareSize, boardY + game.uciToRow(selectedCell) * squareSize, squareSize, squareSize);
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
		
		repaint();
	}
	public void handleRightClick() {
	System.out.println("RightClick");	
	}

	@Override
	public void onPieceTaken(String takenOn) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onGameStart(String boardFen) {
		repaint();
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
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onUndoMove(String undoneMove, String lastMove) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onRedoMove(String moveRedone) {
		// TODO Auto-generated method stub
		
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
	
	
