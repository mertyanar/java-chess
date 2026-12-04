package edu.beykent.chessproject;

import java.util.Scanner;

import edu.beykent.chessproject.game.*;

public class TerminalMain implements GameEventListener{
	String isGameOver;
	//This is for debug reasons change later
	public static void main(String[] args) {
		new TerminalMain();
	}
	
	public TerminalMain() {
		Game game = new Game();
		game.addGameEventListener(this);
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a FEN String (leave empty for deafult board): ");
		String fen = sc.nextLine();
		game.createBoardFromFen(fen);
		
		while (true) {
			System.out.println("Game History: " + game.getMoveHistoryAsPgi());
			game.printBoard();
			if (isGameOver == "WW") {
				System.out.print("White Won");
				break;
			}
			else if (isGameOver == "BW") {
				System.out.print("Black Won");
				break;
			}
			else if (isGameOver == "D") {
				System.out.print("Draw");
				break;
			}
			System.out.print("Select Piece: ");
			String from = sc.nextLine();
			game.visualizePieceMovement(from);
			System.out.print("Play Move: ");
			String to = sc.nextLine();
			game.playMove(from+to);
		}
		sc.close();
	}

	@Override
	public void onPieceTaken(String takenOn) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onGameStart(String fen) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String onPromotion() {
		Scanner askForPromoScanner = new Scanner(System.in);
		System.out.print("Promote to: ");
		String result = askForPromoScanner.nextLine();
		askForPromoScanner.close();
		return result;
	}

	@Override
	public void onGameOver(String gameState) {
		isGameOver = gameState;
		
	}

	@Override
	public void onUnderCheck(String team) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onPieceMoved(String movedFrom, String movedTo, String promotedTo, boolean isWhite) {
		// TODO Auto-generated method stub
		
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
