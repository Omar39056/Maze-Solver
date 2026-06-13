
public class Main {
    public static void main(String[] args) {

        char[][] grid = {
                {'S', '0', '1', '0', '0'},
                {'0', '0', '1', '0', '1'},
                {'1', '0', '0', '0', '1'},
                {'1', '1', '1', '0', '0'},
                {'0', '0', '0', '0', 'E'}
        };

        try {
            Maze maze = new Maze(grid);
            System.out.println("--- Original Maze ---");
            maze.printMaze();
            System.out.println("---------------------");


            MazeSolver solver = new MazeSolver();
            boolean success = solver.solve(maze);


            if (success) {
                System.out.println("--- Solved Maze ---");
                maze.printMaze();
                System.out.println("Path found in " + solver.getStepsCount() + " steps.");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}