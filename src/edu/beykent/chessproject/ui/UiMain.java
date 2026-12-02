package edu.beykent.chessproject.ui;

import java.awt.Dimension;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import edu.beykent.chessproject.game.*;

public class UiMain extends JFrame {
	Game game;
	
	private Image loadImage(String path) {
		java.net.URL url = getClass().getResource(path);
		if (url == null) {
			System.err.println("MISSING IMAGE: " + path);
			return null;
		}
		return new ImageIcon(url).getImage();
	}
	
	void loadImages() {
		game.setWhitePawnSprite(loadImage("/pieceSprites/whitepawn.png"));
		game.setWhiteRookSprite(loadImage("/pieceSprites/whiterook.png"));
		game.setWhiteKnightSprite(loadImage("/pieceSprites/whiteknight.png"));
		game.setWhiteBishopSprite(loadImage("/pieceSprites/whitebishop.png"));
		game.setWhiteQueenSprite(loadImage("/pieceSprites/whitequeen.png"));
		game.setWhiteKingSprite(loadImage("/pieceSprites/whiteking.png"));
				
		game.setBlackPawnSprite(loadImage("/pieceSprites/blackpawn.png"));
		game.setBlackRookSprite(loadImage("/pieceSprites/blackrook.png"));
		game.setBlackKnightSprite(loadImage("/pieceSprites/blackknight.png"));
		game.setBlackBishopSprite(loadImage("/pieceSprites/blackbishop.png"));
		game.setBlackQueenSprite(loadImage("/pieceSprites/blackqueen.png"));
		game.setBlackKingSprite(loadImage("/pieceSprites/blackking.png"));
	}
	
	public UiMain(Game game){
		SwingUtilities.invokeLater(() -> {
			JFrame screen = new JFrame("Chess");
			screen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

			this.game = game;
			loadImages();
			game.createDefaultBoard();
			GameScreen gs = new GameScreen(game);
			screen.add(gs);
			screen.pack();

			screen.setSize(new Dimension(720,720));
			screen.setResizable(true);
			screen.setVisible(true);
			screen.setLocationRelativeTo(null);
		});
	}
}
