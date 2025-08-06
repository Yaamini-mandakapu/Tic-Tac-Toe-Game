package com.tictactoegame.java;

import java.util.Random;
import java.util.Scanner;

class TicTacToe{
	static char[][] board;
	
	public TicTacToe() {
		board = new char[3][3];
		initBoard();
	}
	void initBoard() {
		for(int i=0; i<board.length; i++) {
			for(int j=0; j<board[i].length; j++) {
				board[i][j] = ' ';
			}
		}
	}
	
	static void displayBoard() {
		System.out.println("-------------");
		for(int i=0; i<board.length; i++) {
			System.out.print("| ");
			for(int j=0; j<board[i].length; j++) {
				System.out.print(board[i][j]+ " | ");
			}
			System.out.println();
			System.out.println("-------------");
		}
	}
	
	static void placeMark(int row, int col, char mark) {
		if(row>=0 && row<=2 && col>=0 && col<=2) {
			board[row][col] = mark;
		}else {
			System.out.println("Invalid Position");
		}
	}
    static boolean checkColumnWin() {
     
		  for(int j=0; j<=2; j++) {
			  if(board[0][j] != ' '  && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
				  return true;
			  }
		   }
	
    return false;
  }
	
	 static boolean checkRowWin() {
		 
	 	  for(int i=0; i<=2; i++) {
			     if(board[i][0] != ' ' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
				       return true;
			    }
		   }
		
	    
		return false;
    }
	
	static boolean checkDiagonalWin() {
		if(board[0][0] != ' ' && board[0][2] != ' ' &&
			board[0][0] == board[1][1] && board[1][1] == board[2][2] ||
			board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
			return true;
		}
	    return false;
	}
	
	static boolean checkDraw() {
		for(int i=0; i<=2; i++) {
			for(int j=0; j<=2; j++) {
				if(board[i][j] == ' ') {
					return false;
				}
			}
		}
		return true;
	
	}
}

   

abstract class Player {
	String name;
	char mark;
	abstract void makeMove();
	 public boolean isValidMove(int row, int col) {
		    if(row>=0 && row<=2 && col>=0 && col<=2) {
			    if(TicTacToe.board[row][col] ==  ' ') {
				    return true;
			    }
		    }
		    return false;
	    }
	
}

 class HumanPlayer extends Player{
    HumanPlayer(String name, char mark) {
		this.name = name;
		this.mark = mark;
	}
	
    void makeMove() {
		Scanner sc = new Scanner(System.in);
		int row;
		int col;
		do {
			System.out.print("Enter the row ");
			 row = sc.nextInt();
			 System.out.println("Enter the col");
			 col = sc.nextInt();
		}while(!isValidMove(row, col));
		
		TicTacToe.placeMark(row, col, mark);
	}
 }
 class AIPlayer extends Player{
	     AIPlayer(String name, char mark) {
			this.name = name;
			this.mark = mark;
		}
		
	   void makeMove() {
		    int row;
			int col;
			do {
			    Random random = new Random();
			    row = random.nextInt(3);
			    col = random.nextInt(3);
			}while(!isValidMove(row, col));
			
			TicTacToe.placeMark(row, col, mark);
		}	
	  
  }

	
 class LaunchGame {
	 public static void main(String[] args) {
			TicTacToe ttt = new TicTacToe();
			
		
			HumanPlayer p1 = new HumanPlayer("Bob",  'x');
			AIPlayer p2 = new AIPlayer("AI", 'o');
			
			Player cp;
			
			cp = p1;
			
			while(true) {
				System.out.println(cp.name + " turn");
				cp.makeMove();
		        TicTacToe.displayBoard();
		        
		        if(TicTacToe.checkColumnWin() || TicTacToe.checkRowWin() || TicTacToe.checkDiagonalWin()) {
    	        	 System.out.println(cp.name+ " has won");
    	        	 System.out.println("The Game is Over");
    	        	 break;
    	        	
    	         }else if(TicTacToe.checkDraw()){
 	  	        	System.out.println("Game is Draw");
 	  	        	break;
 	  	        	
    	         }else {
    	        	 if(cp == p1) {
 			        	cp = p2;
 			         }else if(cp == p2){
 			        	cp = p1;
 			         }
    	         }
		        
		        
		          
			}
			System.out.println("play Again!");
	 }
	
}

	


	

