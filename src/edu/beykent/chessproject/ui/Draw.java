package edu.beykent.chessproject.ui;

import java.awt.*;
import java.awt.event.*;

import java.util.ArrayList;
import javax.swing.*;	
import java.io.*;
import javax.imageio.*;
	
import edu.beykent.chessproject.game.*;
	
public class Draw extends JPanel implements Runnable , GameEventListener {
	//Settings
	public static final int width = 720;
	public static final int height = 720;
	final int FPS = 60;
	private String selectedSquare = null;
	
	Thread gameThread;
	//Calls
	Board board = new Board();
	Game game = new Game();
	
	//colors
	public static final int white = 0;
	public static final int black = 1;
	int currentColor = white;
	
	//Misc Images
	Image validCircle;
	
	private int squareSize() {
	return Math.min(getWidth() / 9, getHeight() / 9);
	}
	private int boardX() {
		return (getWidth() - squareSize() * 8) / 2;
	}
	private int boardY() {
		return (getHeight() - squareSize() * 8) / 2;
	}
	//Constructor
	public Draw() {
		setPreferredSize(new Dimension(width,height));
		setBackground(Color.DARK_GRAY);
		validCircle = loadImage("/sprites/misc/validCircle.png");
		loadPieceImages();
		game.addGameEventListener(this);
		game.createDefaultBoard();
		
		//Mouse Listener to handle click functions
		addMouseListener(new MouseAdapter() {
		    @Override
		    public void mousePressed(MouseEvent e) {
		        int size = squareSize();
		        int x = e.getX() - boardX();
		        int y = e.getY() - boardY();
		        if (x < 0 || y < 0) return;

		        int col = x / size;
		        int row = y / size;
		        if (row >= 8 || col >= 8) return;
		        if (e.getButton() == MouseEvent.BUTTON1) {
		        handleClick(game.positionToUci(row, col));
		        }
		    }
		});
	}
	
	private void handleClick(String square) {
	    if (selectedSquare == null) {
	        if (isOwnPiece(square)) selectedSquare = square;
	    } else if (square.equals(selectedSquare)) {
	        selectedSquare = null;
	    } else if (isOwnPiece(square)) {
	        selectedSquare = square;
	    } else {
	        String move = selectedSquare + square;
	        if (game.isMoveValid(move)) {
	            game.playMove(move);
	        }
	        selectedSquare = null;
	    }
	    repaint();
	}
	
	private void handleRightClick(String square) {
		//I was planning to do drawing lines to plan the game but it includes math (im lazy yk)
	}
	
	private boolean isOwnPiece(String square) {
	String p = game.getPiece(square);
	if (p == null)
	return false;
	boolean pieceIsWhite = Character.isUpperCase(p.charAt(0));
	return pieceIsWhite == game.getIsWhitesTurn();
	}
	
	@Override
	public String onPromotion() {
		return "Q";
	}

	@Override
	public void onGameOver(String state) {
		if (state.equals("WW")) {
			JOptionPane.showMessageDialog(this, "White won");
		} else if (state.equals("BW")) {
			JOptionPane.showMessageDialog(this, "Black won");
		} else {
			JOptionPane.showMessageDialog(this, "Draw");
		}
	}

	@Override public void onPieceTaken(String takenOn) {}
	@Override public void onGameStart(String fen) {}
	@Override public void onUnderCheck(String team) {}
	@Override public void onPieceMoved(String from, String to, String promotedTo,boolean isWhite) {}
	

	private Image loadImage(String path) {
		java.net.URL url = getClass().getResource(path);
		if (url == null) {
			System.err.println("MISSING IMAGE: " + path);
			return null;
		}
		return new ImageIcon(url).getImage();
	}
	
	private void loadPieceImages() {
		String pieceSpritesFolder = "/sprites/pieceSprites/";
		System.out.print("Loaded");
		//white pieces
		game.setWhitePawnSprite(loadImage(pieceSpritesFolder + "whitepawn.png"));
		game.setWhiteRookSprite(loadImage(pieceSpritesFolder + "whiterook.png"));
		game.setWhiteKnightSprite(loadImage(pieceSpritesFolder + "whiteknight.png"));
		game.setWhiteBishopSprite(loadImage(pieceSpritesFolder + "whitebishop.png"));
		game.setWhiteQueenSprite(loadImage(pieceSpritesFolder + "whitequeen.png"));
		game.setWhiteKingSprite(loadImage(pieceSpritesFolder + "whiteking.png"));
		
		//black pieces
		game.setBlackPawnSprite(loadImage(pieceSpritesFolder + "blackpawn.png"));
		game.setBlackRookSprite(loadImage(pieceSpritesFolder + "blackrook.png"));
		game.setBlackKnightSprite(loadImage(pieceSpritesFolder + "blackknight.png"));
		game.setBlackBishopSprite(loadImage(pieceSpritesFolder + "blackbishop.png"));
		game.setBlackQueenSprite(loadImage(pieceSpritesFolder + "blackqueen.png"));
		game.setBlackKingSprite(loadImage(pieceSpritesFolder + "blackking.png"));
	}
	
	public void launchgame() {
		gameThread = new Thread(this);
		gameThread.start();
	}
	
	public void setPieces() {
		
	}
	//Loop Engine
	@Override
	public void run() {
		//Loop
		//drawInterval is 1 second measured in nanoseconds to keep it precise
		double drawInterval = 1_000_000_000.0 / FPS;
		double delta = 0;
		long lastTime = System.nanoTime();
			while (gameThread != null) {
			  long currentTime = System.nanoTime();
		     
		      delta += (currentTime - lastTime) / drawInterval;
		      lastTime = currentTime;
	
		if (delta >= 1) {
			update();
			repaint();
			delta--;
			}
		try {
			Thread.sleep(1);
		} catch (InterruptedException e) {
			return;
		}
		}
	}
	
	// Brain
	private void update() {
	}
	
	//Draw
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		Graphics2D g2 = (Graphics2D)g;
		
		int screenHeight = getSize().height;
		int screenWidth = getSize().width;
		
		int squareSize = Math.min(screenWidth / 9, screenHeight / 9);
		int boardSize = squareSize * 8;
		
		int boardX = Math.abs(screenWidth - boardSize) / 2;
		int boardY = Math.abs(screenHeight - boardSize) / 2;
		
		board.draw(g2,boardX,boardY,squareSize);
		
		int size = squareSize;
		for (int row = 0; row < 8; row++) {
			for (int col = 0; col < 8; col++) {
				String sq = game.positionToUci(row, col);
				
				if (sq.equals(selectedSquare)) {
				    g2.setColor(new Color(255, 255, 0, 120));
				    g2.fillRect(boardX + col * size, boardY + row * size, size, size);
				} else if (selectedSquare != null && game.isMoveValid(selectedSquare + sq)) {
				    g2.setColor(new Color(0, 200, 0, 110));
					g2.drawImage(validCircle, boardX + col * size, boardY + row * size, size, size, null);
				}
				
				Image img = game.getPieceImage(game.positionToUci(row,col));
				if (img != null) {
					g2.drawImage(img, boardX + col * size, boardY + row * size, size, size, null);
				}
			}
		}
	}
	@Override
	public void onUndoMove(String undoneMove, String lastMove) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void onRedoMove(String moveRedone) {
		// TODO Auto-generated method stub
		
	}
}
