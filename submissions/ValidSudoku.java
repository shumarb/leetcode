// Question: https://leetcode.com/problems/valid-sudoku/description/

class ValidSudoku {
    private int n;

    public boolean isValidSudoku(char[][] board) {
        n = board.length;
        int[][] countDigitsInColumn = new int[n][n];
        int[][] countDigitsInRow = new int[n][n];

        for (int i = 0; i < n; i += 3) {
            for (int j = 0; j < n; j += 3) {
                if (!isValid(board, i, j, countDigitsInColumn, countDigitsInRow)) {
                    return false;
                }
            }
        }

        return true;
    }

    private boolean isValid(char[][] board, int row, int column, int[][] countDigitsInColumn, int[][] countDigitsInRow) {
        int[] countDigitsInSubBox = new int[n];

        for (int i = row; i < row + 3; i++) {
            for (int j = column; j < column + 3; j++) {
                int digit = board[i][j];

                if (digit != '.' &&
                        (++countDigitsInSubBox[digit - '1'] > 1
                                || ++countDigitsInColumn[j][digit - '1'] > 1
                                || ++countDigitsInRow[i][digit - '1'] > 1)) {
                    return false;
                }
            }
        }

        return true;
    }
}
