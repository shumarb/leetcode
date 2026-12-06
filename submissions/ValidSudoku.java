// Question: https://leetcode.com/problems/valid-sudoku/description/

class ValidSudoku {
    private boolean isTest;
    private char[][] board;
    private int[][] countNumberInColumn;
    private int[][] countNumberInRow;

    public boolean isValidSudoku(char[][] board) {
        countNumberInColumn = new int[9][9];
        countNumberInRow = new int[9][9];
        int countEmptyCells = 0;
        int n = board.length;
        isTest = false;
        this.board = board;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 9; j++) {
                char c = board[i][j];

                if (c == '.') {
                    countEmptyCells++;
                    continue;
                }

                int index = c - '1';

                // 1. Invalid sudoku if either a column or row as duplicate value.
                if (++countNumberInColumn[j][index] > 1 || ++countNumberInRow[i][index] > 1) {
                    return false;
                }
            }
        }
        if (isTest) {
            System.out.println("board:");
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print(board[i][j] + " ");
                }
                System.out.println();
            }
            print("\ncountEmptyCells: " + countEmptyCells + "\n\ncountNumberInColumn: ", countNumberInColumn);
            print("countNumberInRow: ", countNumberInRow);
        }

        // 2. Empty board guarantees >= 1 valid solution.
        if (countEmptyCells == n * n) {
            return true;
        }

        for (int i = 0; i < n; i += 3) {
            for (int j = 0; j < n; j += 3) {
                if (isTest) {
                    System.out.println("top-left cell: [" + i + ", " + j + "]");
                }

                if (!isValid(i, j)) {
                    return false;
                }
            }
        }

        return true;
    }

    private void print(String s, int[][] grid) {
        System.out.println(s);
        for (int i = 0; i < grid.length; i++) {
            int[] row = grid[i];
            System.out.println(" * " + (i + 1) + ": " + Arrays.toString(row));
        }
        System.out.println();
    }

    private boolean isValid(int row, int column) {
        int[] countNumbersInSubBox = new int[9];

        for (int i = row; i < row + 3; i++) {
            for (int j = column; j < column + 3; j++) {
                char digit = board[i][j];

                if (digit == '.') {
                    continue;
                }

                // 3. Invalid sudoku if a subbox has 1 repetition of a number.
                if (++countNumbersInSubBox[digit - '1'] > 1) {
                    if (isTest) {
                        System.out.println(" * duplicate " + digit + " in subbox");
                    }

                    return false;
                }
            }
        }

        return true;
    }
}
