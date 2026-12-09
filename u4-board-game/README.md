# U4: Board game

A two-player board game called Omvälvning, written in Java with a Swing window. Players place pieces on a grid and flip the opponent's pieces by surrounding them, and hidden mystery squares change the game when they are captured. It was a group assignment and the last one in the course.

## What the assignment required

Two players take turns on a board of at least 8 by 8 squares. A new piece flips all the opponent's pieces it encloses in a straight line in any of the eight directions, and after a player's first move every piece has to be placed next to another one. Whose turn it is must always be visible. At least five mystery squares are placed at random, never next to each other or in a corner. Their type is hidden, and each one triggers once, the first time it is enclosed. The assignment described six kinds of mystery, and at least three had to work. The game ends when the board is full or all mysteries have been used, the winner is announced, and a new game can be started from the window. A top ten highscore list with name and score is saved to a text file, read when the program starts and rewritten when it changes.

The code had to follow MVC strictly, so the view and the model never import each other, and keep all fields private. The board had to be an array of objects, and the pieces or squares had to use an interface or an abstract class. Every class and method needed Javadoc with an author. For the higher grade, a game could be saved and resumed, all six mysteries had to work, and a computer player was to be described in the report. The hand-in also included class, sequence and activity diagrams and a written report, which are not part of this repository.

## What was built

A 10 by 10 board of buttons where the players take turns, with flipping in all eight directions and the current player shown in the window. Five mystery squares are placed at random away from the corners and from each other. Three kinds of mystery were made. TimeJump gives the player another turn, Narcissus makes the player skip the next turn, and AbyssalRoar clears all squares around it. A player's score is the number of their pieces on the board. When the game ends, the winner enters a name, and the highscore list is sorted, saved to `highscore.txt` and shown. A reset button starts a new game on a new board. The higher-grade parts were not done.

## How it works

The code is in `src`. `Controller/GameController` holds the board as a two-dimensional array of `Tile` objects and runs the rules. The mysteries implement the `MysteryTile` interface, and each one's `activateMystery` returns whether the turn should pass to the other player, so the controller can trigger any of them the same way. `Model/Highscore` reads and writes the highscore file, and `View/GameView` draws the board as a grid of buttons and passes clicks to the controller.

## Language and tools

Java with Swing and file reading and writing. The code uses `List.getFirst()`, which needs Java 21 or later.
