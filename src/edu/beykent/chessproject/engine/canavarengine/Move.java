package edu.beykent.chessproject.engine.canavarengine;

class Move{
	String from;
	String to;
	String promotedTo;
	int eval;
	boolean isWhite;
	Move bestContinuation;

	public boolean isWhite() {
		return isWhite;
	}

	public void setWhite(boolean isWhite) {
		this.isWhite = isWhite;
	}
	
	public Move getBestContinuation() {
		return bestContinuation;
	}

	public void setBestContinuation(Move bestContinuation) {
		this.bestContinuation = bestContinuation;
	}

	public Move(String from, String to, String promotedTo, boolean isWhite, int eval, Move bestContinuation) {
		this.from = from;
		this.to = to;
		this.promotedTo = promotedTo;
		this.isWhite = isWhite;
		this.eval = eval;
		this.bestContinuation = bestContinuation;
	}
	
	public Move(String from, String to, String promotedTo, boolean isWhite) {
		this(from,to,promotedTo,isWhite,0,null);
	}
	
	public Move(String from, String to, String promotedTo) {
		this(from,to,promotedTo,false);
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
