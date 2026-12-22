package edu.beykent.chessproject.engine;

public interface EngineWithEloSettings extends Engine {
	public void setElo(int elo);
	public int getElo();
}
