package mazeWave;

import java.awt.event.ActionEvent;
import java.lang.reflect.InvocationTargetException;
import javax.swing.Action;
import org.junit.Before;
import org.junit.Test;

// -------------------------------------------------------------------------
/**
 * Tests the DisplayMaze test.
 * 
 * @author sjlin
 * @version Nov 12, 2026
 */
public class DisplayMazeTest
    extends student.TestCase
{

    private StoreMaze storeMaze;
    private DisplayMaze displayMaze;

    /**
     * Sets up StoreMaze and DisplayMaze before each test.
     */
    @Before
    public void setUp()
    {
        storeMaze = new StoreMaze(5, 5);
        displayMaze = new DisplayMaze(storeMaze);
    }


    /**
     * Tests the DisplayMaze is created correctly.
     */
    @Test
    public void testDisplayMaze()
    {
        assertNotNull(storeMaze);
        assertNotNull(displayMaze);

        StoreMaze testMaze = new StoreMaze(10, 10);
        DisplayMaze display = new DisplayMaze(testMaze);

        assertNotNull(display);
        assertNotNull(display.mazePanel);
    }


    /**
     * Tests the setGenerateAction and setMoveAction methods.
     */
    @Test
    public void testSetActions()
    {
        Exception exception = null;
        try
        {
            displayMaze.setGenerateAction((w, h) -> {
            });
            displayMaze.setMoveAction((dx, dy) -> {
            });
        }
        catch (Exception e)
        {
            exception = e;
        }
        assertNull(exception);
    }


    /**
     * Tests the setPlayerPosition method.
     */
    @Test
    public void testSetPlayerPosition()
    {
        Exception exception = null;
        try
        {
            displayMaze.setPlayerPosition(1, 2);
        }
        catch (Exception e)
        {
            exception = e;
        }
        assertNull(exception);
    }


    /**
     * Tests the showInputScreen method
     */
    @Test
    public void testShowInputScreen()
    {
        Exception exception = null;
        try
        {
            displayMaze.showInputScreen();
        }
        catch (Exception e)
        {
            exception = e;
        }
        assertNull(exception);
    }


    /**
     * Tests invalid input and out of bounds
     */
    @Test
    public void testInvalidValidationInput()
    {
        DisplayMaze display = new DisplayMaze(new StoreMaze(10, 10));

        try
        {
            javax.swing.SwingUtilities.invokeAndWait(() -> {
                display.showInputScreen();
            });
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

        try
        {
            javax.swing.SwingUtilities.invokeAndWait(() -> {
                display.widthField.setText("abc");
                display.heightField.setText("xyz");
                display.generateButton.doClick();

                display.widthField.setText("2");
                display.heightField.setText("200");
                display.generateButton.doClick();
            });
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }


    /**
     * Tests maze generation input
     */
    @Test
    public void testValidGenerationInput()
    {
        DisplayMaze display = new DisplayMaze(new StoreMaze(10, 10));

        try
        {
            javax.swing.SwingUtilities.invokeAndWait(() -> {
                display.showInputScreen();
            });

            javax.swing.SwingUtilities.invokeAndWait(() -> {
                display.setGenerateAction((w, h) -> {
                    assertNotNull(w);
                    assertNotNull(h);
                });
            });

            javax.swing.SwingUtilities.invokeAndWait(() -> {
                display.widthField.setText("15");
                display.heightField.setText("15");
                display.generateButton.doClick();
            });
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }


    /**
     * Tests the showMazeScreen method.
     */
    @Test
    public void testShowMazeScreen()
    {
        Exception exception = null;
        try
        {
            displayMaze.showMazeScreen();
        }
        catch (Exception e)
        {
            exception = e;
        }
        assertNull(exception);
    }


    /**
     * Tests the showPlayAgainButton method.
     */
    @Test
    public void testShowPlayAgainButton()
    {
        Exception exception = null;
        try
        {
            displayMaze.showPlayAgainButton();
        }
        catch (Exception e)
        {
            exception = e;
        }
        assertNull(exception);
    }


    /**
     * Tests the setMaze method.
     */
    @Test
    public void testSetMaze()
    {
        Exception exception = null;
        try
        {
            StoreMaze newMaze = new StoreMaze(8, 8);
            displayMaze.setMaze(newMaze);
        }
        catch (Exception e)
        {
            exception = e;
        }
        assertNull(exception);
    }


    /**
     * Tests the printMaze method.
     */
    @Test
    public void testPrintMaze()
    {
        Exception exception = null;
        try
        {
            displayMaze.printMaze();
        }
        catch (Exception e)
        {
            exception = e;
        }
        assertNull(exception);
    }


    /**
     * Tests the printsText method.
     */
    @Test
    public void testPrintsText()
    {
        Exception exception = null;
        try
        {
            displayMaze.printsText("Testing status text");
        }
        catch (Exception e)
        {
            exception = e;
        }
        assertNull(exception);
    }


    /**
     * Tests the clearConsole method.
     */
    @Test
    public void testClearConsole()
    {
        Exception exception = null;
        try
        {
            displayMaze.clearConsole();
        }
        catch (Exception e)
        {
            exception = e;
        }
        assertNull(exception);
    }


    /**
     * Tests MazePanel itself.
     */
    @Test
    public void testMazePanel()
    {
        displayMaze.setMoveAction((dx, dy) -> { //
        });

        displayMaze.setGenerateAction((w, h) -> { //
        });

        displayMaze.showInputScreen();

        // maze with all types
        int[][] grid = storeMaze.getGrid();
        if (grid.length > 2 && grid[0].length > 2)
        {
            grid[0][0] = StoreMaze.WALL;
            grid[0][1] = StoreMaze.PATH;
            grid[0][2] = StoreMaze.START;
            grid[1][0] = StoreMaze.FINISH;
            grid[1][1] = StoreMaze.VISITED;
            grid[1][2] = StoreMaze.SOLUTION;
        }

        // play position
        displayMaze.setPlayerPosition(1, 1);

        // Test key binds
        String[] keys = { "UP", "DOWN", "LEFT", "RIGHT", "W", "S", "A", "D" };
        for (String key : keys)
        {
            Action action = displayMaze.mazePanel.getActionMap().get(key);
            if (action != null)
            {
                action.actionPerformed(
                    new ActionEvent(
                        displayMaze.mazePanel,
                        ActionEvent.ACTION_PERFORMED,
                        key));
            }
        }

        // test paint
        java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(
            400,
            400,
            java.awt.image.BufferedImage.TYPE_INT_ARGB);
        displayMaze.mazePanel.paintComponent(img.createGraphics());

        // test the screen and buttons
        displayMaze.showInputScreen();
        displayMaze.showMazeScreen();
        displayMaze.showPlayAgainButton();

        displayMaze.printsText("test");
        displayMaze.setMaze(new StoreMaze(20, 20));
        displayMaze.clearConsole();

        assertNotNull(displayMaze.mazePanel);

        // player and defaults
        StoreMaze testMaze = new StoreMaze(20, 20);
        testMaze.getGrid()[0][0] = StoreMaze.PLAYER;
        displayMaze.setMaze(testMaze);
        displayMaze.mazePanel.paintComponent(img.createGraphics());

        // big grid
        StoreMaze hugeMaze = new StoreMaze(150, 150);
        displayMaze.setMaze(hugeMaze);
        displayMaze.mazePanel.paintComponent(img.createGraphics());

        // big grid and defaults
        StoreMaze testMaze2 = new StoreMaze(5, 5);
        displayMaze.setMaze(testMaze2);
        displayMaze.setPlayerPosition(0, 0);
        displayMaze.mazePanel.setSize(400, 400);

        java.awt.image.BufferedImage img2 = new java.awt.image.BufferedImage(
            400,
            400,
            java.awt.image.BufferedImage.TYPE_INT_ARGB);
        displayMaze.mazePanel.paintComponent(img2.createGraphics());

        // just default case
        StoreMaze testMaze3 = new StoreMaze(5, 5);
        testMaze3.getGrid()[0][0] = 99;
        displayMaze.setMaze(testMaze3);

        displayMaze.mazePanel.setSize(400, 400);

        java.awt.image.BufferedImage img3 = new java.awt.image.BufferedImage(
            400,
            400,
            java.awt.image.BufferedImage.TYPE_INT_ARGB);

        // player = false
        displayMaze.mazePanel.paintComponent(img3.createGraphics());

        // player = true
        displayMaze.setPlayerPosition(0, 0);
        displayMaze.mazePanel.paintComponent(img3.createGraphics());

        // test coin display
        StoreMaze coinMaze = new StoreMaze(5, 5);
        coinMaze.setCell(2, 2, StoreMaze.COIN);

        DisplayMaze coinDisplay = new DisplayMaze(coinMaze);

        java.awt.image.BufferedImage coinImg = new java.awt.image.BufferedImage(
            400,
            400,
            java.awt.image.BufferedImage.TYPE_INT_ARGB);

        coinDisplay.mazePanel.paintComponent(coinImg.createGraphics());

        assertNotNull(coinDisplay.mazePanel);
    }


    /**
     * more test for showInputScreen
     */
    @Test
    public void testShowInputScreen2()
    {
        // ..
    }


    /**
     * more tests for initializing displayMaze
     */
    @Test
    public void testDisplayMaze2()
    {
        // ..
    }
}
