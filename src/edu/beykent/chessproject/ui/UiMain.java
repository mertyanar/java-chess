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

import edu.beykent.chessproject.engine.Engine;
import edu.beykent.chessproject.game.*;
import edu.beykent.chessproject.ui.components.NewGameWindow;

public class UiMain extends JFrame {
	private Game game;
	private NewGameWindow ngw;
	private Engine selectedEngine;
	private GameScreen gs;
	
	private void loadPieceImages() {
		String pieceSpritesFolder = "/sprites/pieceSprites/";
		
		//white pieces
		game.setWhitePawnSprite(UiUtils.loadImage(pieceSpritesFolder + "whitepawn.png"));
		game.setWhiteRookSprite(UiUtils.loadImage(pieceSpritesFolder + "whiterook.png"));
		game.setWhiteKnightSprite(UiUtils.loadImage(pieceSpritesFolder + "whiteknight.png"));
		game.setWhiteBishopSprite(UiUtils.loadImage(pieceSpritesFolder + "whitebishop.png"));
		game.setWhiteQueenSprite(UiUtils.loadImage(pieceSpritesFolder + "whitequeen.png"));
		game.setWhiteKingSprite(UiUtils.loadImage(pieceSpritesFolder + "whiteking.png"));
		
		//black pieces
		game.setBlackPawnSprite(UiUtils.loadImage(pieceSpritesFolder + "blackpawn.png"));
		game.setBlackRookSprite(UiUtils.loadImage(pieceSpritesFolder + "blackrook.png"));
		game.setBlackKnightSprite(UiUtils.loadImage(pieceSpritesFolder + "blackknight.png"));
		game.setBlackBishopSprite(UiUtils.loadImage(pieceSpritesFolder + "blackbishop.png"));
		game.setBlackQueenSprite(UiUtils.loadImage(pieceSpritesFolder + "blackqueen.png"));
		game.setBlackKingSprite(UiUtils.loadImage(pieceSpritesFolder + "blackking.png"));
	}
	
	public UiMain(Game game, Engine[] engines){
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
			gs = new GameScreen(game, this::onNewGame);
			//screen.pack();
			
			ngw = new NewGameWindow(game,gs.getBoard(), gs.getEvalBar(),engines);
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
		gs.getBoard().stopGame();
		ngw.setVisible(true);
	}
}
