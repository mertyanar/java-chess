package edu.beykent.chessproject.engine.externalengine;

import edu.beykent.chessproject.engine.EngineWithEloSettings;
import edu.beykent.chessproject.game.*;
import java.io.*;  //for talking with exe files
import javax.swing.SwingUtilities; //for solving pieces reload bug

public class StockfishBasedExternalEngine implements EngineWithEloSettings {

	private Game game;
	private int elo;
	private boolean isWhite;
	private boolean isActive = false;
	
	private BufferedReader reader;
	private OutputStreamWriter writer;
	private boolean isGamePlaying = false;
	private double currentEval = 0.0;
	
	public StockfishBasedExternalEngine(String enginePath, Game game){
		this.game = game;
		
		try {
			Process p = new ProcessBuilder(enginePath).start();
			reader = new BufferedReader(new InputStreamReader((p.getInputStream())));
			writer = new OutputStreamWriter(p.getOutputStream());
			send("uci");
		}
		catch (IOException e) {
			e.printStackTrace();
		}
			
		game.addGameEventListener(new GameEventAdapter() {
			@Override
			public void onGameStart(String fen) {
				System.out.println("STARTED -> engine is active: " + isActive + " | engineIsWhite: " + isWhite);
				isGamePlaying = false;
				if (!isActive) {
					return;
				}
				isGamePlaying = true;
				if (isWhite) {
					playMove();
				}
			}

			@Override
			public void onPieceMoved(String movedFrom, String movedTo, String promotedTo, boolean movedIsWhite) {
				if (!isActive || !isGamePlaying) {
					return;
				}
				
				if (isWhite != movedIsWhite) {
					playMove();
				}
			}

			@Override
			public void onGameOver(String gameState) {
				isGamePlaying = false;
			}

			@Override
			public void onUndoMove(String undoneMove, String lastMove) {
				if(isActive) {
					isGamePlaying = true;
				}
			}
		});
		
	}
	
	public String toString() {
		return "Stockfish Engine";
	}
	
	public void setElo(int elo) {
		System.out.println("Elo has been set to: " + elo);
		this.elo = elo;
		send("setoption name UCI_LimitStrength value true");
		send("setoption name UCI_Elo value " + elo);
	}
	
	public int getElo() {
		return elo;
	}
	
	public double getEval() {
		return currentEval;
	}
	
	public boolean getIsWhite() {
		return isWhite;
	}

	public void setIsWhite(boolean isWhite) {
		this.isWhite = isWhite;
	}

	public boolean getIsActive() {
		return isActive;
	}

	public void setActive(boolean isGameLocal) {
		this.isActive = isGameLocal;
	}
	
	private void playMove() {
		if (!isGamePlaying || !isActive) {
			return;
		}
			try {
				String fen = game.getBoardAsFen().trim().replace("/ ", " ") + " KQkq - 0 1";
				System.out.println("FEN: " + fen);
				send("position fen " + fen);
				send("go movetime 500");
				
				String line;
				while ((line = reader.readLine()) != null) {
					if (line.startsWith("info") && line.contains("score")) {
						String[] parsedLine = line.split(" ");
						double eval = 0;
						for (int i = 0; i < parsedLine.length - 1; i++) {
							if (parsedLine[i].equals("cp")) {
								eval = Double.parseDouble(parsedLine[i+1])/ 100.0;
								break;
							} else if (parsedLine[i].equals("mate")) {
								eval = 100;
								break;
							}
						}
						if(!isWhite) {
							eval = -eval;
						}
						
						currentEval = eval;
					}
					
					
					if (line.startsWith("bestmove")) {
						System.out.println("Stockfish played: " + line);
						String move = line.split(" ")[1].substring(0, 4);
						SwingUtilities.invokeLater(() -> game.playMove(move));
						break;
					}
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
	}
	
	private void send(String cmd) {
		try {
			if (writer != null) {
				writer.write(cmd + "\n");
				writer.flush();
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}