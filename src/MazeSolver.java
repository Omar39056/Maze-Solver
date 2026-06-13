

public class MazeSolver {
    private boolean[][] visited;
    private int stepsCount = 0;

    public boolean solve(Maze maze) {
        int rows = maze.getRows();
        int cols = maze.getCols();
        this.visited = new boolean[rows][cols];
        this.stepsCount = 0;


        boolean pathExists = dfs(maze, maze.getStartRow(), maze.getStartCol());

        if (!pathExists) {
            System.out.println("Error: No valid path exists between Start and Exit.");
        }
        return pathExists;
    }

    private boolean dfs(Maze maze, int r, int c) {
        if (r < 0 || r >= maze.getRows() || c < 0 || c >= maze.getCols()) return false;
        if (maze.getGrid()[r][c] == '1' || visited[r][c]) return false;
        if (maze.getGrid()[r][c] == 'E') {
            return true;
        }
        visited[r][c] = true;
        if (dfs(maze, r, c + 1)) {
            markPath(maze, r, c);
            return true;
        }
        if (dfs(maze, r + 1, c)) {
            markPath(maze, r, c);
            return true;
        }
        if (dfs(maze, r, c - 1)) {
            markPath(maze, r, c);
            return true;
        }
        if (dfs(maze, r - 1, c)) {
            markPath(maze, r, c);
            return true;
        }
        return false;
    }

    private void markPath(Maze maze, int r, int c) {
        if (maze.getGrid()[r][c] != 'S') {
            maze.setCell(r, c, '*');
        }
        stepsCount++;
    }

    public int getStepsCount() {
        return stepsCount + 1;
    }
}