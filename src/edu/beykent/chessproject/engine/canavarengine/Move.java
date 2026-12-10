package edu.beykent.chessproject.engine.canavarengine;

class Move{
	String from;
	String to;
	String promotedTo;
	int eval;
	
	public Move(String from, String to, String promotedTo, int eval) {
		this.from = from;
		this.to = to;
		this.promotedTo = promotedTo;
		this.eval = eval;
	}
	
	public Move(String from, String to, String promotedTo) {
		this(from,to,promotedTo,0);
	}
	
	@Override
	public String toString() {
		return from + to + promotedTo;
	}
	
	public void setEval(int eval) {
		this.eval = eval;
	}
	
	public int getEval() {
		return eval;
	}
}
