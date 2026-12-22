package edu.beykent.chessproject.game.pieces;

import edu.beykent.chessproject.game.Move;
import edu.beykent.chessproject.game.PieceSprites;

public class Pawn extends Piece {
	private char startingColumn;
	
	public Pawn(boolean isWhite,char startingColumn) {
		this.startingColumn = startingColumn;
		super(isWhite,"P");
		if (isWhite) {
			this.setImage(PieceSprites.getWhitePawnSprite());
		} else {
			this.setImage(PieceSprites.getBlackPawnSprite());
		}
	}

	public char getStartingColumn() {
		return this.startingColumn;
	}
	
	public void setStartingColumn(char startingColumn) {
		this.startingColumn = startingColumn;
	}
	
	@Override
	public Move isMoveValid(Piece[][] board, int fromRow, int fromColumn, int toRow, int toColumn) {
		if (isWhite) {
			// White Pawn Normal Move
			if (fromRow - toRow == 1 && toColumn - fromColumn == 0) {
				if (board[toRow][toColumn] != null) {
					return null;
				}
				if (toRow == 0) {
					return new Move(board,Move.MoveType.Promotion,fromRow,fromColumn,toRow,toColumn);
				}
				return new Move(board,Move.MoveType.Normal,fromRow,fromColumn,toRow,toColumn);
			}
			
			// White Pawn Double Step Move
			if (fromRow == 6 && fromRow - toRow == 2 && toColumn - fromColumn == 0) {
				if (board[toRow][toColumn] != null || board[toRow + 1][toColumn] != null) {
					return null;
				}
				return new Move(board,Move.MoveType.DoublePawn,fromRow,fromColumn,toRow,toColumn);
			}
			
			//White Pawn Takes Normal
			if(fromRow - toRow == 1 && Math.abs(toColumn - fromColumn) == 1 &&
					board[toRow][toColumn] != null && board[toRow][toColumn].isWhite != isWhite) {
				if (toRow == 0) {
					return new Move(board,Move.MoveType.Promotion,fromRow,fromColumn,toRow,toColumn);
				}
				return new Move(board,Move.MoveType.Normal,fromRow,fromColumn,toRow,toColumn);
			}
			
			//White Pawn Takes enPassant
			if(fromRow == 3 && fromRow - toRow == 1 && Math.abs(toColumn - fromColumn) == 1 && board[toRow][toColumn] == null &&
					board[fromRow][toColumn] instanceof Pawn && board[fromRow][toColumn].isWhite != isWhite) {
				return new Move(board,Move.MoveType.EnPassant,fromRow,fromColumn,toRow,toColumn);
			}
			
			
			
		} else {
			// Black Pawn Normal Move
			if (fromRow - toRow == -1 && toColumn - fromColumn == 0) {
				if (board[toRow][toColumn] != null) {
					return null;
				}
				if (toRow == 7) {
					return new Move(board,Move.MoveType.Promotion,fromRow,fromColumn,toRow,toColumn);
				}
				return new Move(board,Move.MoveType.Normal,fromRow,fromColumn,toRow,toColumn);
			}
						
			// Black Pawn Double Step Move
			if (fromRow == 1 && fromRow - toRow == -2 && toColumn - fromColumn == 0) {
				if (board[toRow][toColumn] != null || board[toRow - 1][toColumn] != null) {
					return null;
				}
				return new Move(board,Move.MoveType.DoublePawn,fromRow,fromColumn,toRow,toColumn);
			}
				
			//Black Pawn Takes Normal
			if(fromRow - toRow == -1 && Math.abs(toColumn - fromColumn) == 1 &&
					board[toRow][toColumn] != null && board[toRow][toColumn].isWhite != isWhite) {
				if (toRow == 7) {
					return new Move(board,Move.MoveType.Promotion,fromRow,fromColumn,toRow,toColumn);
				}
				return new Move(board,Move.MoveType.Normal,fromRow,fromColumn,toRow,toColumn);
			}
			
			//Black Pawn Takes enPassant 
			if(fromRow == 4 && fromRow - toRow == -1 && Math.abs(toColumn - fromColumn) == 1 && board[toRow][toColumn] == null &&
					board[fromRow][toColumn] instanceof Pawn && board[fromRow][toColumn].isWhite != isWhite) {
				return new Move(board,Move.MoveType.EnPassant,fromRow,fromColumn,toRow,toColumn);
			}
		}
		return null;
	}
}
