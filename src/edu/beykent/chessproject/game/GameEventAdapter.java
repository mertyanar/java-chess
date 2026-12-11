package edu.beykent.chessproject.game;

public abstract class GameEventAdapter implements GameEventListener{
	public void onPieceTaken(String takenOn) {
		return;
	}
	public void onGameStart(String boardFen) {
		return;
	}
	public String onPromotion() {
		return "";
	}
	public void onGameOver(String gameState) { // gameState = WW (WhiteWon), BW (BlackWon), D (Draw)
		return;
	}
	public void onUnderCheck(String team) { // team = W (White), B (Black)
		return;
	}
	public void onPieceMoved(String movedFrom, String movedTo, String promotedTo, boolean isWhite){
		return;
	}
	// Not implemented yet
	// void onUndoMove();
	// void onRedoMove();
	public void onUndoMove(String undoneMove, String lastMove) {
		return;
	}
	public void onRedoMove(String moveRedone) {
		return;
	}
}
