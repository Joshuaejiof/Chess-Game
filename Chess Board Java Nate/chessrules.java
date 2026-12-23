public class chessrules {

    public boolean isValidMove(
        Chesspieces piece,
        int targetrow,
        int targetcolumn,
        Chesspieces bd=board[targetrow][targetcolumn]
        
    ) {
        switch (piece.getType()) {
            case ChessPieceType.PAWN:
                return isValidPawnMove(piece, targetrow, targetcolumn, board);
        
            case ChessPieceType.ROOK:
                return isValidRookMove(piece, targetrow, targetcolumn, board);

            case ChessPieceType.KNIGHT:
                return isValidKnightMove(piece, targetrow, targetcolumn, board);

            case ChessPieceType.BISHOP:
                return isValidBishopMove(piece, targetrow, targetcolumn, board);

            case ChessPieceType.QUEEN:
                return isValidQueenMove(piece, targetrow, targetcolumn, board);

            case ChessPieceType.KING:
                return isValidKingMove(piece, targetrow, targetcolumn, board);

        }
        return false;
    }

    private boolean isValidPawnMove(
        Chesspieces piece,
        int currRow
        int currCol
        int targetrow,
        int targetcolumn,
        Chesspieces[][] board
    ) {if (bd=null && targetrow=currRow+1
          && (targetcolumn = currCol-1 || targetcolumn = currCol+1))
          return true;
       else:
            currRow++;
                }
    else:
    return false;
        
    }
{      if (bd=null && targetrow=currRow+1
          && (targetcolumn = currCol-1 || targetcolumn = currCol+1))
          return false;
        else 
             targetrow--;
}
       return true;
}
    

    private boolean isValidRookMove(
        Chesspieces piece,
         int currRow,
        int currCol,
        int targetrow,
        int targetcolumn,
        Chesspieces[][] board
    ) { if ( bd== null )&&(currRow == targetrow)
           return true;
        else if (bd ==null) && ( currCol == targetcolumn)
            return bd
        else 
            return false;   
    }

    private boolean isValidKnightMove(
        Chesspieces piece,
        int targetrow,
        int targetcolumn,
        Chesspieces[][] board
    ) { if (bd == null) && ( targetrow == currRow+2 || targetrow ==currRow -2 ) {
        if (bd == null) (targetColumn == currCol+1 || targetcolumn -1 )
            return bd
        else
            return false;
    }

    private boolean isValidBishopMove(
        Chesspieces piece,
        int targetrow,
        int targetcolumn,
        Chesspieces[][] board
    ) {//Rules for movement will be put here!! Once i igure out what they are
        throw new UnsupportedOperationException("Bishop movement logic not implemented");
    }

    private boolean isValidQueenMove(
        Chesspieces piece,
        int targetrow,
        int targetcolumn,
        Chesspieces[][] board
    ) {//Rules for movement will be put here!! Once i igure out what they are
        throw new UnsupportedOperationException("Queen movement logic not implemented");
    }

    private boolean isValidKingMove(
        Chesspieces piece,
        int targetrow,
        int targetcolumn,
        Chesspieces[][] board
    ) {//Rules for movement will be put here!! Once i igure out what they are
        throw new UnsupportedOperationException("King movement logic not implemented");
    }
}
