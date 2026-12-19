package edu.beykent.chessproject;

import edu.beykent.chessproject.engine.Engine;

import edu.beykent.chessproject.engine.canavarengine.CanavarEngine;
import edu.beykent.chessproject.engine.canavarengine.RandomizerEngine;
import edu.beykent.chessproject.engine.externalengine.StockfishBasedExternalEngine;
import edu.beykent.chessproject.game.Game;
import edu.beykent.chessproject.ui.UiMain;

public class Main {

	public static void main(String[] args) {
		Game game = new Game();
		
		RandomizerEngine re = new RandomizerEngine(game);
		CanavarEngine ce = new CanavarEngine(game);
		StockfishBasedExternalEngine se = new StockfishBasedExternalEngine("engine/stockfish.exe",game);
		
		Engine[] engines = {ce,se,re};
		// Pass an array of engines to uiMain
		UiMain ui = new UiMain(game,engines);
	}

}
