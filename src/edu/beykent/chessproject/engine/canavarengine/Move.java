package edu.beykent.chessproject.engine.canavarengine;

class Move{
	private String from;
	private String to;
	private String promotedTo;
	private int eval;
	private boolean isWhite;

	public boolean isWhite() {
		return isWhite;
	}

	public void setWhite(boolean isWhite) {
		this.isWhite = isWhite;
	}

	public Move(String from, String to, String promotedTo, boolean isWhite, int eval) {
		this.from = from;
		this.to = to;
		this.promotedTo = promotedTo;
		this.isWhite = isWhite;
		this.eval = eval;
	}
	
	public Move(String from, String to, String promotedTo, boolean isWhite) {
		this(from,to,promotedTo,isWhite,0);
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
