# cs2114-project3-group18
A maze solver that creates a maze and solves it efficiently.

## Compiling and Running the Program
### Program
1. Open the project in eclipse
2. Right-click on the mazeWave project
3. Select Run As > Java Application
### Testing
1. Right-click on the mazeWave project
2. Select Run As > JUnit Test

## Attribution
CreateMaze: Oliver -
Sophie - Updates createMaze for the points system and adding coins to the maze.

CreateMazeTest: Oliver - Add tests for CreateMaze.

DisplayMaze: Sophie - I wrote all the methods and reviewed what I wrote after going back and running my code along with asking GenAI for ways of improvement. I also used GenAI to learn more interesting symbols I could make the console display beyond standard keys. I added the coins to the display along with displaying the total points and coins collected.

DisplayMazeTest: Sophie - I wrote all the tests in the DisplayMazeTest class. I also went back and added tests for possible exceptions. I added more tests for the display with the JFrame to increase coverage.

Queue: Oliver - I added the queue class, which has all methods needed for the Solver class, which is its main use.

QueueTest: Oliver - Add most of the tests for Queue.
Sophie - I wrote the tests for the queue's order.

RunMaze: Sophie - I wrote all the methods and fields for RunMaze. I figured out how to clear and update the console after each move which is something we previously didn't know how to do. I added in how the console will display things like the statistics for time and steps, and a game title at the top of the display. I also added some getter/setter methods to make testing easier. I added the coin and point system to the main run maze program.

RunMazeTest: Sophie - I wrote all the test methods in RunMazeTest. I used GenAI to help me figure out how to test a scanner with user input, since I wasn't sure how to effectively cover those tests completely. I updated the tests to cover the new methods after implementing the Jframe. Added test for output messages and the new efficiency field. Added previously missed tests for solver and results. I added tests for the points and coin system.

Solver: Oliver - I wrote the solver class using the BFS algorithm. This uses a queue to track unvisited tiles, and also marks tiles that it has explored as "visited". This allows the solver to spread out in all directions at the same time throughout the maze until it eventually finds the finish line

SolverTest: Oliver - Add tests for solver.

StoreMaze: Oliver - Create the class to store the maze values, with the basic tile types.
Sophie - I added fields to store values for the coins and points sytem.

StoreMazeTest: Oliver - Add tests for the StoreMaze class.

## GenAI note
GenAI was used to assist with things we didn't know like how to test certain methods, improving method design, and discovering a better way to display our idea for the maze in the console. We also used AI to brainstorm some ideas like for example adding coins to the maze to create a different type of reward system. We also used GenAI to help with some of the testing since it got confusing and we were struggling to increase the testing coverage.
