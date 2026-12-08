package edu.beykent.chessproject.engine.canavarengine;

import java.util.ArrayList;

import edu.beykent.chessproject.engine.Engine;
import edu.beykent.chessproject.game.Game;
import edu.beykent.chessproject.game.GameEventListener;

public class RandomizerEngine implements Engine, GameEventListener {
	Game game;
	Game simulatedGame;
	ArrayList<Move> validMoveList;
	
	boolean isGamePlaying = false;
	boolean isGameLocal = true;
	boolean isWhite = false;

	public boolean getWhite() {
		return isWhite;
	}
	
	public void setWhite(boolean isWhite) {
		this.isWhite = isWhite;
	}

	public RandomizerEngine(Game game) {
		this.game = game;
		game.addGameEventListener(this);
		
		validMoveList = new ArrayList<Move>();
		simulatedGame = new Game();
	}
	
	ArrayList<Move> getValidMoves(Game game) {
		if (!isGamePlaying) {
			return null;
		}
		validMoveList.clear();
		for (int fromRow = 0; fromRow < 8; fromRow++) {
			for (int fromColumn = 0; fromColumn < 8; fromColumn++) {
				String from = game.positionToUci(fromRow, fromColumn);
				String piece = game.getPiece(from);
				if (piece == null || piece.isBlank()) {
					continue;
				}
				for (int toRow = 0; toRow < 8; toRow++) {
					for (int toColumn = 0; toColumn < 8; toColumn++) {
						String to = game.positionToUci(toRow, toColumn);
						if(game.isMoveValid(from + to)) {
							String promotion = "";
							if ((piece.equals("P") && toRow == 7) || (piece.equals("p") && toRow == 0)) {
								promotion = "Q";
							}
							
							Move validMove = new Move(from,to,promotion);
							validMoveList.add(validMove);
						}
					}
				}
			}
		}
		
		return validMoveList;
	}
	
	void playMove() {
		if (!isGamePlaying) {
			return;
		}
		ArrayList<Move> moves = getValidMoves(game);
		if (moves.isEmpty()) {
			return;
		}
		int randomMoveIndex = (int)(Math.random() * moves.size());
		game.playMove(moves.get(randomMoveIndex).toString());
	}
	
	void eval() {
		if (!isGamePlaying) {
			return;
		}
	}
	
	@Override
	public void setElo(int elo) {
		// TODO Auto-generated method stub

	}

	@Override
	public int getElo() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public double getEval() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void setGameLocal(boolean isLocal) {
		this.isGameLocal = isLocal;

	}

	@Override
	public boolean getGameLocal() {
		return isGameLocal;
	}

	@Override
	public void setIsWhite(boolean isWhite) {
		this.isWhite = isWhite;

	}

	@Override
	public boolean getIsWhite() {
		// TODO Auto-generated method stub
		return isWhite;
	}

	@Override
	public void onPieceTaken(String takenOn) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onGameStart(String boardFen) {
		//simulatedGame.createBoardFromFen(boardFen);
		if (isGameLocal) {
			return;
		}
		isGamePlaying = true;
		if (isWhite) {
			playMove();
		}
	}

	public boolean isGameLocal() {
		return isGameLocal;
	}

	@Override
	public String onPromotion() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void onGameOver(String gameState) {
		// TODO Auto-generated method stub
		isGamePlaying = false;
		
	}

	@Override
	public void onUnderCheck(String team) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onPieceMoved(String movedFrom, String movedTo, String promotedTo, boolean isPlayedMoveWhite) {
		if (isWhite != isPlayedMoveWhite) {
			playMove();
		}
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
