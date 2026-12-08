package edu.beykent.chessproject.engine;

public interface EngineMethods {
	boolean isGameLocal = false;
	boolean isWhite = false;
	public void setElo(int elo);
	public int getElo();
	public double getEval();
	public void setGameLocal(boolean isLocal);
	public boolean getGameLocal();
	public void setIsWhite(boolean isWhite);
	public boolean getIsWhite();
}
