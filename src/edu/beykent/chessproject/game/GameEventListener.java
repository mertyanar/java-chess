package edu.beykent.chessproject.game;

public interface GameEventListener{
	void onPieceTaken(String takenOn);
	void onGameStart();
	String onPromotion();
	void onGameOver(String gameState); // gameState = WW (WhiteWon), BW (BlackWon), D (Draw)
	void onUnderCheck(String team); // team = W (White), B (Black)
	void onPieceMoved(String movedFrom, String movedTo, String promotedTo);
}
