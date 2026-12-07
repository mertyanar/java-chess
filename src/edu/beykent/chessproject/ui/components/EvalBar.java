package edu.beykent.chessproject.ui.components;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;

import javax.swing.JProgressBar;
import javax.swing.SwingConstants;

public class EvalBar extends JProgressBar {
	private double evalValue;
	
	public EvalBar() {
		//setDarkColor(new Color(25,25,112));
		//setLightColor(new Color(224,255,255));
		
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
		this.setValue(evalToPercent(this.getEvalValue())); 
		
		super.paintComponent(g);
		String text = String.valueOf(Math.abs(this.getEvalValue()));
		Font textFont = new Font(Font.SERIF, Font.PLAIN, fontSize);
		g.setFont(textFont);
		g.setColor(Color.BLACK);
		
		FontMetrics metrics = g.getFontMetrics();
		int x = (this.getWidth() - metrics.stringWidth(text)) / 2;
		int y = (this.getHeight() - metrics.getDescent() - 10);
		g.drawString(text, x, y);
	}
}
