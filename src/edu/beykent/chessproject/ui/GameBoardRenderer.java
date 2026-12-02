package edu.beykent.chessproject.ui;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;

import javax.swing.JPanel;

import edu.beykent.chessproject.game.Game;

public class GameBoardRenderer extends JPanel{
	Game game;
	
	int rowAmount = 8;
	int columnAmount = 8;
	int squareSize = 100;
	int halfSquareSize = 50;
	
	int selectedCellX = 3;
	int selectedCellY = 2;
	
	Color darkColor;
	Color darkHighlight;
	Color lightColor;
	Color lightHighlight;
	
	public GameBoardRenderer(Game game) {
		this.darkColor = new Color(25,25,112);
		this.darkHighlight = new Color(65,105,225);
		this.lightColor = new Color(224,255,255);
		this.lightHighlight = this.darkHighlight;
		this.game = game;
	}
	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		Graphics2D g2 = (Graphics2D)g;
		
		int screenHeight = getSize().height;
		int screenWidth = getSize().width;
		
		int squareSize = Math.min(screenWidth / 8, screenHeight / 8);
		int boardSize = squareSize * 8;
		
		int boardX = Math.abs(screenWidth - boardSize) / 2;
		int boardY = Math.abs(screenHeight - boardSize) / 2;
		
		boolean color = false;
		for (int row = 0; row < rowAmount; row++) {
			for (int column = 0; column < columnAmount; column++) {
				if (color) {
					if (selectedCellX == row && selectedCellY == column) {
						g2.setColor(darkHighlight);
					}
					else {
						g2.setColor(darkColor);
					}
				}
				else {
					if (selectedCellX == row && selectedCellY == column) {
						g2.setColor(lightHighlight);
					}
					else {
						g2.setColor(lightColor);
					}
					
				}
				color = !color;
				g2.fillRect(boardX + column*squareSize, boardY + row*squareSize, squareSize , squareSize);
			}
			color = !color;
		}
		
		for (int row = 0; row < 8; row++) {
			for (int col = 0; col < 8; col++) {
				Image img = game.getPieceImage(game.positionToUCI(row,col));
				if (img != null) {
					g2.drawImage(img, boardX + col * squareSize, boardY + row * squareSize, squareSize, squareSize, null);
				}
			}
		}
	}
}
