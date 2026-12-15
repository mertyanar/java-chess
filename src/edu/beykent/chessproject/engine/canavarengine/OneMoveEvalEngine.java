package edu.beykent.chessproject.engine.canavarengine;

import java.util.ArrayList;

import edu.beykent.chessproject.engine.Engine;
import edu.beykent.chessproject.game.Game;
import edu.beykent.chessproject.game.GameEventListener;

public class OneMoveEvalEngine implements Engine, GameEventListener {
	Game game;
	Game simulatedGame;
	
	int currentEval = 0;
	
	boolean isGamePlaying = false;
	boolean isActive = false;
	boolean isWhite = false;
	
	public String toString() {
		return "One move evaluater engine";
	}
	
	public boolean getWhite() {
		return isWhite;
	}
	
	public void setWhite(boolean isWhite) {
		this.isWhite = isWhite;
	}

	public OneMoveEvalEngine(Game game) {
		this.game = game;
		game.addGameEventListener(this);
		
		simulatedGame = new Game();
	}
	
	ArrayList<Move> getValidMoves(Game game) {
		if (!isGamePlaying) {
			return null;
		}
		ArrayList<Move> validMoveList = new ArrayList<Move>();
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
							if ((piece.equals("P") && toRow == 0) || (piece.equals("p") && toRow == 7)) {
								promotion = "Q";
							}
							boolean isWhite = game.getIsPieceWhite(from);
							Move validMove = new Move(from,to,promotion,isWhite);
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
		
		evalMoves(moves);
		
		Move bestMove = moves.get(0);
		for (Move move: moves) {
			if (isWhite) {
				if(move.eval >= bestMove.eval) {
					bestMove = move;
				}
			}
			else {
				if(move.eval <= bestMove.eval) {
					bestMove = move;
				}
			}
		}
		currentEval = bestMove.getEval();
		game.playMove(bestMove.toString());
	}
	
	void evalMoves(ArrayList<Move> moves) {
		if (!isGamePlaying) {
			return;
		}
		simulatedGame.createBoardFromFen(game.getBoardAsFen());
		if (moves.isEmpty()) {
			return;
		}
		for (Move move: moves) {
			simulatedGame.playMove(move.toString());
			move.setEval(eval(simulatedGame));
			if(simulatedGame.evaluateGameState().equals("WW")) {
				move.setEval(Integer.MAX_VALUE);
			}
			else if(simulatedGame.evaluateGameState().equals("BW")) {
				move.setEval(Integer.MIN_VALUE);
			}
			simulatedGame.undoMove();
		}
	}
	
	int eval(Game game) {
		int eval = 0;
		boolean isEndGame = endgameCheck(game);
		if (!isGamePlaying) {
			return 0;
		}
		for (int r = 0; r < 8; r++) {
			for (int c = 0; c < 8; c++) {
				eval += PieceSquareTables.getPieceValue(game, r, c, isEndGame);
			}
		}
		
		System.out.print(eval);
		return eval;
	}
	
	boolean endgameCheck(Game game) {
		boolean whiteHasQueen = false;
		boolean blackHasQueen = false;
		int whitePieceCount = 0;
		int blackPieceCount = 0;
		int whiteMinorPieceCount = 0;
		int blackMinorPieceCount = 0;
		for (int r = 0; r < 8; r++) {
			for (int c = 0; c < 8; c++) {
				String piece = game.getPiece(game.positionToUci(r, c));
				if(piece == null) {
					continue;
				}
				if(piece.isEmpty()) {
					continue;
				}
				if(Character.isUpperCase(piece.charAt(0))) {
					if (piece.equalsIgnoreCase("Q") ) {
						whiteHasQueen = true;
					}
					else if(piece.equalsIgnoreCase("N") || piece.equalsIgnoreCase("B")) {
						whiteMinorPieceCount++;
					}
					whitePieceCount++;
				}
				else {
					if (piece.equalsIgnoreCase("Q") ) {
						blackHasQueen = true;
					}
					else if(piece.equalsIgnoreCase("N") || piece.equalsIgnoreCase("B")) {
						blackMinorPieceCount++;
					}
					blackPieceCount++;
				}
			}
		}
		if (blackHasQueen) {
			if (!(blackPieceCount < 4 && blackMinorPieceCount < 2)) {
				return false;
			}
		}
		if (whiteHasQueen) {
			if (!(whitePieceCount < 4 && whiteMinorPieceCount < 2)) {
				return false;
			}
		}
		return true;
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
		return currentEval / 100.0;
	}

	@Override
	public void setActive(boolean isActive) {
		this.isActive = isActive;

	}

	@Override
	public boolean getIsActive() {
		return isActive;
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
		if (!isActive) {
			return;
		}
		isGamePlaying = true;
		if (isWhite) {
			playMove();
		}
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
