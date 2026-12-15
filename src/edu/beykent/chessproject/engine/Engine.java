package edu.beykent.chessproject.engine;

public interface Engine {
	boolean isActive = false;
	boolean isWhite = false;
	public void setElo(int elo);
	public int getElo();
	public double getEval();
	public void setActive(boolean isActive);
	public boolean getIsActive();
	public void setIsWhite(boolean isWhite);
	public boolean getIsWhite();
	//Important note add a public String toString(); for ui to show the engines name
}
