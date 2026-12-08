package edu.beykent.chessproject.engine.stockfishengine;

import edu.beykent.chessproject.engine.EngineMethods;
import edu.beykent.chessproject.game.*;

public class StockfishEngine implements EngineMethods, GameEventListener{

	private Game game;
	private int elo;
	private boolean isWhite;
	private boolean isGameLocal;
	
	public StockfishEngine(Game game) {
		this.game = game;
		game.addGameEventListener(this);
	}
	
	public void setElo(int elo) {
		System.out.println("Elo has been set to: " + elo);
		this.elo = elo;
	}
	
	public int getElo() {
		return elo;
	}
	
	public double getEval() {
		return 0;
	}
	
	@Override
	public void onPieceTaken(String takenOn) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onGameStart(String fen) {
		if (isGameLocal) {
			return;
		}
		System.out.print("Stockfish is White: " + isWhite);
		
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

	public boolean getIsWhite() {
		return isWhite;
	}

	public void setIsWhite(boolean isWhite) {
		this.isWhite = isWhite;
	}

	public boolean getGameLocal() {
		return isGameLocal;
	}

	public void setGameLocal(boolean isGameLocal) {
		this.isGameLocal = isGameLocal;
	}
}