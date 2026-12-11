package edu.beykent.chessproject.engine.stockfishengine;

import edu.beykent.chessproject.engine.Engine;
import edu.beykent.chessproject.game.*;

public class StockfishEngine implements Engine{

	private Game game;
	private int elo;
	private boolean isWhite;
	private boolean isGameLocal;
	
	public StockfishEngine(Game game) {
		this.game = game;
		game.addGameEventListener(new GameEventAdapter() {
			@Override
			public void onGameStart(String fen) {
				if (isGameLocal) {
					return;
				}
				System.out.print("Stockfish is White: " + isWhite);
				
			}
		});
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