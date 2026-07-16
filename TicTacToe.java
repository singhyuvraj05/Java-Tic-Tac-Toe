package Java.TicTacToeGame;
import java.util.Scanner;

public class TicTacToe {
    public static void main (String[] args) {

//creating our 3*3 board using 2d array for rows and columns.
        char[][] board= {
            {' ',' ',' '},
            {' ',' ',' '},
            {' ',' ',' '}
        };
        
//printing the board using method defined outside main method.
        printBoard(board);
        
        Scanner sc = new Scanner (System.in);
        
        //Starting the game with the player 'X'.
        char currentPlayer = 'X';
        while (true) { 
            makeMove(board, currentPlayer, sc);
            
            //check winner
            if(checkWinner(board, currentPlayer)){
                System.out.println("Player " + currentPlayer + " wins!");
                break;
            }

            //check draw
            else if(checkDraw(board)) {
                System.out.print("Well that's a draw, good game");
                break;
            }

            //If not switch player
            if (currentPlayer == 'X') {
                currentPlayer = 'O';
            }

            else {
                currentPlayer = 'X';
            }
        }
        sc.close();
    }
//Method to print the board
    static void printBoard(char[][] board) {
        for(int i=0; i<board.length; i++) {         //row
            for(int j=0; j<board[i].length; j++) {  //column
                System.out.print(board[i][j]);      //print cell

                if(j<board[i].length-1) {           //if not last column
                    System.out.print("|");       //print the column seperator after every cell 
                }
            }

            //We need a new line otherwise row seperator will get printed in the same line as column sepeartor.
            System.out.println();  
            if(i<board.length-1) {                       //if not last row
                System.out.print("-----------");      //print the row seperator after each row
            }
            System.out.println();
        }
    }

//Method to take take input, validate, and print the updated the board.
    static void makeMove(char[][] board, char currentPlayer, Scanner sc) {

        System.out.println("Player " + currentPlayer + "'s turn");

        while(true) {   //loops doesnt end until break it used
            
            System.out.print("Enter the row :");
            int row = sc.nextInt();

            System.out.print("Enter the column :");
            int column = sc.nextInt();

            //validation
            if(row<0 || row>=board.length || column<0 || column>=board[0].length) {
                System.out.println("Invalid coordinates entered, plaese try again ");
                printBoard(board);
                continue; // Stop this iteration and go back to the top of the loop. Ask input again.
            } 

            else if (board[row][column] != ' ') {
                System.out.println("Cell already occupied, please choose another cell ");
                printBoard(board);
                continue; // Stop this iteration and go back to the top of the loop. Ask input again.
            }

            else {
                board[row][column] = currentPlayer;
                printBoard(board);
                break; // Exit the loop user entered a valid move.
            }
        }
    }

//Method to check for winner if rows, columns, or diagonal matches for the player.
    static boolean checkWinner(char[][] board, char player) {  
        
        // checks every single row if there is any match
        for(int i=0; i<board.length; i++) {
            if(board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                return true;
            }
        }

        // checks every single column if there is any match
        for(int j=0; j<board[0].length; j++) {
            if(board[0][j] == player && board[1][j] == player && board[2][j] == player) {
                return true;
            }
        }

        //To check if there is any match diagonally (left to right)
        if(board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return true;
        }

        //To check if there is any match diagonally (right to left)
        else if(board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return true;
        }

        return false;
    }

//Method to check draw, if cell empty return false means not draw, otherwise return true
    static boolean checkDraw (char[][] board) {
        for(int i=0; i<board.length; i++) {
            for(int j=0; j<board[0].length; j++) {
                if(board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}    

//end of the code.