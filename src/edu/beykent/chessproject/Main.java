package edu.beykent.chessproject;

import edu.beykent.chessproject.engine.canavarengine.CanavarEngine;
import edu.beykent.chessproject.engine.stockfishengine.StockfishEngine;
import edu.beykent.chessproject.game.Game;
import edu.beykent.chessproject.ui.UiMain;

public class Main {

	public static void main(String[] args) {
		Game game = new Game();
		//W.I.P uncomment to test
		CanavarEngine ce = new CanavarEngine(game);
		StockfishEngine se = new StockfishEngine(game);
		// Pass the engine you wanna use to ui
		UiMain ui = new UiMain(game,ce);
	}

}
