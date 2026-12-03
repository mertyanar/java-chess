package edu.beykent.chessproject.ui;

import java.awt.Dimension;
import java.awt.Image;
import java.util.Scanner;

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
	
	private void loadPieceImages() {
		String pieceSpritesFolder = "/sprites/pieceSprites/";
		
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
	
	public UiMain(Game game){
		SwingUtilities.invokeLater(() -> {
			JFrame screen = new JFrame("Chess");
			screen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

			this.game = game;
			loadPieceImages();
			
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter a FEN String (leave empty for deafult board): ");
			String fen = sc.nextLine();
			if (fen.isBlank()) {
				game.createDefaultBoard();
			} else {
				game.createBoardFromFen(fen);
			}
			sc.close();
			
			//game.createDefaultBoard();
			GameScreen gs = new GameScreen(game);
			screen.add(gs);
			screen.pack();

			screen.setSize(new Dimension(960,720));
			screen.setResizable(true);
			screen.setVisible(true);
			screen.setLocationRelativeTo(null);
		});
	}
}
