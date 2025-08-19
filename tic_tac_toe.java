package first;
import java.util.*;

public class tic_tac_toe {
	public static char[][] board = {
			{' ',' ',' '},
			{' ',' ',' '},
			{' ',' ',' '}
	};
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		char currentplayer='X';
		boolean gameover=false;
		while(!gameover) {
			System.out.println("welcome to tic tac toe game!");
			printBoard();
			System.out.println("player"+ currentplayer+", enter row and column (0, 1, 2): ");
			int row=sc.nextInt();
			int col=sc.nextInt();
			if(row<0 ||row >2 || col<0 ||col>2|| board[row][col]!=' ') {
				System.out.println("Invalid move. Try agin!");
				continue;
			}
			board[row][col]=currentplayer;
			printBoard();
			if(checkWinner(currentplayer)) {
				System.out.println("player "+currentplayer+" wins");
				gameover=true;
				
			}
			else if (isBoardFull()) {
                System.out.println("It's a draw!");
                gameover = true;
            } else {
                currentplayer = (currentplayer == 'X') ? 'O' : 'X';
            }
				
			}
		}
		public static boolean checkWinner(char player) {
			for(int i=0;i<3;i++) {
				if(board[i][0]==player && board[i][1]==player && board[i][2]==player || board[0][i]==player && board[1][i]==player && board[2][i]==player ) {
					return true;
				}
			}
			if(board[0][0]==player && board[1][1]==player && board[2][2]==player || board[0][2]==player && board[1][1]==player && board[2][0]==player ) {
				return true;
			}
			return false;
			
			
		}
		public static boolean isBoardFull() {
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                if (board[i][j] == ' ') {
	                    return false;
	                }
	            }
	        }
	        return true;
	    }
		public static void printBoard() {
			System.out.println("-------------");
			for(int i=0;i<3;i++) {
				System.out.print("| ");
				for(int j=0;j<3;j++) {
					System.out.print(board[i][j]+" | ");
				}
				System.out.println();
				System.out.println("-------------");
			}
		}
			
	
}

	
