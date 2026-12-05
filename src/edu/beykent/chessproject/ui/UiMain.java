package edu.beykent.chessproject.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import java.util.Scanner;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.OverlayLayout;
import javax.swing.SwingUtilities;

import edu.beykent.chessproject.game.*;

public class UiMain extends JFrame {
	Game game;
	NewGameWindow ngw;
	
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
			setTitle("Chess");
			setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			setSize(new Dimension(960,720));
			setResizable(true);
			setLocationRelativeTo(null);
			
			JPanel rootContainer = new JPanel();
			rootContainer.setLayout(new OverlayLayout(rootContainer));
			this.game = game;
			loadPieceImages();
			
			game.createEmptyBoard();
			GameScreen gs = new GameScreen(game, this::onNewGame);
			//screen.pack();
			
			ngw = new NewGameWindow(game,gs.getBoard());
			ngw.setPreferredSize(new Dimension(600,400));
			ngw.setMaximumSize(new Dimension(600,400));
			
			rootContainer.add(ngw);
			rootContainer.add(gs);
			
			add(rootContainer);
			setVisible(true);
		});
	}
	
	public void onNewGame() {
		System.out.print("OnNewGame");
		ngw.setVisible(true);
	}
}
