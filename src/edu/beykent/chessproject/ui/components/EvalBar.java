package edu.beykent.chessproject.ui.components;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;

import javax.swing.JProgressBar;
import javax.swing.SwingConstants;

import edu.beykent.chessproject.engine.Engine;
import edu.beykent.chessproject.game.Game;
import edu.beykent.chessproject.game.GameEventListener;

public class EvalBar extends JProgressBar implements GameEventListener{
	private double evalValue;
	private Game game;
	private Engine engine;
	
	public EvalBar(Game game) {
		//setDarkColor(new Color(25,25,112));
		//setLightColor(new Color(224,255,255));
		this.game = game;
		this.engine = engine;
		
		game.addGameEventListener(this);
		refresh();
		
		setDarkColor(Color.DARK_GRAY);
		setLightColor(Color.GRAY);
		this.setOrientation(SwingConstants.VERTICAL);
	}
	
	public void setLightColor(Color color) {
		this.setForeground(color);
	}
	
	public void setDarkColor(Color color) {
		this.setBackground(color);
	}
	
	public void setEvalValue(double evalValue) {
		this.evalValue = evalValue;
		this.setValue(evalToPercent(this.getEvalValue()));
	}
	
	public double getEvalValue() {
		return evalValue;
	}
	
	public double smoothStep(double d) {
		d = Math.max(0, Math.min(d, 1));
		return (3*d*d - 2*d*d*d);
	}
	
	public int evalToPercent(double evalVal) {
		return (int)(smoothStep(evalVal / 12 + 0.5)*100);
	}
	
	public void paintComponent(Graphics g) {
		int fontSize = 24;
		
		super.paintComponent(g);
		String text = String.valueOf(Math.abs(this.getEvalValue()));
		Font textFont = new Font(Font.SERIF, Font.BOLD, fontSize);
		g.setFont(textFont);
		g.setColor(Color.WHITE);
		
		FontMetrics metrics = g.getFontMetrics();
		int x = (this.getWidth() - metrics.stringWidth(text)) / 2;
		int y = (this.getHeight() - metrics.getDescent() - 10);
		g.drawString(text, x, y);
	}

	public void refresh() {
		if(engine == null) {
			return;
		}
		setEvalValue(engine.getEval());
		repaint();
	}
	
	@Override
	public void onPieceTaken(String takenOn) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onGameStart(String boardFen) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String onPromotion() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void onGameOver(String gameState) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onUnderCheck(String team) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onPieceMoved(String movedFrom, String movedTo, String promotedTo, boolean isWhite) {
		refresh();
		
	}

	@Override
	public void onUndoMove(String undoneMove, String lastMove) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onRedoMove(String moveRedone) {
		// TODO Auto-generated method stub
		
	}
	
	public void setEngine(Engine engine) {
		this.engine = engine;
	}
	
	public Engine getEngine() {
		return engine;
	}
}
