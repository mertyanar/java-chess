package edu.beykent.chessproject.game.pieces;

import edu.beykent.chessproject.game.Move;
import edu.beykent.chessproject.game.PieceSprites;

public class Knight extends Piece {

	public Knight(boolean isWhite) {
		super(isWhite, "N");
		if (isWhite) {
			this.setImage(PieceSprites.getWhiteKnightSprite());
		} else {
			this.setImage(PieceSprites.getBlackKnightSprite());
		}
	}

	@Override
	public Move isMoveValid(Piece[][] board, int fromRow, int fromColumn, int toRow, int toColumn) {
		// Check if a piece from same team is already on that cell
		if(board[toRow][toColumn] != null && board[toRow][toColumn].isWhite == isWhite) {
			return null;
		}
		// 2 Vertical 1 Horizontal Horse Movement
		if(Math.abs(fromRow - toRow) == 2 && Math.abs(fromColumn - toColumn) == 1) {
			return new Move(Move.MoveType.Normal,fromRow,fromColumn,toRow,toColumn,isWhite);
		}
		// 1 Vertical 2 Horizontal Horse Movement
		if(Math.abs(fromRow - toRow) == 1 && Math.abs(fromColumn - toColumn) == 2) {
			return new Move(Move.MoveType.Normal,fromRow,fromColumn,toRow,toColumn,isWhite);
		}
		return null;
	}

}
