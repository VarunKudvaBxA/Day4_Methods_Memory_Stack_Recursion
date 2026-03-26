public class RatMaze {
    static boolean solveMaze(int[][] maze, int x, int y, int[][] sol) {
        int m = maze.length;
        int n=maze[0].length;
        if (x == m- 1 && y == n - 1 && maze[x][y] == 0) {
            sol[x][y] = 1;
            return true;
        }
        if (isSafe(maze, x, y) && sol[x][y] == 0) {
            sol[x][y] = 1;
            if (solveMaze(maze, x, y + 1, sol)) return true;
            if (solveMaze(maze, x + 1, y, sol)) return true;
            if (solveMaze(maze, x, y - 1, sol)) return true;
            if (solveMaze(maze, x - 1, y, sol)) return true;
            sol[x][y] = 0;
        }
        return false;
    }
    static boolean isSafe(int[][] maze, int x, int y) {
        int m= maze.length;
        int n=maze[0].length;
        return (x >= 0 && y >= 0 && x < m && y < n && maze[x][y] == 0);
    }
    static void printSolution(int[][] sol) {
        System.out.println("Solution Path:");
        for (int i = 0; i < sol.length; i++) {
            for (int j = 0; j < sol[0].length; j++) {
                System.out.print(sol[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int[][] maze = {
                {0, 1, 0, 1,0},
                {0, 1, 0, 1,1},
                {0, 0, 0, 1,0},
                {1, 1, 0, 0,0}
        };
        int m= maze.length;
        int n=maze[0].length;
        int[][] solution = new int[m][n];
        if (solveMaze(maze, 0, 0, solution)) {
            printSolution(solution);
        } else {
            System.out.println("No solution exists");
        }
    }
}