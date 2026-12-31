import java.util.HashSet;
import java.util.Set;

public class ValidSudoku {

    // BRUTE FORCE: For every filled cell, scan its full row, column,
    // and 3x3 box for another copy of the same digit.
    // Time: O(9^4) in this fixed-size implementation | Space: O(1).
    public static boolean bruteForce(char[][] board) {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                char current = board[row][col];
                if (current == '.') continue;

                // Check the rest of the current row.
                for (int c = 0; c < 9; c++) {
                    if (c != col && board[row][c] == current) return false;
                }

                // Check the rest of the current column.
                for (int r = 0; r < 9; r++) {
                    if (r != row && board[r][col] == current) return false;
                }

                // Check the 3x3 box containing this cell.
                int boxStartRow = (row / 3) * 3;
                int boxStartCol = (col / 3) * 3;

                for (int r = boxStartRow; r < boxStartRow + 3; r++) {
                    for (int c = boxStartCol; c < boxStartCol + 3; c++) {
                        if ((r != row || c != col) && board[r][c] == current) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    // OPTIMAL: Track digits already seen in each row, column, and box.
    // A repeated key means a duplicate constraint has been violated.
    // Time: O(81) = O(1) for a fixed 9x9 board | Space: O(1) for this board size.
    public static boolean optimal(char[][] board) {
        Set<String> seen = new HashSet<>();

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                char value = board[row][col];
                if (value == '.') continue;

                String rowKey = value + " in row " + row;
                String colKey = value + " in col " + col;
                String boxKey = value + " in box " + (row / 3) + "-" + (col / 3);

                if (!seen.add(rowKey) || !seen.add(colKey) || !seen.add(boxKey)) {
                    return false;
                }
            }
        }
        return true;
    }
}
