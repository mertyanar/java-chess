package edu.beykent.chessproject.ui;

	import java.awt.*;

public class Board {
	//Settings
	final int max_coloums = 8;
	final int max_rows = 8;
	public static final int square_size = 100;
	public static final int half_square = square_size/2;
	
	public void draw(Graphics2D g2) {
		//RGB color
		boolean color = false;
		
		for(int row = 0; row < max_rows; row++) {
		for(int column = 0; column < max_coloums; column++ ) {
			if(color == false ) {
				//light color
				g2.setColor(new Color(174, 187, 214));
				color = true;
			} else {
				//dark color
				g2.setColor(new Color(66, 53, 166));
				color = false;
			}
		//x y width height
			g2.fillRect(column*square_size, row*square_size, square_size , square_size);
		}
		if (color == false) {
			color = true;
		}
		else {
			color = false;
		}
		}
	}
}
