package edu.beykent.chessproject.game;

import java.awt.Image;
import java.util.ArrayList;

import edu.beykent.chessproject.game.pieces.*;

//TODO: Write the rest of documentation Too bored to do that rn
//TODO: Clean the code
//TODO: Change the boolean functions to return Move counterparts
//TODO: FIX EN PASSANT AND DELETE JUST MOVED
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
*  - Game event handling:
*  - implement GameEventListener interface
*  - add GameEventListener to game using addGameEventListener(GameEventListener listener)
*  
*  NOTE: Most events currently dont work and they are here as placeholder
*  - Game events
	void onPieceTaken(String takenOn);
	void onGameStart();
	String onPromotion(); // Return FEN style piece name to notify players selection to promote pawn to
	//(for example return R for rook) Capitalization is not important
	void onGameOver(String gameState); // gameState = WW (WhiteWon), BW (BlackWon), D (Draw)
	void onUnderCheck(String team); // team = W (White), B (Black)
	void onPieceMoved(String movedFrom, String movedTo, String promotedTo); //promatedTo is "" if piece hasnt
	promated to another piece
*  
*  Functions:
*  -Functions for turn order
*   public boolean getIsWhitesTurn() //returns is it whites turn
*   public void setWhitesTurn(boolean isWhitesTurn) // sets is it white's turn
*   public boolean getIsBlacksTurn() //returns is it whites turn
*   public void setBlacksTurn(boolean isWhitesTurn) // sets is it black's turn
*  
*  -Functions for game control
*   //IMPORTANT: Register Images first then create a board
*   public void createDefaultBoard() // Creates an empty board
*   public void createBoardFromFen(String fen) //Creates a board using FEN String
*   public void setPiece(String input) //Input syntax for set piece is FEN+POSITION for example: setPiece(Pd2)
*	public String getPiece(String input) //Returns piece in FEN syntax for example: P
*	public Image getPieceImage(String input) // Returns an Image to represent the piece. Can be used to create an ui
*	public void playMove(String input) //Plays the move uses UCI syntax for example playMove(d2d4)
*	public boolean isMoveValid(String input) //Checks if the move is valid uses UCI syntax for example isMoveValid(d2d4)
*	public boolean isWhiteInCheck()
*	public boolean isBlackInCheck()
	public Boolean hasLegalMoves(Boolean isWhite)
*
*  -Functions for UI settings (No piece has image to represent and path for their images must be declared using these functions)
*   public Image getPieceImage(String input) // Returns an Image to represent the piece. Can be used to create an ui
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
	public interface GameEventListener{
		void onPieceTaken(String takenOn);
		void onGameStart();
		String onPromotion();
		void onGameOver(String gameState); // gameState = WW (WhiteWon), BW (BlackWon), D (Draw)
		void onUnderCheck(String team); // team = W (White), B (Black)
		void onPieceMoved(String movedFrom, String movedTo, String promotedTo);
	}
	ArrayList<GameEventListener> gameEventListeners;
	Piece[][] board;
	boolean isWhitesTurn;
	
	int whiteKingRow;
	int whiteKingColumn;
	
	int blackKingRow;
	int blackKingColumn;
	
	String defaultGameBoardFen = "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1";
	
	Move lastMove;
	
	public Game() {
		gameEventListeners = new ArrayList<GameEventListener>();
		createEmptyBoard();
	}

	public String positionToUCI(int row, int column) {
		String uciRep = "";
		uciRep += ((char)((int)'a' + column));
		uciRep += (8 - row);
		return uciRep;
	}
	
	public void addGameEventListener(GameEventListener listener) {
		if (!gameEventListeners.contains(listener)) {
			gameEventListeners.add(listener);
		}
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
	
	//For example e2d4
	public void playMove(String input) {
		input = input.replace(" ","");
		int inputFromColumn = (int)(input.charAt(0)) - (int)'a';
		int inputFromRow = 8 - ((int)(input.charAt(1)) - (int)'0');
		int inputToColumn = (int)(input.charAt(2)) - (int)'a';
		int inputToRow = 8 - ((int)(input.charAt(3)) - (int)'0');
		playMove(inputFromRow, inputFromColumn, inputToRow, inputToColumn);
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
	
	public void createEmptyBoard(){
        board = new Piece[8][8];
		
		whiteKingRow = 0;
		whiteKingColumn = 0;
		blackKingRow = 0;
		blackKingColumn = 0;
	}
	
	public void createBoardFromFen(String fen) {
		if (fen == null || fen.isBlank()) {
			return;
		}
		
		String[] parts = fen.trim().split("\\s+");
		if (parts.length < 2) {
			return;
		}

        board = new Piece[8][8];
        lastMove = null;
        
        String ranks[] = parts[0].split("/");
        if (ranks.length != 8) {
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
        
        evaluateGameState();
		onGameStartEvent();
    }
	
	void applyCastlingRights(String castlingRights) {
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
	
	void applyEnPassant(String enPassant) {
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
		
		lastMove = new Move(Move.MoveType.DoublePawn, fromRow, col, toRow, col, isWhite);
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
	
	void evaluateGameState() {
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
					onGameOverEvent("BW");
				}
				else {
					// Blacks Turn Black can't move and is under check
					onGameOverEvent("WW");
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
					onGameOverEvent("D");
				}
		}
	}
	
	void setPiece(char FENchar, int row, int column) {
		switch(FENchar) {
		case 'P':
			board[row][column] = new Pawn(true);
			break;
		case 'p':
			board[row][column] = new Pawn(false);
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
		default:
			board[row][column] = null;
			break;
		}
	}
	
	Piece getPiece(int row, int column) {
		return board[row][column];
	}
	
	void setPiece(Piece piece, int row, int column) {
		board[row][column] = piece;
	}
	
	Image getPieceImage(int row, int column) {
		if(board[row][column] == null) {
			return null;
		}
		return board[row][column].getImage();
	}
	
	String getPieceText(int row, int column) {
		if(board[row][column] == null) {
			return "";
		}
		return board[row][column].toString();
	}
	
	boolean isPointNotInBoard(int point) {
		if (point < 8 && point > -1) {
			return false;
		}
		return true;
	}
	
	boolean isSimulatedMoveValid(int fromRow, int fromColumn, int toRow, int toColumn) {
		return (getSimulatedValidMove(fromRow,fromColumn,toRow,toColumn) != null);
	}

	Move getSimulatedValidMove(int fromRow, int fromColumn, int toRow, int toColumn) {
		if (fromRow == toRow && fromColumn == toColumn) {
			return null;
		}
		
		Piece pieceSelected = board[fromRow][fromColumn];
		Piece pieceCaptured = board[toRow][toColumn];
		Piece enPassantCaptured = null;
		
		if (pieceSelected == null) {
			return null;
		}
		
		Move playedMove = pieceSelected.isMoveValid(board,fromRow,fromColumn,toRow,toColumn);
		if (playedMove != null) {
			if (playedMove.moveType == Move.MoveType.KingSideCastling) {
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
			else if (playedMove.moveType == Move.MoveType.QueenSideCastling) {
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
			else if (playedMove.moveType == Move.MoveType.EnPassant) {
				if (lastMove == null) {
					return null;
				}
				if (playedMove.getFromRow() != lastMove.getToRow() || playedMove.getToColumn() != lastMove.getToColumn() || lastMove.moveType != Move.MoveType.DoublePawn){
					return null;
				}
				enPassantCaptured = board[fromRow][toColumn];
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
			
			board[fromRow][fromColumn] = pieceSelected;
			board[toRow][toColumn] = pieceCaptured;
			if (enPassantCaptured != null) {
				board[fromRow][toColumn] = enPassantCaptured;
			}
			
			if (!isKingInCheck) {
				return playedMove;
			}
		}
		return null;
	}
	
	Move getMove(int fromRow, int fromColumn, int toRow, int toColumn) {
		if(isPointNotInBoard(fromRow) || isPointNotInBoard(fromColumn) || isPointNotInBoard(toRow) || isPointNotInBoard(toColumn)) {
			return null;
		}
		Piece piece = board[fromRow][fromColumn];
		if (piece == null) {
			return null;
		}
		if (piece.getIsWhite() != isWhitesTurn) {
			return null;
		}
		return getSimulatedValidMove(fromRow,fromColumn,toRow,toColumn);
	}
	
	boolean isMoveValid(int fromRow, int fromColumn, int toRow, int toColumn) {
		if(isPointNotInBoard(fromRow) || isPointNotInBoard(fromColumn) || isPointNotInBoard(toRow) || isPointNotInBoard(toColumn)) {
			return false;
		}
		Piece piece = board[fromRow][fromColumn];
		if (piece == null) {
			return false;
		}
		if (piece.getIsWhite() != isWhitesTurn) {
			return false;
		}
		return isSimulatedMoveValid(fromRow,fromColumn,toRow,toColumn);
	}
	
	void playMove(int fromRow, int fromColumn, int toRow, int toColumn) {
		Move move = getMove(fromRow,fromColumn,toRow,toColumn);
		if (move == null) {
			return;
		}
		playMove(move);
	}
	
	void playMove(Move move) {
		if (move == null) {
			return;
		}
		if (board[move.toRow][move.toColumn] != null) {
			onPieceTakenEvent(positionToUCI(move.toRow,move.toColumn));
		}
		if (move.getMoveType() == move.moveType.EnPassant) {
			onPieceTakenEvent(positionToUCI(move.fromRow,move.toColumn));
		}
		board[move.toRow][move.toColumn] = board[move.fromRow][move.fromColumn];
		board[move.fromRow][move.fromColumn] = null;
			
		lastMove = move;
			
		board[move.toRow][move.toColumn].moved();
		if (move.fromRow == whiteKingRow && move.fromColumn == whiteKingColumn) {
			whiteKingRow = move.toRow;
			whiteKingColumn = move.toColumn;
		}else if (move.fromRow == blackKingRow && move.fromColumn == blackKingColumn) {
			blackKingRow = move.toRow;
			blackKingColumn = move.toColumn;
		}
		
		String promatedTo = "q";
		
		switch(move.moveType) {
		case Move.MoveType.Normal:
			break;
		case Move.MoveType.QueenSideCastling:
			board[move.toRow][move.toColumn + 1] = board[move.toRow][move.toColumn - 2];
			board[move.toRow][move.toColumn - 2] = null;
			board[move.toRow][move.toColumn + 1].moved();
			break;
		case Move.MoveType.KingSideCastling:
			board[move.toRow][move.toColumn - 1] = board[move.toRow][move.toColumn + 1];
			board[move.toRow][move.toColumn + 1] = null;
			board[move.toRow][move.toColumn - 1].moved();
			break;
		case Move.MoveType.Promotion:
			promatedTo = onPromotionEvent().toLowerCase();
			if (promatedTo.isBlank()) {
				setPiece(new Queen(move.isWhite),move.toRow,move.toColumn);
			}
			else {
				if(move.isWhite) {
					setPiece(promatedTo.toUpperCase().charAt(0),move.toRow,move.toColumn);
				}
				else {
					setPiece(promatedTo.charAt(0),move.toRow,move.toColumn);
				}
			}
			break;
		case Move.MoveType.EnPassant:
			setPiece(null,move.fromRow,move.toColumn);
			break;
		default:
			System.out.println("Unrecognized move type");
			break;
		}
		
		onPieceMovedEvent(positionToUCI(move.fromRow,move.fromColumn),positionToUCI(move.toRow,move.toColumn),promatedTo);
		isWhitesTurn = !isWhitesTurn;
		evaluateGameState();
	}

	boolean isPieceUnderAttack(boolean isWhite, int row, int column) {
		for(int r = 0; r < 8; r++) {
			for(int c = 0; c < 8; c++) {
				if(board[r][c] == null || board[r][c].getIsWhite() == isWhite) {
					continue;
				}
				if(board[r][c].isMoveValid(board,r, c, row, column) != null)
					return true;
			}
		}
		return false;
	}
	
	
	//Event Handling
	String onPromotionEvent() {
		if (gameEventListeners.isEmpty()) {
			return "";
		}
		String promoteToPiece = "";
		for (GameEventListener eventListener: gameEventListeners) {
			String input = eventListener.onPromotion();
			if(input.isBlank()) {
				continue;
			}
			promoteToPiece = input;
		}
		return promoteToPiece;
	}
	
	void onGameOverEvent(String gameOverState) {
		if (gameEventListeners.isEmpty()) {
			return;
		}
		for (GameEventListener eventListener: gameEventListeners) {
			eventListener.onGameOver(gameOverState);
		}
	}

	void onPieceTakenEvent(String takenAt) {
		if (gameEventListeners.isEmpty()) {
			return;
		}
		for (GameEventListener eventListener: gameEventListeners) {
			eventListener.onPieceTaken(takenAt);
		}
	}

	void onGameStartEvent() {
		if (gameEventListeners.isEmpty()) {
			return;
		}
		for (GameEventListener eventListener: gameEventListeners) {
			eventListener.onGameStart();
		}
	}

	void onUnderCheckEvent(String team) {
		if (gameEventListeners.isEmpty()) {
			return;
		}
		for (GameEventListener eventListener: gameEventListeners) {
			eventListener.onUnderCheck(team);;
		}
	}
	
	void onPieceMovedEvent(String from, String to, String promatedTo) {
		if (gameEventListeners.isEmpty()) {
			return;
		}
		for (GameEventListener eventListener: gameEventListeners) {
			eventListener.onPieceMoved(from,to,promatedTo);;
		}
	}

	//DEBUG CODE
	public void printBoardHeader() {
		if(isWhitesTurn) {
			System.out.println("White's Turn To Play");
		}else {
			System.out.println("Black's Turn To Play");
		}
		System.out.println(" _a__b__c__d__e__f__g__h_");
	}
	
	public void printBoard() {
		printBoardHeader();
		for (int r = 0; r < 8; r++) {
			System.out.print(8 - r);
			System.out.print("|");
			for (int c = 0; c < 8; c++) {
				Piece piece = board[r][c];
				if(piece == null) {
					System.out.print("__");
				} else {
					System.out.print(piece + "_");
				}
				System.out.print("|");
			}
			System.out.print("\n");
		}
	}
	
	public void visualizePieceMovement(String input) {
		input = input.replace(" ","");
		int inputColumn = (int)(input.charAt(0)) - (int)'a';
		int inputRow = 8 - ((int)(input.charAt(1)) - (int)'0');
		visualizePieceMovement(inputRow, inputColumn);
	}
	
	void visualizePieceMovement(int row, int column) {
		if (isPointNotInBoard(row) || isPointNotInBoard(column)) {
			System.out.println("Point is not in the board");
			printBoard();
			return;
		}
		if(board[row][column] == null) {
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
					System.out.print(positionToUCI(boardRow,boardColumn));
					//System.out.print((char)((int)'a' + boardColumn));
					//System.out.print(8 - boardRow);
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
