package edu.beykent.chessproject.engine.canavarengine;

import java.util.ArrayList;
import java.util.Collections;

import edu.beykent.chessproject.engine.Engine;
import edu.beykent.chessproject.game.Game;
import edu.beykent.chessproject.game.GameEventListener;
import edu.beykent.chessproject.game.GameEventListenerPriority;

public class CanavarEngine implements Engine, GameEventListener {
	Game game;
	Game simulatedGame;
	
	// Recommended depth is 3 more than that lags the app
	int depth = 3;
	int currentEval = 0;
	
	boolean isGamePlaying = false;
	boolean isActive = false;
	boolean isWhite = false;
	
	public boolean getWhite() {
		return isWhite;
	}
	
	public void setWhite(boolean isWhite) {
		this.isWhite = isWhite;
	}

	public CanavarEngine(Game game) {
		this.game = game;
		game.addGameEventListener(this);
		
		simulatedGame = new Game();
	}
	
	public String toString() {
		return "Canavar Engine";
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
		Collections.shuffle(moves);
		if (moves == null || moves.isEmpty()) {
			return;
		}
		
		evalMoves(moves);
		
		Move bestMove = moves.get(0);
		for (Move move: moves) {
			if (isWhite) {
				if(move.eval > bestMove.eval) {
					bestMove = move;
				}
			}
			else {
				if(move.eval < bestMove.eval) {
					bestMove = move;
				}
			}
		}
		currentEval = bestMove.getEval();
		game.playMove(bestMove.toString());
	}
	
	void evalMoves(ArrayList<Move> moves) {
		if (!isGamePlaying || moves == null || moves.isEmpty()) {
			return;
		}
		simulatedGame.createBoardFromFen(game.getBoardAsFen());
		
		int alpha = Integer.MIN_VALUE;
		int beta = Integer.MAX_VALUE;
		
		for (Move move: moves) {
			int eval = minimax(game,move,depth,alpha,beta,!move.isWhite());
			move.setEval(eval);
			
			if(move.isWhite()) {
				alpha = Math.max(alpha, eval);
			}
			else {
				beta = Math.min(beta, eval);
			}
		}
	}
	
	//https://www.geeksforgeeks.org/dsa/minimax-algorithm-in-game-theory-set-4-alpha-beta-pruning/
	// + Writing this at 00:13 too sleepy to check ngl 
	int minimax(Game game, Move move, int depth, int alpha, int beta, boolean isMaximizingPlayer) {
		simulatedGame.playMove(move.toString());
		
		String gameState = simulatedGame.evaluateGameState();
		if (gameState.equals("WW")) {
			simulatedGame.undoMove();
			return Integer.MAX_VALUE - (10 - depth);
		}
		if (gameState.equals("BW")) {
			simulatedGame.undoMove();
			return Integer.MIN_VALUE + (10 - depth);
		}
		if(gameState.equals("D")) {
			simulatedGame.undoMove();
			return 0;
		}
		
		if (depth == 0) {
			int eval = eval(simulatedGame);
			simulatedGame.undoMove();
			return eval;
		}
		
		ArrayList<Move> moves = getValidMoves(simulatedGame);
		int bestValue;
		if (isMaximizingPlayer) {
			bestValue = Integer.MIN_VALUE;
			for(Move m: moves) {
				int value = minimax(game, m, depth - 1, alpha, beta, false);
				if (value >= bestValue) {
					bestValue = value;
				}
				alpha = Math.max(alpha, bestValue);
				if (beta <= alpha) {
					break;
				}
			}
		}
		else {
			bestValue = Integer.MAX_VALUE;
			for(Move m: moves) {
				int value = minimax(game, m, depth - 1, alpha, beta, true);
				if (value <= bestValue) {
					bestValue = value;
				}
				beta = Math.min(beta, bestValue);
				if (beta <= alpha) {
					break;
				}
			}
		}
		simulatedGame.undoMove();
		return bestValue;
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
		isGamePlaying = true;
		
	}

	@Override
	public void onRedoMove(String moveRedone) {
		// TODO Auto-generated method stub
		
	}

}
