import javax.swing.*;

public class Game {
    private String currPlayer;
    private Board board;
    private int moveCount;

    public Game(TTTTile[][] tiles) {
        currPlayer = "X";
        moveCount = 0;
        board = new Board(tiles);

    }

    public String getCurrPlayer() {
        return currPlayer;
    }

    private boolean isWin(String player)
    {
        if(isColWin(player) || isRowWin(player) || isDiagnalWin(player))
        {
            return true;
        }

        return false;
    }
    private boolean isColWin(String player)
    {
        // checks for a col win for specified player
        for(int col=0; col < 3; col++)
        {
            if(board.getTile(0,col).getState().equals(player) &&
                    board.getTile(1,col).getState().equals(player) &&
                    board.getTile(2,col).getState().equals(player))
            {
                return true;
            }
        }
        return false; // no col win
    }
    private boolean isRowWin(String player)
    {
        // checks for a row win for the specified player
        for(int row=0; row < 3; row++)
        {
            if(board.getTile(row,0).getState().equals(player) &&
                    board.getTile(row,1).getState().equals(player) &&
                    board.getTile(row,2).getState().equals(player))
            {
                return true;
            }
        }
        return false; // no row win
    }
    private boolean isDiagnalWin(String player)
    {
        // checks for a diagonal win for the specified player

        if(board.getTile(0,0).getState().equals(player) &&
                board.getTile(1,1).getState().equals(player) &&
                board.getTile(2,2).getState().equals(player) )
        {
            return true;
        }
        if(board.getTile(0,2).getState().equals(player) &&
                board.getTile(1,1).getState().equals(player) &&
                board.getTile(2,0).getState().equals(player) )
        {
            return true;
        }
        return false;
    }

    private boolean isTie()
    {
        boolean xFlag = false;
        boolean oFlag = false;
        // Check all 8 win vectors for an X and O so
        // no win is possible
        // Check for row ties
        for(int row=0; row < 3; row++)
        {
            if(board.getTile(row,0).getState().equals("X") ||
                    board.getTile(row,1).getState().equals("X") ||
                    board.getTile(row,2).getState().equals("X"))
            {
                xFlag = true; // there is an X in this row
            }
            if(board.getTile(row,0).getState().equals("O") ||
                    board.getTile(row,1).getState().equals("O") ||
                    board.getTile(row,2).getState().equals("O"))
            {
                oFlag = true; // there is an O in this row
            }

            if(! (xFlag && oFlag) )
            {
                return false; // No tie can still have a row win
            }

            xFlag = oFlag = false;

        }
        // Now scan the columns
        for(int col=0; col < 3; col++)
        {
            if(board.getTile(0,col).getState().equals("X") ||
                    board.getTile(1,col).getState().equals("X") ||
                    board.getTile(2,col).getState().equals("X"))
            {
                xFlag = true; // there is an X in this col
            }
            if(board.getTile(0,col).getState().equals("O") ||
                    board.getTile(1,col).getState().equals("O") ||
                    board.getTile(2,col).getState().equals("O"))
            {
                oFlag = true; // there is an O in this col
            }

            if(! (xFlag && oFlag) )
            {
                return false; // No tie can still have a col win
            }
        }
        // Now check for the diagonals
        xFlag = oFlag = false;

        if(board.getTile(0,0).getState().equals("X") ||
                board.getTile(1,1).getState().equals("X") ||
                board.getTile(2,2).getState().equals("X") )
        {
            xFlag = true;
        }
        if(board.getTile(0,0).getState().equals("O") ||
                board.getTile(1,1).getState().equals("O") ||
                board.getTile(2,2).getState().equals("O") )
        {
            oFlag = true;
        }
        if(! (xFlag && oFlag) )
        {
            return false; // No tie can still have a diag win
        }
        xFlag = oFlag = false;

        if(board.getTile(0,2).getState().equals("X") ||
                board.getTile(1,1).getState().equals("X") ||
                board.getTile(2,0).getState().equals("X") )
        {
            xFlag =  true;
        }
        if(board.getTile(0,2).getState().equals("O") ||
                board.getTile(1,1).getState().equals("O") ||
                board.getTile(2,2).getState().equals("O") )
        {
            oFlag =  true;
        }
        if(! (xFlag && oFlag) )
        {
            return false; // No tie can still have a diag win
        }

        // Checked every vector so I know I have a tie
        return true;
    }

    public void switchPlayer()
    {
        if (currPlayer.equals("X")) {
            currPlayer = "O";
        } else {
            currPlayer = "X";
        }
    }

    public void handleMove(int row, int col, String player) {
        if (!board.isTileEmpty(row, col)) {
            JOptionPane.showMessageDialog(null, "Illegal Move! That spot is already taken.");
        }
        board.updateTile(row,col,player);
        moveCount++;

        if (moveCount >= 5) {
            if (isWin(currPlayer)) {
                JOptionPane.showMessageDialog(null, "Player: " + currPlayer + " Wins!");
                int response = JOptionPane.showConfirmDialog(null, "Would you like to play again?");
                if (response == JOptionPane.YES_OPTION) {
                    resetGame();
                } else {
                    System.exit(0);
                }
            }
        }

        if (moveCount >= 7) {
            if (isTie()) {
                JOptionPane.showMessageDialog(null, "Tie!");
                int response = JOptionPane.showConfirmDialog(null, "Would you like to play again?");
                if (response == JOptionPane.YES_OPTION) {
                    resetGame();
                } else {
                    System.exit(0);
                }
            }
        }

        switchPlayer();
    }

    public void resetGame() {
        board.clearBoard();
        moveCount = 0;
        currPlayer = "X";
    }
}
