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
        //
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

}
