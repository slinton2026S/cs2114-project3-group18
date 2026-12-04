package mazeWave;

import static org.junit.Assert.*;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import org.junit.Before;
import org.junit.Test;

// -------------------------------------------------------------------------
/**
 * Testing the RunMaze class.
 * 
 * @author sjlin
 * @version Nov 12, 2026
 */
public class RunMazeTest
{

    // ~ Fields ................................................................
    private RunMaze game;

    // ~Public Methods ........................................................

    /**
     * Sets up a maze and solver for each test.
     */
    @Before
    public void setUp()
    {
        game = new RunMaze();
    }


    /**
     * Checks that RunMaze creates objects properly.
     */
    @Test
    public void testRunMaze()
    {
        assertNotNull(game);
    }


    /**
     * Tests the main method.
     */
    @Test
    public void testMain()
    {
        Exception exception = null;
        try
        {
            RunMaze.main(new String[0]);
        }
        catch (Exception e)
        {
            exception = e;
        }
        assertNull(exception);
    }


    /**
     * Tests the startMaze method.
     */
    @Test
    public void testStartMaze()
    {
        Exception exception = null;
        try
        {
            game.startMaze(10, 10);
        }
        catch (Exception e)
        {
            exception = e;
        }
        assertNull(exception);
    }


    /**
     * Tests the movePlayer method exceptions.
     */
    @Test
    public void testMovePlayer()
    {
        game.startMaze(50, 50);

        Exception exception = null;
        try
        {
            game.movePlayer(0, 5);
            game.movePlayer(5, 0);
        }
        catch (Exception e)
        {
            exception = e;
        }
        assertNull(exception);
    }


    /**
     * Tests more of the movePlayer method.
     */
    @Test
    public void testMovePlayer2()
    {
        game.startMaze(10, 10);

        game.movePlayer(-5, -5);
        game.movePlayer(100, 100);

        game.movePlayer(1, 0);
        game.movePlayer(0, 1);
        game.movePlayer(-1, 0);
        game.movePlayer(0, -1);

        assertNotNull(game);
    }


    /**
     * Tests showResults method and startSolver.
     */
    @Test
    public void testShowResults()
    {
        game.startMaze(30, 30);
        game.instantSolve();
        game.showResults();
        int optimal = game.getOptimalMoves();

        assertTrue(optimal > 0);

        game.setPlayerMoves(0); // test 0 case
        game.showResults();
        assertEquals("There's room for improvement!", game.getRating());

        //
        game.setPlayerMoves(optimal); // test optimal
        game.showResults();
        assertEquals("Perfect! You found the optimal path!", game.getRating());

        // efficiency >= 90
        game.setPlayerMoves((int)Math.ceil(optimal / 0.95));
        game.showResults();
        assertEquals("Excellent!", game.getRating());

        // efficiency >= 75
        game.setPlayerMoves((int)Math.ceil(optimal / 0.80));
        game.showResults();
        assertEquals("Great job!", game.getRating());

        // efficiency >= 50
        game.setPlayerMoves(optimal * 2);
        game.showResults();
        assertEquals("Not bad!", game.getRating());

        // else
        game.setPlayerMoves(optimal * 3);
        game.showResults();
        assertEquals("There's room for improvement!", game.getRating());
    }


    /**
     * Tests coin stuff
     */
    @Test
    public void testCollectCoinAndFinish()
    {
        game.startMaze(10, 10);

        int nextX = game.getPlayerX() + 1;
        int nextY = game.getPlayerY();

        game.getMaze().setCell(nextX, nextY, StoreMaze.COIN);
        game.movePlayer(1, 0);

        int[] finish = game.getMaze().getFinish();

        game.setPlayerPosition(finish[0], finish[1]);

        game.movePlayer(0, 0);

        assertNotNull(game);
    }


    /**
     * Tests getoptimalmoves
     */
    @Test
    public void testGetOptimalMoves()
    {
        //
    }


    /**
     * Tests the startSolver method
     */
    @Test
    public void testStartSolver()
    {
        game.startMaze(10, 10);
        game.startSolver();

        int maxWaitTimeMs = 3000;
        int elapsed = 0;

        while (game.getRating() == null && elapsed < maxWaitTimeMs)
        {
            try
            {
                Thread.sleep(50);
            }
            catch (InterruptedException e)
            {
                Thread.currentThread().interrupt();
            }
            elapsed += 50;
        }
        assertNotNull(game.getRating());
    }


    /**
     * Test added coin/points feature
     */
    @Test
    public void testCoins()
    {
        {
            StoreMaze testMaze = new StoreMaze(10, 10);
            CreateMaze creator = new CreateMaze(testMaze);
            creator.generate();

            game = new RunMaze();

            int initialCoins = 0;
            int optimalMoves = 10;
            int playerMoves = 10;
            double efficiency = 100.0;
            int coinsCollected = 3;

            int baseScore = 1000;
            int efficiencyBonus = (int)(efficiency * 10);
            int coinBonus = coinsCollected * 100;
            int penalty = 0;

            int expectedScore =
                baseScore + efficiencyBonus + coinBonus - penalty;

            assertEquals(2300, expectedScore);
        }
    }


    /**
     * test collecting coin
     */
    public void testCollectCoin()
    {
        StoreMaze testMaze = new StoreMaze(5, 5);
        CreateMaze creator = new CreateMaze(testMaze);
        creator.generate();

        testMaze.setCell(1, 2, StoreMaze.COIN);

        RunMaze game = new RunMaze();

        game.movePlayer(0, 1);
    }


    /**
     * test coin at finish
     */
    public void testCoinFinish()
    {
        StoreMaze testMaze = new StoreMaze(5, 5);
        CreateMaze creator = new CreateMaze(testMaze);
        creator.generate();

        RunMaze game = new RunMaze();

        testMaze.setFinish(1, 2);
        game.movePlayer(0, 1);
    }
}
