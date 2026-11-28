package edu.beykent.chessproject;

import java.util.Scanner;

import edu.beykent.chessproject.game.Game;
import edu.beykent.chessproject.game.Game.GameEventListener;

public class Main implements GameEventListener{
	//This is for debug reasons change later
	public static void main(String[] args) {
		new Main();
	}
	
	public Main() {
		Game game = new Game();
		game.addGameEventListener(this);
		
		Scanner sc = new Scanner(System.in);
		while (true) {
			game.printBoard();
			System.out.print("Select Piece: ");
			String from = sc.nextLine();
			game.visualizePieceMovement(from);
			System.out.print("Play Move: ");
			String to = sc.nextLine();
			game.playMove(from+to);
		}
	}

	@Override
	public void onPieceTaken() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onGameStart() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String onPromotion() {
		// TODO Auto-generated method stub
		return "Q";
	}

	@Override
	public void onWhiteWon() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onBlackWon() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onWhiteUnderCheck() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onBlackUnderCheck() {
		// TODO Auto-generated method stub
		
	}
}
