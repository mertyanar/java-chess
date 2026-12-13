package edu.beykent.chessproject;

import edu.beykent.chessproject.engine.canavarengine.CanavarEngine;
//import edu.beykent.chessproject.engine.canavarengine.CanavarEngine;
import edu.beykent.chessproject.engine.stockfishengine.StockfishEngine;
import edu.beykent.chessproject.game.Game;
import edu.beykent.chessproject.ui.UiMain;

public class Main {

	public static void main(String[] args) {
		Game game = new Game();
		//W.I.P uncomment to test
		// Custom engines are not meant to use as they are very unoptimized
		// They are there to show an example usage on engine class and how chess engines work
		//CanavarEngine ce = new CanavarEngine(game);
		StockfishEngine se = new StockfishEngine(game);
		//DrawfishEngine de = new DrawfishEngine(game);
		// Pass the engine you wanna use to ui, example: ce, se, de... 
		UiMain ui = new UiMain(game,se);
	}

}
