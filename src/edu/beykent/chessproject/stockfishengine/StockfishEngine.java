package edu.beykent.chessproject.stockfishengine;

import edu.beykent.chessproject.game.*;

public class StockfishEngine implements GameEventListener{

	private Game game;
	
	public StockfishEngine(Game game) {
		this.game = game;
		game.addGameEventListener(this);
	}
	
	public void setElo(int elo) {
		System.out.println("Elo has been set to: " + elo);
	}
	
	@Override
	public void onPieceTaken(String takenOn) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onGameStart(String fen) {
		// TODO Auto-generated method stub
		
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

}
