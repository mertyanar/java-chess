package edu.beykent.chessproject.game;

import edu.beykent.chessproject.game.pieces.Pawn;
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
	// These will be set by game
	private boolean isMoveCheck;
	private boolean isMoveMate;
	private String conflictName;
	private String promotion;
	private int prevHalfMoveCounter;
	private int postHalfMoveCounter;
	private String fenBoardState;

	public Move(Piece[][] board, MoveType moveType, int fromRow, int fromColumn, int toRow, int toColumn) {
		Piece pieceTaken;
		Piece pieceMoved = board[fromRow][fromColumn];
		boolean isWhite = pieceMoved.getIsWhite();
		if (moveType == MoveType.EnPassant) {
			pieceTaken = board[fromRow][toColumn];
		}else {
			pieceTaken = board[toRow][toColumn];
		}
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
		promotion = "";
		conflictName = "";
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
		if (promotion != null) {
			uciRep += promotion.toLowerCase();
		}
		return uciRep;
	}
	
	public String getMoveAsPgn() {
		String pgnRep = "";
		
		if (this.moveType == Move.MoveType.KingSideCastling) {
			pgnRep = "O-O";
			if (this.isMoveMate) {
				pgnRep += "#";
				return pgnRep;
			}
			if(this.isMoveCheck) {
				pgnRep += "+";
				return pgnRep;
			}
			return pgnRep;
		}
		else if (this.moveType == Move.MoveType.QueenSideCastling) {
			pgnRep = "O-O-O";
			if (this.isMoveMate) {
				pgnRep += "#";
				return pgnRep;
			}
			if(this.isMoveCheck) {
				pgnRep += "+";
				return pgnRep;
			}
			return pgnRep;
		}
		
		String charRep = this.getPieceMoved().getPieceChar().toUpperCase();
		if (charRep.isBlank() || !charRep.equals("P")) {
			pgnRep += charRep;
		}
		if (!this.getConflictName().isBlank()) {
			if (!this.getPieceMoved().getPieceChar().equalsIgnoreCase("K") && !this.getPieceMoved().getPieceChar().equalsIgnoreCase("P")) {
				pgnRep += this.getConflictName();
			}
		}
		if (this.getPieceTaken() != null) {
			if (this.getPieceMoved() instanceof Pawn) {
				pgnRep += ((Pawn) (this.getPieceMoved())).getStartingColumn();
			}
			pgnRep += "x";
		}
		pgnRep += ((char)((int)'a' + toColumn));
		pgnRep += (8 - toRow);
		if (!this.getPromotion().isBlank()) {
			pgnRep += "=" + this.getPromotion();
		}
		if (this.isMoveMate) {
			pgnRep += "#";
			return pgnRep;
		}
		if(this.isMoveCheck) {
			pgnRep += "+";
			return pgnRep;
		}
		return pgnRep;
	}

	public boolean isMoveCheck() {
		return isMoveCheck;
	}

	public void setMoveCheck(boolean isMoveCheck) {
		this.isMoveCheck = isMoveCheck;
	}

	public boolean isMoveMate() {
		return isMoveMate;
	}

	public void setMoveMate(boolean isMoveMate) {
		this.isMoveMate = isMoveMate;
	}

	public String getConflictName() {
		return conflictName;
	}

	public void setConflictName(String conflictName) {
		this.conflictName = conflictName;
	}

	public String getPromotion() {
		return promotion;
	}

	public void setPromotion(String promotion) {
		this.promotion = promotion;
	}
	
	public boolean isMoveEqual(Move move) {
		if (move.fromRow != fromRow) {
			return false;
		}
		if (move.fromColumn != fromColumn) {
			return false;
		}
		if (move.toRow != toRow) {
			return false;
		}
		if (move.toColumn != toColumn) {
			return false;
		}
		return true;
	}

	public int getPrevHalfMoveCounter() {
		return prevHalfMoveCounter;
	}

	public void setPrevHalfMoveCounter(int prevHalfMoveCounter) {
		this.prevHalfMoveCounter = prevHalfMoveCounter;
	}
	
	public int getPostHalfMoveCounter() {
		return postHalfMoveCounter;
	}

	public void setPostHalfMoveCounter(int postHalfMoveCounter) {
		this.postHalfMoveCounter = postHalfMoveCounter;
	}

	public String getFenBoardState() {
		return fenBoardState;
	}

	public void setFenBoardState(String fenBoardState) {
		this.fenBoardState = fenBoardState;
	}
}
