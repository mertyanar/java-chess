package edu.beykent.chessproject.ui;

	import java.awt.*;

public class Board {
	//Settings
	final int max_columns = 8;
	final int max_rows = 8;
	public static int square_size = 100;
	//public static final int half_square = square_size/2;
	
	public void draw(Graphics2D g2, int x, int y, int squareSize) {
		boolean color = false;
		for (int row = 0; row < max_rows; row++) {
			for (int column = 0; column < max_columns; column++) {
				if (color) {
					g2.setColor(new Color(174, 187, 214));
				}
				else {
					g2.setColor(new Color(66, 53, 166));
				}
				color = !color;
				g2.fillRect(x + column*squareSize, y + row*squareSize, squareSize , squareSize);
			}
			color = !color;
		}
	}
	
	public void draw(Graphics2D g2) {
		draw(g2,0,0,square_size);
	}
}
