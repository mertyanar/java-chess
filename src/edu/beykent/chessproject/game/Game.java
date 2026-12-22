package edu.beykent.chessproject.game;

import java.awt.Image;
import java.util.ArrayList;

import edu.beykent.chessproject.game.pieces.*;

/***********************************************************************************************************************
*
*	GAME CLASS DOCUMENTATION
*		
*		Arguments for public functions uses (UCI) Universal Chess Interface notation
*  to represent a move (d2d4)
*		And uses (FEN) Forsyth-Edwards Notation style piece naming to represent pieces
*  (p for Black pawn and P for White pawn)
*  
*  
*  Event Handling:
*  - Game event handling can be handled by two methods
*  1:
*  - implement GameEventListener interface
*  - add GameEventListener to game using addGameEventListener(GameEventListener listener)
*  2:
*  - using the GameEventAdapter 
*  - addGameEventListener( new GameEventAdapter(){} )
*  a priority could be passed to addGameEventListener
*  - addGameEventListener(ListenerPriority, GameEventListener listener)
*  Recommended Use: Low priority is for engines and high priority is for ui
*  
*  
*  - Game events
	void onPieceTaken(String takenOn);
	void onGameStart();
	String onPromotion(); // Return FEN style piece name to notify players selection to promote pawn to
	//(for example return R for rook) Capitalization is not important
	void onGameOver(String gameState); // gameState = WW (WhiteWon), BW (BlackWon), D (Draw)
	void onUnderCheck(String team); // team = W (White), B (Black)
	void onPieceMoved(String movedFrom, String movedTo, String promotedTo); //promatedTo is "" if piece hasnt
	promated to another piece
	void onUndoMove(String undoneMove, String lastMove);
	void onRedoMove(String redoneMove);
*  
*  Functions:
*  -Functions for turn order
*   public boolean getIsWhitesTurn() //returns is it whites turn
*   public void setWhitesTurn(boolean isWhitesTurn) // sets is it white's turn
*   public boolean getIsBlacksTurn() //returns is it whites turn
*   public void setBlacksTurn(boolean isWhitesTurn) // sets is it black's turn
*  
*  -Functions for game history
*   public String getMoveHistoryAsUci()
*  
*  -Functions for game control
*   //IMPORTANT: Register Images first then create a board
*   public void createDefaultBoard() // Creates an empty board
*   public void createBoardFromFen(String fen) //Creates a board using FEN String
*   public void setPiece(String input) //Input syntax for set piece is FEN+POSITION for example: setPiece(Pd2)
*	public String getPiece(String input) //Returns piece in FEN syntax for example: P
*	public Image getPieceImage(String input) // Returns an Image to represent the piece. Can be used to create an ui
*	public void playMove(String input) //Plays the move uses UCI syntax for example playMove(d2d4) or playMove(e7e8Q)
*	public boolean isMoveValid(String input) //Checks if the move is valid uses UCI syntax for example isMoveValid(d2d4)
*	public boolean isWhiteInCheck()
*	public boolean isBlackInCheck()
	public Boolean hasLegalMoves(Boolean isWhite)
	public String positionToUCI(int row, int column) // Returns the move in UCI style like d2 
	public String getWhiteKingPosition() returns white king pos in UCI
	public String getBlackKingPosition()
	public boolean getIsPieceWhite(String input)
*
*  -Functions for UI settings (No piece has image to represent and path for their images must be declared using these functions)
*   public Image getPieceImage(String input) // Returns an Image to represent the piece. Can be used to create an ui
*   public Image getImageFromChar(char c) // Get the piece image represeted by char. For example 'B' for white bishop 'b' for black bishop
*   public Image getImageFromChar(char c, boolean isWhite) // The images color returned by the func can also be overwriten 
*   public Image getWhitePawnSprite() 
*	public void setWhitePawnSprite(Image whitePawnSprite) 
*	public Image getWhiteBishopSprite() 
*	public void setWhiteBishopSprite(Image whiteBishopSprite) 
*	public Image getWhiteKnightSprite() 
*	public void setWhiteKnightSprite(Image whiteKnightSprite) 
*	public Image getWhiteRookSprite() 
*	public void setWhiteRookSprite(Image whiteRookSprite) 
*	public Image getWhiteQueenSprite() 
*	public void setWhiteQueenSprite(Image whiteQueenSprite) 
*	public Image getWhiteKingSprite() 
*	public void setWhiteKingSprite(Image whiteKingSprite) 
*	public Image getBlackPawnSprite() 
*	public void setBlackPawnSprite(Image blackPawnSprite) 
*	public Image getBlackBishopSprite() 
*	public void setBlackBishopSprite(Image blackBishopSprite) 
*	public Image getBlackKnightSprite() 
*	public void setBlackKnightSprite(Image blackKnightSprite)
*	public Image getBlackRookSprite()
*	public void setBlackRookSprite(Image blackRookSprite)
*	public Image getBlackQueenSprite()
*	public void setBlackQueenSprite(Image blackQueenSprite)
*	public Image getBlackKingSprite()
*	public void setBlackKingSprite(Image blackKingSprite)
*	
************************************************************************************************************************/


public class Game {
	private ArrayList<GameEventListener> gameEventListenersHP;
	private ArrayList<GameEventListener> gameEventListeners;
	private ArrayList<GameEventListener> gameEventListenersLP;
	private ArrayList<Move> moveHistory;
	private ArrayList<Move> redoHistory;
	private Piece[][] board;
	private boolean isWhitesTurn;
	
	private int whiteKingRow;
	private int whiteKingColumn;
	
	private int blackKingRow;
	private int blackKingColumn;
	
	private int halfMoveCounter;
	private int fullMoveCounter;
	
	private String defaultGameBoardFen = "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1";
	private ArrayList<String> positionHistory;
	
	public Game() {
		this("");
	}
	
	public Game(String fen) {
		moveHistory = new ArrayList<Move>();
		redoHistory = new ArrayList<Move>();
		gameEventListenersHP = new ArrayList<GameEventListener>();
		gameEventListeners = new ArrayList<GameEventListener>();
		gameEventListenersLP = new ArrayList<GameEventListener>();
		positionHistory = new ArrayList<String>();
		if(fen.isBlank()) {
			createEmptyBoard();
		}
		createBoardFromFen(fen);
	}

	public String positionToUci(int row, int column) {
		String uciRep = "";
		uciRep += ((char)((int)'a' + column));
		uciRep += (8 - row);
		return uciRep;
	}
	
	public String rowToUci(int row) {
		return String.valueOf(8 - row);
	}
	
	public char columnToUci(int column) {
		return (char)((int)'a' + column);
	}
	
	public int uciToRow(String uci) {
		if(uci == null || uci.isBlank()) {
			return -1;
		}
		return 8 - ((int)uci.charAt(1) - (int)'0');
	}
	
	public int uciToColumn(String uci) {
		if(uci == null || uci.isBlank()) {
			return -1;
		}
		return (int)uci.charAt(0) - (int)'a';
	}
	
	public void addGameEventListener(GameEventListenerPriority priority,GameEventListener listener) {
		if (priority == GameEventListenerPriority.HIGH_PRIORITY) {
			if (!gameEventListenersHP.contains(listener)) {
				gameEventListenersHP.add(listener);
			}
		}
		else if (priority == GameEventListenerPriority.LOW_PRIORITY) {
			if (!gameEventListenersLP.contains(listener)) {
				gameEventListenersLP.add(listener);
			}
		}
		else{
			if (!gameEventListeners.contains(listener)) {
				gameEventListeners.add(listener);
			}
		}
	}
	
	public void addGameEventListener(GameEventListener listener) {
		addGameEventListener(GameEventListenerPriority.DEFAULT_PRIORITY,listener);
	}
	
	public Image getImageFromChar(char fenChar, boolean isWhite) {
		if (isWhite) {
			return getImageFromChar(Character.toUpperCase(fenChar));
		}
		return getImageFromChar(Character.toLowerCase(fenChar));
	}
	
	public Image getImageFromChar(char fenChar) {
		switch(fenChar) {
		case 'P':
			return getWhitePawnSprite();
		case 'p':
			return getBlackPawnSprite();
		case 'B':
			return getWhiteBishopSprite();
		case 'b':
			return getBlackBishopSprite();
		case 'N':
			return getWhiteKnightSprite();
		case 'n':
			return getBlackKnightSprite();
		case 'R':
			return getWhiteRookSprite();
		case 'r':
			return getBlackRookSprite();
		case 'Q':
			return getWhiteQueenSprite();
		case 'q':
			return getBlackQueenSprite();
		case 'K':
			return getWhiteKingSprite();
		case 'k':
			return getBlackKingSprite();
		}
		return null;
	}
	
	public Image getWhitePawnSprite() {
		return PieceSprites.getWhitePawnSprite();
	}
	
	public void setWhitePawnSprite(Image whitePawnSprite) {
		PieceSprites.setWhitePawnSprite(whitePawnSprite);
	}
	
	public Image getWhiteBishopSprite() {
		return PieceSprites.getWhiteBishopSprite();
	}
	
	public void setWhiteBishopSprite(Image whiteBishopSprite) {
		PieceSprites.setWhiteBishopSprite(whiteBishopSprite);
	}
	
	public Image getWhiteKnightSprite() {
		return PieceSprites.getWhiteKnightSprite();
	}
	
	public void setWhiteKnightSprite(Image whiteKnightSprite) {
		PieceSprites.setWhiteKnightSprite(whiteKnightSprite);
	}
	
	public Image getWhiteRookSprite() {
		return PieceSprites.getWhiteRookSprite();
	}
	
	public void setWhiteRookSprite(Image whiteRookSprite) {
		PieceSprites.setWhiteRookSprite(whiteRookSprite);
	}
	
	public Image getWhiteQueenSprite() {
		return PieceSprites.getWhiteQueenSprite();
	}
	
	public void setWhiteQueenSprite(Image whiteQueenSprite) {
		PieceSprites.setWhiteQueenSprite(whiteQueenSprite);
	}
	
	public Image getWhiteKingSprite() {
		return PieceSprites.getWhiteKingSprite();
	}
	
	public void setWhiteKingSprite(Image whiteKingSprite) {
		PieceSprites.setWhiteKingSprite(whiteKingSprite);
	}
	
	public Image getBlackPawnSprite() {
		return PieceSprites.getBlackPawnSprite();
	}
	
	public void setBlackPawnSprite(Image blackPawnSprite) {
		PieceSprites.setBlackPawnSprite(blackPawnSprite);
	}
	
	public Image getBlackBishopSprite() {
		return PieceSprites.getBlackBishopSprite();
	}
	
	public void setBlackBishopSprite(Image blackBishopSprite) {
		PieceSprites.setBlackBishopSprite(blackBishopSprite);
	}
	
	public Image getBlackKnightSprite() {
		return PieceSprites.getBlackKnightSprite();
	}
	
	public void setBlackKnightSprite(Image blackKnightSprite) {
		PieceSprites.setBlackKnightSprite(blackKnightSprite);
	}
	
	public Image getBlackRookSprite() {
		return PieceSprites.getBlackRookSprite();
	}
	
	public void setBlackRookSprite(Image blackRookSprite) {
		PieceSprites.setBlackRookSprite(blackRookSprite);
	}
	
	public Image getBlackQueenSprite() {
		return PieceSprites.getBlackQueenSprite();
	}
	
	public void setBlackQueenSprite(Image blackQueenSprite) {
		PieceSprites.setBlackQueenSprite(blackQueenSprite);
	}
	
	public Image getBlackKingSprite() {
		return PieceSprites.getBlackKingSprite();
	}
	
	public void setBlackKingSprite(Image blackKingSprite) {
		PieceSprites.setBlackKingSprite(blackKingSprite);
	}
	
	
	public boolean getIsWhitesTurn() {
		return isWhitesTurn;
	}
	
	public void setWhitesTurn(boolean isWhitesTurn) {
		this.isWhitesTurn = isWhitesTurn;
	}
	
	public boolean getIsBlacksTurn() {
		return !isWhitesTurn;
	}
	
	public void setBlacksTurn(boolean isBlacksTurn) {
		this.isWhitesTurn = !isBlacksTurn;
	}
	
	public String getMoveHistoryAsUci() {
		String moveHistoryString = "";
		for (Move i: moveHistory) {
			if (i == moveHistory.getFirst() && i.getPieceMoved() == null) {
				continue;
			}
			moveHistoryString += i + " ";
		}
		return moveHistoryString;
	}
	
	public String getMoveHistoryAsPgi() {
		String moveHistoryString = "";
		int turnNum = 0;
		for (Move i: moveHistory) {
			if (turnNum % 2 == 0) {
				moveHistoryString += ((turnNum / 2) + 1 ) + ". ";
			}
			turnNum++;
			if (i == moveHistory.getFirst() &&  i.getPieceMoved() == null) {
				turnNum--;
				continue;
			}
			moveHistoryString += i.getMoveAsPgn() + " ";
		}
		return moveHistoryString;
	}
	
	public void undoMove() {
		if (moveHistory == null || moveHistory.isEmpty()) {
			return;
		}
		Move lastMove = moveHistory.getLast();
		if (lastMove == moveHistory.getFirst() && lastMove.getPieceMoved() == null) {
			return;
		}
		moveHistory.removeLast();
		redoHistory.add(lastMove);
		
		int fromRow = lastMove.getFromRow();
		int fromCol = lastMove.getFromColumn();
		int toRow = lastMove.getToRow();
		int toCol  = lastMove.getToColumn();
		int prevHalfMoveCounter = lastMove.getPrevHalfMoveCounter();
		
		Piece movedPiece = lastMove.getPieceMoved();
		Piece takenPiece = lastMove.getPieceTaken();
		setPiece(movedPiece,fromRow,fromCol);
		
		switch(lastMove.getMoveType()) {
		case EnPassant:
			deletePiece(toRow,toCol);
			setPiece(takenPiece,fromRow, toCol);
			break;
		case KingSideCastling:
			deletePiece(toRow,toCol);
			Piece kingRook = getPiece(fromRow, 5);
			setPiece(kingRook, fromRow, 7);
			deletePiece(fromRow,5);
			if (kingRook != null) {
				kingRook.resetMoved();
				movedPiece.resetMoved();
			}
			break;
		case QueenSideCastling:
			deletePiece(toRow,toCol);
			Piece queenRook = getPiece(fromRow, 3);
			setPiece(queenRook, fromRow, 0);
			deletePiece(fromRow,3);
			if (queenRook != null) {
				queenRook.resetMoved();
				movedPiece.resetMoved();
			}
			break;
		default:
			setPiece(takenPiece,toRow,toCol);
			break;
		}
		
		if (movedPiece instanceof King) {
			if (movedPiece.getIsWhite()) {
				whiteKingRow = fromRow;
				whiteKingColumn =  fromCol;
			}
			else {
				blackKingRow = fromRow;
				blackKingColumn =  fromCol;
			}
		}
		
		isWhitesTurn = !isWhitesTurn;
		halfMoveCounter = prevHalfMoveCounter;
		if(!lastMove.getIsWhite()) {fullMoveCounter --;}
		
		if (!moveHistory.isEmpty()) {
			onUndoEvent(lastMove.getMoveAsUci(),moveHistory.getLast().getMoveAsUci());
		} else {
			onUndoEvent(lastMove.getMoveAsUci(),"");
		}
	}
	
	public void redoMove() {
		if (redoHistory == null || redoHistory.isEmpty()) {
			return;
		}
		Move lastMove = redoHistory.getLast();
		redoHistory.removeLast();
		moveHistory.add(lastMove);
		
		int fromRow = lastMove.getFromRow();
		int fromCol = lastMove.getFromColumn();
		int toRow = lastMove.getToRow();
		int toCol  = lastMove.getToColumn();
		int postHalfMoveCounter = lastMove.getPostHalfMoveCounter();
		
		Piece movedPiece = lastMove.getPieceMoved();
		setPiece(movedPiece,toRow,toCol);
		deletePiece(fromRow,fromCol);
		movedPiece.moved();
		
		switch(lastMove.getMoveType()) {
		case EnPassant:
			deletePiece(fromRow,toCol);
			break;
		case KingSideCastling:
			Piece kingRook = getPiece(fromRow, 7);
			setPiece(kingRook, fromRow, 5);
			deletePiece(fromRow,7);
			if (kingRook != null) {
				kingRook.moved();
			}
			break;
		case QueenSideCastling:
			Piece queenRook = getPiece(fromRow, 0);
			setPiece(queenRook, fromRow, 3);
			deletePiece(fromRow,0);
			if (queenRook != null) {
				queenRook.moved();
			}
			break;
		case Promotion:
			char promotion = lastMove.getPromotion().toUpperCase().charAt(0);
			if (!lastMove.getIsWhite()) {
				promotion = Character.toLowerCase(promotion);
			}
			setPiece(promotion,toRow,toCol);
			break;
		default:
			break;
		}
		
		if (movedPiece instanceof King) {
			if (movedPiece.getIsWhite()) {
				whiteKingRow = toRow;
				whiteKingColumn =  toCol;
			}
			else {
				blackKingRow = toRow;
				blackKingColumn =  toCol;
			}
		}
		
		isWhitesTurn = !isWhitesTurn;
		halfMoveCounter = postHalfMoveCounter;
		if(!lastMove.getIsWhite()) {fullMoveCounter ++;}
		
		onRedoEvent(lastMove.getMoveAsUci());
	}
	
	
	
	//For example Pa5
	public void setPiece(String input) {
		input = input.replace(" ","");
		char fenChar = input.charAt(0);
		int inputColumn = (int)(input.charAt(1)) - (int)'a';
		int inputRow = 8 - ((int)(input.charAt(2)) - (int)'0');
		setPiece(fenChar, inputRow, inputColumn);
	}
	
	public String getPiece(String input) {
		input = input.replace(" ","");
		int inputColumn = (int)(input.charAt(0)) - (int)'a';
		int inputRow = 8 - ((int)(input.charAt(1)) - (int)'0');
		Piece piece = getPiece(inputRow,inputColumn);
		if (piece == null) {
			return null;
		}
		return piece.getPieceChar();
	}
	
	public boolean getIsPieceWhite(String input) {
		input = input.replace(" ","");
		int inputColumn = (int)(input.charAt(0)) - (int)'a';
		int inputRow = 8 - ((int)(input.charAt(1)) - (int)'0');
		Piece piece = getPiece(inputRow,inputColumn);
		if (piece == null) {
			return false;
		}
		return piece.getIsWhite();
	}
	
	public Image getPieceImage(String input) {
		input = input.replace(" ","");
		int inputColumn = (int)(input.charAt(0)) - (int)'a';
		int inputRow = 8 - ((int)(input.charAt(1)) - (int)'0');
		Piece piece = getPiece(inputRow,inputColumn);
		if (piece == null) {
			return null;
		}
		return piece.getImage();
	}
	
	//For example e2d4 or e7e8Q
	public void playMove(String input) {
		input = input.replace(" ","");
		int inputFromColumn = (int)(input.charAt(0)) - (int)'a';
		int inputFromRow = 8 - ((int)(input.charAt(1)) - (int)'0');
		int inputToColumn = (int)(input.charAt(2)) - (int)'a';
		int inputToRow = 8 - ((int)(input.charAt(3)) - (int)'0');
		if (input.length() > 4) {
			String promotedTo = String.valueOf(input.charAt(4));
			playMove(inputFromRow, inputFromColumn, inputToRow, inputToColumn,promotedTo);
		}
		else {
			playMove(inputFromRow, inputFromColumn, inputToRow, inputToColumn);
		}
	}
	
	public boolean isMoveValid(String input) {
		input = input.replace(" ","");
		int inputFromColumn = (int)(input.charAt(0)) - (int)'a';
		int inputFromRow = 8 - ((int)(input.charAt(1)) - (int)'0');
		int inputToColumn = (int)(input.charAt(2)) - (int)'a';
		int inputToRow = 8 - ((int)(input.charAt(3)) - (int)'0');
		return isMoveValid(inputFromRow, inputFromColumn, inputToRow, inputToColumn);
	}
	
	public boolean isWhiteInCheck() {
		return isPieceUnderAttack(true, whiteKingRow, whiteKingColumn);
	}
	
	public boolean isBlackInCheck() {
		return isPieceUnderAttack(false, blackKingRow, blackKingColumn);
	}
	
	public String getWhiteKingPosition() {
		String pos = positionToUci(whiteKingRow,whiteKingColumn);
		return pos;
	}

	public String getBlackKingPosition() {
		String pos = positionToUci(blackKingRow,blackKingColumn);
		return pos;
	}
	
	public void createEmptyBoard(){
        board = new Piece[8][8];
        
        halfMoveCounter = 0;
    	fullMoveCounter = 0;
    	
		whiteKingRow = 0;
		whiteKingColumn = 0;
		blackKingRow = 0;
		blackKingColumn = 0;
	}
	
	public void createBoardFromFen(String fen) {
		if (fen == null || fen.isBlank()) {
			createDefaultBoard();
			return;
		}
		
		String[] parts = fen.trim().split(" ");
		if (parts.length < 2) {
			createDefaultBoard();
			return;
		}

        board = new Piece[8][8];
        halfMoveCounter = 0;
    	fullMoveCounter = 1;
        moveHistory.clear();
        redoHistory.clear();
        
        String ranks[] = parts[0].split("/");
        if (ranks.length != 8) {
			createDefaultBoard();
			return;
        }
        
        for (int row = 0; row < 8; row++) {
        	int col = 0;
        	for (int i = 0; i < ranks[row].length(); i++) {
        		char c = ranks[row].charAt(i);
        		if (Character.isDigit(c)) {
        			col += Character.getNumericValue(c);
        		}
        		else {
        			setPiece(c, row, col);
        			
        			if (c == 'K') {
        				whiteKingRow = row;
        				whiteKingColumn = col;
        			}
        			else if (c == 'k'){
            			blackKingRow = row;
            			blackKingColumn = col;
        			}
        			col++;
        		}
        	}
        }
        
        isWhitesTurn = (parts[1].equalsIgnoreCase("w"));
		
        if (parts.length > 2) {
        	applyCastlingRights(parts[2]);
        }
        
        if (parts.length > 3 && !parts[3].equals("-")) {
        	applyEnPassant(parts[3]);
        }
        
        if (parts.length > 4) {
        	halfMoveCounter = Integer.parseInt(parts[4]);
        }
        
        if (parts.length > 5) {
        	fullMoveCounter = Integer.parseInt(parts[5]);
        }

		onGameStartEvent(fen);
        evaluateGameState();
    }
	
	private void applyCastlingRights(String castlingRights) {
		if(!castlingRights.contains("K") && board[7][7] instanceof Rook) {
			board[7][7].moved();
		}
		if(!castlingRights.contains("Q") && board[7][0] instanceof Rook) {
			board[7][0].moved();
		}
		if(!castlingRights.contains("k") && board[0][7] instanceof Rook) {
			board[0][7].moved();
		}
		if(!castlingRights.contains("q") && board[0][0] instanceof Rook) {
			board[0][0].moved();
		}
	}
	
	private void applyEnPassant(String enPassant) {
		int col = enPassant.charAt(0) - 'a';
		int targetRow = 8 - (enPassant.charAt(1) - '0');
		Boolean isWhite = false;
		int fromRow = 0;
		int toRow = 0;
		
		if (targetRow == 5) {
			isWhite = true;
			fromRow = 6;
			toRow = 4;
		}
		else {
			isWhite = false;
			fromRow = 1;
			toRow = 3;
		}
		
		Move enPassantMove = new Move(Move.MoveType.DoublePawn, fromRow, col, toRow, col, isWhite);
		moveHistory.add(enPassantMove);
		
	}
	
	public void createDefaultBoard() {
        createBoardFromFen(defaultGameBoardFen);
    }

	public Boolean hasLegalMoves(Boolean isWhite) {
		for (int fromRow = 0; fromRow < 8; fromRow++) {
            for (int fromCol = 0; fromCol < 8; fromCol++) {
            	Piece piece = board[fromRow][fromCol];
            	
            	if (piece == null || piece.getIsWhite() != isWhite) {
            		continue;
            	}
            	
            	for (int toRow = 0; toRow < 8; toRow++) {
                    for (int toCol = 0; toCol < 8; toCol++) { 
                    	if(isSimulatedMoveValid(fromRow,fromCol,toRow,toCol)) {
                    		return true;
                    	}
                    }
            	} 
            }
		}
		return false;
	}
	
	public String evaluateGameState() {
		String gameState = "";
		Boolean isInCheck;
		Boolean canMove;
		if (isWhitesTurn) {
			isInCheck = isWhiteInCheck();
		}
		else {
			isInCheck = isBlackInCheck();
		}
		canMove = hasLegalMoves(isWhitesTurn);
		if (isInCheck) {
			if(!canMove) {
				if(isWhitesTurn) {
					// Whites Turn White can't move and is under check
					gameState = "BW";
				}
				else {
					// Blacks Turn Black can't move and is under check
					gameState = "WW";
				}
			}else {
				if(isWhitesTurn) {
					onUnderCheckEvent("W");
				}
				else {
					onUnderCheckEvent("B");
				}
			}
		}
		else {
				if(!canMove) {
					gameState = "D";
				}
		}
		
		if (threeMoveRepitition() || fiftyMoveRuleCheck()) {
			gameState = "D";
		}
		
		if (!gameState.isBlank()) {
			onGameOverEvent(gameState);
		}
		return gameState;
	}
	
	private boolean threeMoveRepitition() {
		String currentBoardState = getBoardAsFen();
		int boardRep = 0;
		for (Move move: moveHistory) {
			if (move.getFenBoardState() == null) {
				return false;
			}
			if (move.getFenBoardState().equals(currentBoardState)) {
				boardRep++;
			}
		}
		return (boardRep >= 3);
	}
	
	private boolean fiftyMoveRuleCheck() {
		if (halfMoveCounter > 99) {
			return true;
		}
		return false;
	}
	
	private void deletePiece(int row, int column) {
		setPiece('-',row,column);
	}
	
	private void setPiece(char fenChar, int row, int column) {
		char columnChar = columnToUci(column);
		switch(fenChar) {
		case 'P':
			board[row][column] = new Pawn(true,columnChar);
			break;
		case 'p':
			board[row][column] = new Pawn(false,columnChar);
			break;
		case 'B':
			board[row][column] = new Bishop(true);
			break;
		case 'b':
			board[row][column] = new Bishop(false);
			break;
		case 'N':
			board[row][column] = new Knight(true);
			break;
		case 'n':
			board[row][column] = new Knight(false);
			break;
		case 'R':
			board[row][column] = new Rook(true);
			break;
		case 'r':
			board[row][column] = new Rook(false);
			break;
		case 'Q':
			//For example e2d4
			board[row][column] = new Queen(true);
			break;
		case 'q':
			board[row][column] = new Queen(false);
			break;
		case 'K':
			board[row][column] = new King(true);
			break;
		case 'k':
			board[row][column] = new King(false);
			break;
		case '-':
			board[row][column] = null;
			break;
		default:
			board[row][column] = null;
			break;
		}
	}
	
	private Piece getPiece(int row, int column) {
		return board[row][column];
	}
	
	private void setPiece(Piece piece, int row, int column) {
		board[row][column] = piece;
	}
	
	private Image getPieceImage(int row, int column) {
		if(getPiece(row,column) == null) {
			return null;
		}
		return getPiece(row,column).getImage();
	}
	
	private String getPieceText(int row, int column) {
		if(getPiece(row,column) == null) {
			return "";
		}
		return getPiece(row,column).toString();
	}
	
	private boolean isPointNotInBoard(int point) {
		if (point < 8 && point > -1) {
			return false;
		}
		return true;
	}
	
	private boolean isSimulatedMoveValid(int fromRow, int fromColumn, int toRow, int toColumn) {
		return (getSimulatedValidMove(fromRow,fromColumn,toRow,toColumn) != null);
	}

	private Move getSimulatedValidMove(int fromRow, int fromColumn, int toRow, int toColumn) {
		if (fromRow == toRow && fromColumn == toColumn) {
			return null;
		}
		
		Piece pieceSelected = getPiece(fromRow,fromColumn);
		Piece pieceCaptured = getPiece(toRow,toColumn);
		Piece enPassantCaptured = null;
		
		if (pieceSelected == null) {
			return null;
		}
		
		Move playedMove = pieceSelected.isMoveValid(board,fromRow,fromColumn,toRow,toColumn);
		if (playedMove != null) {
			if (playedMove.getMoveType() == Move.MoveType.KingSideCastling) {
				if (isPieceUnderAttack(playedMove.getIsWhite(),playedMove.getFromRow(),playedMove.getFromColumn())) {
					return null;
				}
				if (isPieceUnderAttack(playedMove.getIsWhite(),playedMove.getFromRow(),playedMove.getFromColumn() + 1)) {
					return null;
				}
				else if (isPieceUnderAttack(playedMove.getIsWhite(),playedMove.getFromRow(),playedMove.getFromColumn() + 2)) {
					return null;
				}
			}
			else if (playedMove.getMoveType() == Move.MoveType.QueenSideCastling) {
				if (isPieceUnderAttack(playedMove.getIsWhite(),playedMove.getFromRow(),playedMove.getFromColumn())) {
					return null;
				}
				if (isPieceUnderAttack(playedMove.getIsWhite(),playedMove.getFromRow(),playedMove.getFromColumn() - 1)) {
					return null;
				}
				else if (isPieceUnderAttack(playedMove.getIsWhite(),playedMove.getFromRow(),playedMove.getFromColumn() - 2)) {
					return null;
				}
			}
			else if (playedMove.getMoveType() == Move.MoveType.EnPassant) {
				if (moveHistory == null || moveHistory.isEmpty()) {
					return null;
				}
				Move lastMove = moveHistory.getLast();
				if (lastMove == null) {
					return null;
				}
				if (playedMove.getFromRow() != lastMove.getToRow() || playedMove.getToColumn() != lastMove.getToColumn() || lastMove.getMoveType() != Move.MoveType.DoublePawn){
					return null;
				}
				enPassantCaptured = board[fromRow][toColumn];
				deletePiece(fromRow,toColumn);
				board[fromRow][toColumn] = null;
			}
			
			board[toRow][toColumn] = board[fromRow][fromColumn];
			board[fromRow][fromColumn] = null;
			
			int simWhiteKingRow = whiteKingRow;
			int simWhiteKingColumn = whiteKingColumn;
			int simBlackKingRow = blackKingRow;
			int simBlackKingColumn = blackKingColumn;
			
			if (fromRow == whiteKingRow && fromColumn == whiteKingColumn) {
				simWhiteKingRow = toRow;
				simWhiteKingColumn = toColumn;
			}else if (fromRow == blackKingRow && fromColumn == blackKingColumn) {
				simBlackKingRow = toRow;
				simBlackKingColumn = toColumn;
			}
			
			boolean isKingInCheck;
			if (pieceSelected.getIsWhite()) {
				isKingInCheck = isPieceUnderAttack(true,simWhiteKingRow,simWhiteKingColumn);
			} else {
				isKingInCheck = isPieceUnderAttack(false,simBlackKingRow,simBlackKingColumn);
			}
			
			setPiece(pieceSelected,fromRow,fromColumn);
			setPiece(pieceCaptured,toRow,toColumn);
			if (enPassantCaptured != null) {
				setPiece(enPassantCaptured,fromRow,toColumn);
			}
			
			if (!isKingInCheck) {
				return playedMove;
			}
		}
		return null;
	}
	
	private Move getMove(int fromRow, int fromColumn, int toRow, int toColumn) {
		if(isPointNotInBoard(fromRow) || isPointNotInBoard(fromColumn) || isPointNotInBoard(toRow) || isPointNotInBoard(toColumn)) {
			return null;
		}
		Piece piece = getPiece(fromRow,fromColumn);
		if (piece == null) {
			return null;
		}
		if (piece.getIsWhite() != isWhitesTurn) {
			return null;
		}
		return getSimulatedValidMove(fromRow,fromColumn,toRow,toColumn);
	}
	
	private boolean isMoveValid(int fromRow, int fromColumn, int toRow, int toColumn) {
		if(isPointNotInBoard(fromRow) || isPointNotInBoard(fromColumn) || isPointNotInBoard(toRow) || isPointNotInBoard(toColumn)) {
			return false;
		}
		Piece piece = getPiece(fromRow,fromColumn);
		if (piece == null) {
			return false;
		}
		if (piece.getIsWhite() != isWhitesTurn) {
			return false;
		}
		return isSimulatedMoveValid(fromRow,fromColumn,toRow,toColumn);
	}
	
	private String solveConflict(int fromRow, int fromColumn, int toRow, int toColumn, boolean isWhite, String charRep) {
		String conflictName = "";
		Piece mainPiece = getPiece(fromRow,fromColumn); 
		boolean conflictFound = false;
		boolean foundSameColumn = false;
		boolean foundSameRow = false;
		for (int r = 0; r < 8; r ++) {
			for (int c = 0; c < 8; c++) {
				Piece scannedPiece = getPiece(r,c);
				if (scannedPiece == null || scannedPiece == mainPiece) {
					continue;
				}
				if (scannedPiece.getIsWhite() != isWhite || !scannedPiece.getPieceChar().equalsIgnoreCase(charRep)) {
					continue;
				}
				if (!isMoveValid(r,c,toRow,toColumn)) {
					continue;
				}
				conflictFound = true;
				if (c == fromColumn) {
					foundSameColumn = true;
				}
				if (r == fromRow) {
					foundSameRow = true;
				}
			}
		}
		
		if (!conflictFound) {
			return "";
		}
		
		char columnChar = ((char)((int)'a' + fromColumn));
		int rowInt = (8 - fromRow);
		
		if (!foundSameColumn) {
			conflictName += columnChar;
			return conflictName;
		}
		
		if (!foundSameRow) {
			conflictName += rowInt;
			return conflictName;
		}
		
		conflictName = columnChar + "" + rowInt;
		return conflictName;
	}
	
	private void playMove(int fromRow, int fromColumn, int toRow, int toColumn, String toPromoteTo) {
		Move move = getMove(fromRow,fromColumn,toRow,toColumn);
		if (move == null) {
			return;
		}
		move.setPromotion(toPromoteTo.trim().toUpperCase());
		playMove(move);
	}
	
	private void playMove(int fromRow, int fromColumn, int toRow, int toColumn) {
		Move move = getMove(fromRow,fromColumn,toRow,toColumn);
		if (move == null) {
			return;
		}
		playMove(move);
	}
	
	private void playMove(Move move) {
		if (move == null) {
			return;
		}
		if (getPiece(move.getToRow(),move.getToColumn()) != null) {
			onPieceTakenEvent(positionToUci(move.getToRow(),move.getToColumn()));
		}
		if (move.getMoveType() == Move.MoveType.EnPassant) {
			onPieceTakenEvent(positionToUci(move.getFromRow(),move.getToColumn()));
		}
		
		String solveConflict = solveConflict(move.getFromRow(),move.getFromColumn(),move.getToRow(),move.getToColumn(),move.getIsWhite(),move.getPieceMoved().getPieceChar());
		move.setConflictName(solveConflict);
		
		Piece pieceToMove = getPiece(move.getFromRow(),move.getFromColumn());
		setPiece(pieceToMove,move.getToRow(),move.getToColumn());
		deletePiece(move.getFromRow(),move.getFromColumn());
			
		moveHistory.add(move);
		redoHistory.clear();
			
		pieceToMove.moved();
		if (move.getFromRow() == whiteKingRow && move.getFromColumn() == whiteKingColumn) {
			whiteKingRow = move.getToRow();
			whiteKingColumn = move.getToColumn();
		}else if (move.getFromRow() == blackKingRow && move.getFromColumn() == blackKingColumn) {
			blackKingRow = move.getToRow();
			blackKingColumn = move.getToColumn();
		}
		
		String promatedTo = "";
		
		switch(move.getMoveType()) {
		case Normal:
			break;
		case DoublePawn:
			break;
		case QueenSideCastling:
			Piece rookQueenSide = getPiece(move.getToRow(), 0);
			setPiece(rookQueenSide,move.getFromRow(), 3);
			deletePiece(move.getToRow(), 0);
			rookQueenSide.moved();
			break;
		case KingSideCastling:
			Piece rookKingSide = getPiece(move.getToRow(), 7);
			setPiece(rookKingSide,move.getFromRow(), 5);
			deletePiece(move.getToRow(), 7);
			rookKingSide.moved();
			break;
		case Promotion:
			if (!move.getPromotion().isBlank()) {
				promatedTo = move.getPromotion().toUpperCase();
			}
			else {
				promatedTo = onPromotionEvent().toUpperCase();
			}
			if (promatedTo.isBlank()) {
				setPiece(new Queen(move.getIsWhite()),move.getToRow(),move.getToColumn());
				move.setPromotion("Q");
			}
			else {
				if(move.getIsWhite()) {
					setPiece(promatedTo.charAt(0),move.getToRow(),move.getToColumn());
				}
				else {
					setPiece(promatedTo.toLowerCase().charAt(0),move.getToRow(),move.getToColumn());
				}
				move.setPromotion(promatedTo);
			}
			break;
		case EnPassant:
			setPiece(null,move.getFromRow(),move.getToColumn());
			break;
		default:
			System.out.println("Unrecognized move type");
			break;
		}
		
		isWhitesTurn = !isWhitesTurn;
		
		if(move.getIsWhite()) {
			move.setMoveCheck(isBlackInCheck());
		}
		else {
			fullMoveCounter ++;
			move.setMoveCheck(isWhiteInCheck());
		}
		
		move.setPrevHalfMoveCounter(halfMoveCounter);
		halfMoveCounter++;
		if (move.getPieceTaken() != null || move.getPieceMoved() instanceof Pawn) {
			halfMoveCounter = 0;
		}
		move.setPostHalfMoveCounter(halfMoveCounter);
		move.setFenBoardState(getBoardAsFen());
		
		String gameState = evaluateGameState();
		
		if (gameState.equals("WW") || gameState.equals("BW")) {
			move.setMoveMate(true);
		}
		
		onPieceMovedEvent(positionToUci(move.getFromRow(),move.getFromColumn()),positionToUci(move.getToRow(),move.getToColumn()),promatedTo,move.getIsWhite());
		
	}

	private boolean isPieceUnderAttack(boolean isWhite, int row, int column) {
		for(int r = 0; r < 8; r++) {
			for(int c = 0; c < 8; c++) {
				if(getPiece(r,c) == null || getPiece(r,c).getIsWhite() == isWhite) {
					continue;
				}
				if(getPiece(r,c).isMoveValid(board,r, c, row, column) != null)
					return true;
			}
		}
		return false;
	}
	
	
	//Event Handling
	private String onPromotionEvent() {
		if (gameEventListeners.isEmpty()) {
			return "";
		}
		String promoteToPiece = "";
		for (GameEventListener eventListener: gameEventListenersHP) {
			String input = eventListener.onPromotion();
			if(input == null || input.isBlank()) {
				continue;
			}
			promoteToPiece = input;
		}
		for (GameEventListener eventListener: gameEventListeners) {
			String input = eventListener.onPromotion();
			if(input == null || input.isBlank()) {
				continue;
			}
			promoteToPiece = input;
		}
		for (GameEventListener eventListener: gameEventListenersLP) {
			String input = eventListener.onPromotion();
			if(input == null || input.isBlank()) {
				continue;
			}
			promoteToPiece = input;
		}
		return promoteToPiece;
	}
	
	private void onGameOverEvent(String gameOverState) {
		if (gameEventListeners.isEmpty()) {
			return;
		}
		for (GameEventListener eventListener: gameEventListenersHP) {
			eventListener.onGameOver(gameOverState);
		}
		for (GameEventListener eventListener: gameEventListeners) {
			eventListener.onGameOver(gameOverState);
		}
		for (GameEventListener eventListener: gameEventListenersLP) {
			eventListener.onGameOver(gameOverState);
		}
	}

	private void onPieceTakenEvent(String takenAt) {
		if (gameEventListeners.isEmpty()) {
			return;
		}
		for (GameEventListener eventListener: gameEventListenersHP) {
			eventListener.onPieceTaken(takenAt);
		}
		for (GameEventListener eventListener: gameEventListeners) {
			eventListener.onPieceTaken(takenAt);
		}
		for (GameEventListener eventListener: gameEventListenersLP) {
			eventListener.onPieceTaken(takenAt);
		}
	}

	private void onGameStartEvent(String boardFen) {
		if (gameEventListeners.isEmpty()) {
			return;
		}
		for (GameEventListener eventListener: gameEventListenersHP) {
			eventListener.onGameStart(boardFen);
		}
		for (GameEventListener eventListener: gameEventListeners) {
			eventListener.onGameStart(boardFen);
		}
		for (GameEventListener eventListener: gameEventListenersLP) {
			eventListener.onGameStart(boardFen);
		}
	}

	private void onUnderCheckEvent(String team) {
		if (gameEventListeners.isEmpty()) {
			return;
		}
		for (GameEventListener eventListener: gameEventListenersHP) {
			eventListener.onUnderCheck(team);;
		}
		for (GameEventListener eventListener: gameEventListeners) {
			eventListener.onUnderCheck(team);;
		}
		for (GameEventListener eventListener: gameEventListenersLP) {
			eventListener.onUnderCheck(team);;
		}
	}
	
	private void onPieceMovedEvent(String from, String to, String promatedTo, boolean isWhite) {
		if (gameEventListeners.isEmpty()) {
			return;
		}
		for (GameEventListener eventListener: gameEventListenersHP) {
			eventListener.onPieceMoved(from,to,promatedTo,isWhite);
		}
		for (GameEventListener eventListener: gameEventListeners) {
			eventListener.onPieceMoved(from,to,promatedTo,isWhite);
		}
		for (GameEventListener eventListener: gameEventListenersLP) {
			eventListener.onPieceMoved(from,to,promatedTo,isWhite);
		}
	}
	
	private void onUndoEvent(String undoneMove, String lastMove) {
		if (gameEventListeners.isEmpty()) {
			return;
		}
		for (GameEventListener eventListener: gameEventListenersHP) {
			eventListener.onUndoMove(undoneMove, lastMove);
		}
		for (GameEventListener eventListener: gameEventListeners) {
			eventListener.onUndoMove(undoneMove, lastMove);
		}
		for (GameEventListener eventListener: gameEventListenersLP) {
			eventListener.onUndoMove(undoneMove, lastMove);
		}
	}
	
	private void onRedoEvent(String redoneMove) {
		if (gameEventListeners.isEmpty()) {
			return;
		}
		for (GameEventListener eventListener: gameEventListenersHP) {
			eventListener.onRedoMove(redoneMove);
		}
		for (GameEventListener eventListener: gameEventListeners) {
			eventListener.onRedoMove(redoneMove);
		}
		for (GameEventListener eventListener: gameEventListenersLP) {
			eventListener.onRedoMove(redoneMove);
		}
	}

	public String getBoardAsFen() {
		String fen = "";
		int spaceCounter = 0;
		for (int r = 0; r < 8; r++) {
			for (int c = 0; c < 8; c++) {
				if(getPiece(r,c) == null) {
					spaceCounter++;
				}else {
					if (spaceCounter > 0) {
						fen += spaceCounter;
						spaceCounter = 0;
					}
					fen += getPiece(r,c);
				}
			}
			if (spaceCounter > 0) {
				fen += spaceCounter;
				spaceCounter = 0;
			}
			fen += "/";
		}
		if (isWhitesTurn) {
			fen += " w ";
		}
		else {
			fen += " b ";
		}
		return fen;
	}
	//DEBUG CODE
	public void printBoardHeader() {
		if(isWhitesTurn) {
			System.out.println("White's Turn To Play");
		}else {
			System.out.println("Black's Turn To Play");
		}
	}
	
	private String getBoardAsPrintableStringRep() {
		String boardRep = " _a__b__c__d__e__f__g__h_ \n";
		for (int r = 0; r < 8; r++) {
			boardRep += (8 - r);
			boardRep += ("|");
			for (int c = 0; c < 8; c++) {
				Piece piece = getPiece(r,c);
				if(piece == null) {
					boardRep += ("__");
				} else {
					boardRep += (piece + "_");
				}
				boardRep += ("|");
			}
			boardRep += ("\n");
		}
		return boardRep;
	}
	
	public void printBoard() {
		printBoardHeader();
		System.out.print(getBoardAsPrintableStringRep());
	}
	
	public void visualizePieceMovement(String input) {
		input = input.replace(" ","");
		int inputColumn = (int)(input.charAt(0)) - (int)'a';
		int inputRow = 8 - ((int)(input.charAt(1)) - (int)'0');
		visualizePieceMovement(inputRow, inputColumn);
	}
	
	private void visualizePieceMovement(int row, int column) {
		if (isPointNotInBoard(row) || isPointNotInBoard(column)) {
			System.out.println("Point is not in the board");
			printBoard();
			return;
		}
		if(getPiece(row,column) == null) {
			System.out.println("No Piece detected at given position");
			printBoard();
			return;
		}
		printBoardHeader();
		for (int boardRow = 0; boardRow < 8; boardRow++) {
			System.out.print(8 - boardRow);
			System.out.print("|");
			for (int boardColumn = 0; boardColumn < 8; boardColumn ++) {
				Piece piece = board[boardRow][boardColumn];
				if(isMoveValid(row,column,boardRow,boardColumn)) {;
					System.out.print(positionToUci(boardRow,boardColumn));
				} else if(piece == null) {
					System.out.print("__");
				}else {
					System.out.print(piece + "_");
				}
				System.out.print("|");
			}
			System.out.print("\n");
		}
	}
}
