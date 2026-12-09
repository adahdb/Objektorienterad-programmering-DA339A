# U4: Board game

A two-player board game called Omvälvning, written in Java with a Swing window. Players place pieces on a grid and flip the opponent's pieces by surrounding them, and hidden mystery squares change the game when they are captured. It was a group assignment and the last one in the course.

## What the assignment required

Two players take turns on a board of at least 8 by 8 squares. A piece flips the opponent's pieces it encloses in any of the eight directions, and after the first move every piece has to be placed next to another one. At least five mystery squares are placed at random, and each one has a hidden effect that triggers the first time it is enclosed. The game ends when the board is full or all mysteries are used, and the winner can enter a name on a top ten highscore list that is saved to a text file. The code had to follow MVC, use an interface or an abstract class, and be documented with Javadoc.

## What was built

A 10 by 10 board of buttons where the players take turns, with flipping in all eight directions. Five mystery squares are placed at random away from the corners and from each other. Three kinds of mystery were made. TimeJump gives the player another turn, Narcissus makes the player skip the next turn, and AbyssalRoar clears all squares around it. When the game ends, the winner enters a name and the highscore list is saved to `highscore.txt` and shown. A reset button starts a new game on a new board.

## How it works

The code is in `src`. `Controller/GameController` holds the board as an array of `Tile` objects and runs the rules. The mysteries implement the `MysteryTile` interface, so the controller can trigger any of them the same way. `Model/Highscore` reads and writes the highscore file, and `View/GameView` draws the board and passes clicks to the controller.

## Language and tools

Java with Swing and file handling. The code uses `List.getFirst()`, which needs Java 21 or later.
