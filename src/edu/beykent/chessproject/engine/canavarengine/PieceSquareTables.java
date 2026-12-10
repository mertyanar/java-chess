package edu.beykent.chessproject.engine.canavarengine;

import edu.beykent.chessproject.game.Game;

public class PieceSquareTables {
	
	//Created using Simplified Evaluation Function by Tomasz Michnnieswki
	
	static int pawnMaterial = 100;
	static int knightMaterial = 320;
	static int bishopMaterial = 330;
	static int rookMaterial = 500;
	static int queenMaterial = 900;
	static int kingMaterial = 20000;
	
	static int[][] pawnTable = {
			 {0,  0,  0,  0,  0,  0,  0,  0},
			 {50, 50, 50, 50, 50, 50, 50, 50},
			 {10, 10, 20, 30, 30, 20, 10, 10},
			 {5,  5, 10, 25, 25, 10,  5,  5},
			 {0,  0,  0, 20, 20,  0,  0,  0},
			 {5, -5,-10,  0,  0,-10, -5,  5},
			 {5, 10, 10,-20,-20, 10, 10,  5},
			 {0,  0,  0,  0,  0,  0,  0,  0}
	};
	
	static int[][] knightTable = {
			{-50,-40,-30,-30,-30,-30,-40,-50},
			{-40,-20,  0,  0,  0,  0,-20,-40},
			{-30,  0, 10, 15, 15, 10,  0,-30},
			{-30,  5, 15, 20, 20, 15,  5,-30},
			{-30,  0, 15, 20, 20, 15,  0,-30},
			{-30,  5, 10, 15, 15, 10,  5,-30},
			{-40,-20,  0,  5,  5,  0,-20,-40},
			{-50,-40,-30,-30,-30,-30,-40,-50}
	};
	
	static int[][] bishopTable = {
			{-20,-10,-10,-10,-10,-10,-10,-20},
			{-10,  0,  0,  0,  0,  0,  0,-10},
			{-10,  0,  5, 10, 10,  5,  0,-10},
			{-10,  5,  5, 10, 10,  5,  5,-10},
			{-10,  0, 10, 10, 10, 10,  0,-10},
			{-10, 10, 10, 10, 10, 10, 10,-10},
			{-10,  5,  0,  0,  0,  0,  5,-10},
			{-20,-10,-10,-10,-10,-10,-10,-20},
	};
	
	static int[][] rookTable = {
			{ 0,  0,  0,  0,  0,  0,  0,  0},
			{ 5, 10, 10, 10, 10, 10, 10,  5},
			 {-5,  0,  0,  0,  0,  0,  0, -5},
			 {-5,  0,  0,  0,  0,  0,  0, -5},
			 {-5,  0,  0,  0,  0,  0,  0, -5},
			 {-5,  0,  0,  0,  0,  0,  0, -5},
			 {-5,  0,  0,  0,  0,  0,  0, -5},
			 { 0,  0,  0,  5,  5,  0,  0,  0}
	};
	
	static int[][] queenTable = {
			{-20,-10,-10, -5, -5,-10,-10,-20},
			{-10,  0,  0,  0,  0,  0,  0,-10},
			{-10,  0,  5,  5,  5,  5,  0,-10},
			{ -5,  0,  5,  5,  5,  5,  0, -5},
			{  0,  0,  5,  5,  5,  5,  0, -5},
			{-10,  5,  5,  5,  5,  5,  0,-10},
			{-10,  0,  5,  0,  0,  0,  0,-10},
			{-20,-10,-10, -5, -5,-10,-10,-20}
	};
	
	static int[][] mgKingTable = {
			{-30,-40,-40,-50,-50,-40,-40,-30},
			{-30,-40,-40,-50,-50,-40,-40,-30},
			{-30,-40,-40,-50,-50,-40,-40,-30},
			{-30,-40,-40,-50,-50,-40,-40,-30},
			{-20,-30,-30,-40,-40,-30,-30,-20},
			{-10,-20,-20,-20,-20,-20,-20,-10},
			 {20, 20,  0,  0,  0,  0, 20, 20},
			 {20, 30, 10,  0,  0, 10, 30, 20}
	};
	
	static int[][] egKingTable = {
			{-50,-40,-30,-20,-20,-30,-40,-50},
			{-30,-20,-10,  0,  0,-10,-20,-30},
			{-30,-10, 20, 30, 30, 20,-10,-30},
			{-30,-10, 30, 40, 40, 30,-10,-30},
			{-30,-10, 30, 40, 40, 30,-10,-30},
			{-30,-10, 20, 30, 30, 20,-10,-30},
			{-30,-30,  0,  0,  0,  0,-30,-30},
			{-50,-30,-30,-30,-30,-30,-30,-50}	
	};
	
	
	
	public static int getPieceValue(Game game, int row, int column, boolean isEndGame) {
		int pieceValue = 0;
		int sign = 1;
		String pos = game.positionToUci(row, column);
		String piece = game.getPiece(pos);
		if (piece == null || piece.isEmpty()) {
			return 0;
		}
		boolean isWhite = game.getIsPieceWhite(pos);
		if(!isWhite) {
			//Mirror the values for look-up tables
			row = 7 - row;
			//Set value to -1
			sign = -1;
		}
		switch(piece.toUpperCase()) {
		case "P":
			pieceValue = pawnMaterial + pawnTable[row][column];
			break;
		case "N":
			pieceValue = knightMaterial + knightTable[row][column];
			break;
		case "B":
			pieceValue = bishopMaterial + bishopTable[row][column];
			break;
		case "R":
			pieceValue = rookMaterial + rookTable[row][column];
			break;
		case "Q":
			pieceValue = queenMaterial + queenTable[row][column];
			break;
		case "K":
			int mgPieceValue = kingMaterial + mgKingTable[row][column];
			int egPieceValue = kingMaterial + egKingTable[row][column];
			if(isEndGame) {
				pieceValue = egPieceValue;
			}
			else {
				pieceValue = mgPieceValue;
			}
			break;
		}
		
		return pieceValue * sign;
	}
}
