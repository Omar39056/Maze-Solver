
public class Maze {
    private final char[][] grid;
    private final int rows;
    private final int cols;
    private int startRow = -1, startCol = -1;
    private int exitRow = -1, exitCol = -1;

    public Maze(char[][] grid) {
        this.grid = grid;
        this.rows = grid.length;
        this.cols = grid[0].length;
        validateAndFindPoints();
    }


    private void validateAndFindPoints() {
        int startCount = 0;
        int exitCount = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 'S') {
                    startCount++;
                    startRow = r;
                    startCol = c;
                } else if (grid[r][c] == 'E') {
                    exitCount++;
                    exitRow = r;
                    exitCol = c;
                }
            }
        }

        if (startCount != 1 || exitCount != 1) {
            throw new IllegalArgumentException("Error: The maze must have exactly one Start (S) and one Exit (E).");
        }
    }

    public void printMaze() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                System.out.print(grid[r][c] + " ");
            }
            System.out.println();
        }
    }


    public char[][] getGrid() { return grid; }
    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public int getStartRow() { return startRow; }
    public int getStartCol() { return startCol; }
    public int getExitRow() { return exitRow; }
    public int getExitCol() { return exitCol; }

    public void setCell(int r, int c, char val) {
        grid[r][c] = val;
    }
}