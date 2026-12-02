package edu.beykent.chessproject.game;

import edu.beykent.chessproject.game.pieces.Piece;

public class Move {
	public enum MoveType{
		Normal,DoublePawn,EnPassant,KingSideCastling,QueenSideCastling,Promotion
	}
	
	private Piece pieceMoved;
	private MoveType moveType;
	private int fromRow;
	private int fromColumn;
	private int toRow;
	private int toColumn;
	private boolean isWhite;
	private Piece pieceTaken;

	public Move(Piece[][] board, MoveType moveType, int fromRow, int fromColumn, int toRow, int toColumn) {
		Piece pieceMoved = board[fromRow][fromColumn];
		boolean isWhite = pieceMoved.getIsWhite();
		Piece pieceTaken = board[toRow][toColumn];
		this(pieceMoved,moveType,fromRow,fromColumn,toRow,toColumn,isWhite,pieceTaken);
	}
	
	public Move(Piece pieceMoved, MoveType moveType, int fromRow, int fromColumn, int toRow, int toColumn, boolean isWhite, Piece pieceTaken) {
		setPieceMoved(pieceMoved);
		setMoveType(moveType);
		setFromRow(fromRow);
		setFromColumn(fromColumn);
		setToRow(toRow);
		setToColumn(toColumn);
		setIsWhite(isWhite);
		setPieceTaken(pieceTaken);
	}
	
	public Move(MoveType moveType, int fromRow, int fromColumn, int toRow, int toColumn, boolean isWhite) {
		this(null,moveType,fromRow,fromColumn,toRow,toColumn,isWhite,null);
	}
	
	public MoveType getMoveType() {
		return moveType;
	}
	
	public int getFromRow() {
		return fromRow;
	}
	
	public int getFromColumn() {
		return fromColumn;
	}
	
	public int getToRow() {
		return toRow;
	}
	
	public int getToColumn() {
		return toColumn;
	}
	
	public boolean getIsWhite() {
		return isWhite;
	}
	
	public void setMoveType(MoveType moveType) {
		this.moveType = moveType;
	}
	
	public void setFromRow(int fromRow) {
		this.fromRow = fromRow;
	}
	
	public void setFromColumn(int fromColumn) {
		this.fromColumn = fromColumn;
	}
	
	public void setToRow(int toRow) {
		this.toRow = toRow;
	}
	
	public void setToColumn(int toColumn) {
		this.toColumn = toColumn;
	}
	
	public void setIsWhite(boolean isWhite) {
		this.isWhite = isWhite;
	}

	public Piece getPieceMoved() {
		return pieceMoved;
	}


	public void setPieceMoved(Piece pieceMoved) {
		this.pieceMoved = pieceMoved;
	}


	public Piece getPieceTaken() {
		return pieceTaken;
	}


	public void setPieceTaken(Piece pieceTaken) {
		this.pieceTaken = pieceTaken;
	}
	
	@Override
	public String toString() {
		return getMoveAsUci();
	}
	
	public String getMoveAsUci() {
		String uciRep = "";
		uciRep += ((char)((int)'a' + fromColumn));
		uciRep += (8 - fromRow);
		uciRep += ((char)((int)'a' + toColumn));
		uciRep += (8 - toRow);
		return uciRep;
	}
	
	/*public String getMoveAsPgn() {
		String pgnRep = "";
		String charRep = this.getPieceMoved().getPieceChar().toUpperCase();
		if (charRep.isBlank() || !charRep.equals("P")) {
			pgnRep += charRep;
		}
		if (this.getPieceTaken() != null) {
			pgnRep += "x";
		}
		pgnRep += ((char)((int)'a' + toColumn));
		pgnRep += (8 - toRow);
		return pgnRep;
	}*/
}
