
package mazeWave;

import javax.swing.SwingUtilities;
import javax.swing.Timer;

/**
 * Main class that runs Maze Wave.
 *
 * @author sjlin
 * @version Nov 19, 2026
 */
public class RunMaze
{

    private StoreMaze maze;
    private StoreMaze solverMaze;

    private CreateMaze create;
    private Solver solve;
    private DisplayMaze display;

    private int playerX;
    private int playerY;
    private int playerMoves;

    private boolean playerFinished;
    private String rating;
    private int score = 0;

    private int coinsCollected = 0;
    private int totalCoinsInMaze = 0;

    public RunMaze()
    {

        display = new DisplayMaze(maze);

        display.setGenerateAction(this::startMaze);
        display.setMoveAction(this::movePlayer);

        display.showInputScreen();
    }


    public static void main(String[] args)
    {

        SwingUtilities.invokeLater(() -> {
            new RunMaze();
        });
    }


    /**
     * Generates a new maze and starts the player phase.
     */
    public void startMaze(int width, int height)
    {

        maze = new StoreMaze(width, height);

        create = new CreateMaze(maze);

        display.setMaze(maze);

        display.printsText("Generating maze...");

        create.generate();

        // Initialize player at the entrance.
        int[] start = maze.getStart();

        playerX = start[0];
        playerY = start[1];

        coinsCollected = 0;
        setPlayerMoves(0);
        playerFinished = false;

        display.setPlayerPosition(playerX, playerY);
        display.showMazeScreen();

        display.printsText("Your turn! Use WASD or arrow keys. Moves: 0");
    }


    /**
     * Attempts to move the player.
     *
     * @param dx
     *            horizontal movement
     * @param dy
     *            vertical movement
     */
    public void movePlayer(int dx, int dy)
    {

        if (playerFinished || maze == null)
        {
            return;
        }

        int nextX = playerX + dx;
        int nextY = playerY + dy;

        // Check boundaries.
        if (!maze.inBounds(nextX, nextY))
        {
            return;
        }

        // Prevent walking through walls.
        if (maze.getCell(nextX, nextY) == StoreMaze.WALL)
        {
            return;
        }

        // Update player position.
        playerX = nextX;
        playerY = nextY;
        setPlayerMoves(getPlayerMoves() + 1);
        int currentMoves = getPlayerMoves();

        String message = "Your turn! Moves: " + currentMoves;

        // check for coin
        if (maze.getCell(nextX, nextY) == StoreMaze.COIN)
        {
            coinsCollected++;
            maze.setCell(nextX, nextY, StoreMaze.PATH);
            message = "You got a coin! Total coins: " + coinsCollected;
        }
        display.setPlayerPosition(playerX, playerY);
        display.printsText(message);

        // Check whether the player reached the finish.
        int[] finish = maze.getFinish();

        if (playerX == finish[0] && playerY == finish[1])
        {

            playerFinished = true;

            display.printsText(
                "Maze completed! Your moves: " + getPlayerMoves()
                    + " | Now watching BFS...");

            startSolver();
        }
    }


    /**
     * Starts the BFS solver on a separate copy of the maze.
     */
    public void startSolver()
    {

        // Preserve the original maze and create a clean copy.
        solverMaze = maze.copy();

        display.setPlayerPosition(-1, -1);
        display.setMaze(solverMaze);

        solve = new Solver(solverMaze);

        Timer timer = new Timer(8, e -> {

            boolean continuing = solve.move();

            display.printMaze();

            if (!continuing)
            {

                ((Timer)e.getSource()).stop();

                if (solve.solved())
                {
                    showResults();
                }
            }
        });

        timer.start();
    }


    /**
     * Compares the player's result with the optimal BFS result.
     */
    public void showResults()
    {

        int optimalMoves = solve.getMoveCount();
        int playerMoves = getPlayerMoves();

        double efficiency = getPlayerMoves() == 0
            ? 0.0
            : (double)optimalMoves / getPlayerMoves() * 100.0;

        int extraMoves = getPlayerMoves() - optimalMoves;

        int startScore = 1000;
        int efficiencyBonus = (int)(efficiency * 10);
        int coinBonus = coinsCollected * 100;
        int penalty = extraMoves * 15;
        score =
            Math.max(100, startScore + efficiencyBonus + coinBonus - penalty);
        if (extraMoves == 0)
        {
            rating = "Perfect! You found the optimal path!";
        }
        else if (efficiency >= 90)
        {
            rating = "Excellent!";
        }
        else if (efficiency >= 75)
        {
            rating = "Great job!";
        }
        else if (efficiency >= 50)
        {
            rating = "Not bad!";
        }
        else
        {
            rating = "There's room for improvement!";
        }

        display.printsText(
            String.format(
                "Score: %d | Coins: %d | Player: %d | Optimal: %d | Extra: %d | Efficiency: %.1f%% — %s",
                score,
                coinsCollected,
                playerMoves,
                optimalMoves,
                extraMoves,
                efficiency,
                rating));
        display.showPlayAgainButton();
    }


    /**
     * playermoves getter for testing
     * 
     * @return player moves
     */
    public int getPlayerMoves()
    {
        return playerMoves;
    }


    /**
     * player moves setter for testing
     * 
     * @param playerMoves
     *            moves player took
     */
    public void setPlayerMoves(int playerMoves)
    {
        this.playerMoves = playerMoves;
    }


    /**
     * getter method for rating for testing.
     * 
     * @return rating string
     */
    public String getRating()
    {
        return rating;
    }


    /**
     * Gets the optimal moves from solver for testing
     * 
     * @return optimal moves
     */
    public int getOptimalMoves()
    {
        return solve != null ? solve.getMoveCount() : 0;
    }


    /**
     * another stupid method for testing.. no timer
     */
    public void instantSolve()
    {
        solverMaze = maze.copy();
        solve = new Solver(solverMaze);
        while (solve.move())
        {
            //
        }
    }
    
    public StoreMaze getMaze() {
        return maze;
    }

    public int getPlayerX() {
        return playerX;
    }

    public int getPlayerY() {
        return playerY;
    }

    public void setPlayerPosition(int x, int y) {
        this.playerX = x;
        this.playerY = y;
    }

}
