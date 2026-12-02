package edu.beykent.chessproject.ui;

import java.awt.*;
import java.awt.event.*;

import java.util.ArrayList;
import javax.swing.*;	
import java.io.*;
import javax.imageio.*;
	
import edu.beykent.chessproject.game.*;
	
public class Draw extends JPanel implements Runnable {
	//Settings
	public static final int width = 720;
	public static final int height = 720;
	final int FPS = 60;
	
	Thread gameThread;
	//Calls
	Board board = new Board();
	Game game = new Game();
	
	//colors
	public static final int white = 0;
	public static final int black = 1;
	int currentColor = white;
	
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
		loadDrawings();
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
				if (row < 8 && col < 8) {
					//row column test
					System.out.println("row " + row + ", col " + col
						+ " (" + (char) ('a' + col) + (8 - row) + ")");
				//functions here (connect it to game.java) sob
					
				
				}
			}
		});
	}
	
	private Image loadImage(String path) {
		java.net.URL url = getClass().getResource(path);
		if (url == null) {
			System.err.println("MISSING IMAGE: " + path);
			return null;
		}
		return new ImageIcon(url).getImage();
	}
	
	private void loadDrawings() {
		System.out.print("Loaded");
		//white pieces
		game.setWhitePawnSprite(loadImage("/pieceSprites/whitepawn.png"));
		game.setWhiteRookSprite(loadImage("/pieceSprites/whiterook.png"));
		game.setWhiteKnightSprite(loadImage("/pieceSprites/whiteknight.png"));
		game.setWhiteBishopSprite(loadImage("/pieceSprites/whitebishop.png"));
		game.setWhiteQueenSprite(loadImage("/pieceSprites/whitequeen.png"));
		game.setWhiteKingSprite(loadImage("/pieceSprites/whiteking.png"));
		
		//black pieces
		game.setBlackPawnSprite(loadImage("/pieceSprites/blackpawn.png"));
		game.setBlackRookSprite(loadImage("/pieceSprites/blackrook.png"));
		game.setBlackKnightSprite(loadImage("/pieceSprites/blackknight.png"));
		game.setBlackBishopSprite(loadImage("/pieceSprites/blackbishop.png"));
		game.setBlackQueenSprite(loadImage("/pieceSprites/blackqueen.png"));
		game.setBlackKingSprite(loadImage("/pieceSprites/blackking.png"));
		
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
				Image img = game.getPieceImage(game.positionToUCI(row,col));
				if (img != null) {
					g2.drawImage(img, boardX + col * size, boardY + row * size, size, size, null);
				}
			}
		}
	}
}
