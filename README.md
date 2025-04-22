# ColorMystery

*Unfortunately we ran out of time and the master-branch does not have a working multiplayermode. A fair bit of the functionality can be seen in branch 131-add-multiplayer-functionality. We hope you enjoy our almost-finished game :D*

The game concept of ColorMystery is based on the board game Mastermind. 
Players use logic and strategic guessing to uncover a hidden color combination. 
The goal is to guess the pattern with the fewest attempts.

## Project structure

### Android

- `android/java/progark.mygdx.game.android`: AndroidLauncher.java and FirebaseInterfaceImpl.java, launches the application
- `android/assets/gui`: contains all the textures
- `android/assets/sounds`: contains the game music

### Core

- `core/main/java/progark.mygdx.game/controller`: Contains all the controllers, responsible for handling user input and updating the model or view accordingly.
- `core/main/java/progark.mygdx.game/manager`: Contains game-level managers that coordinate different aspects of the application.
- `core/main/java/progark.mygdx.game/model`: Model classes that encapsulate the game’s business logic and data.
- `core/main/java/progark.mygdx.game/model/mode`: Contains classes that encapsulate difficulty strategies.
- `core/main/java/progark.mygdx.game/model/pegcombination`: Houses the game-specific data structures.
- `core/main/java/progark.mygdx.game/networking`: Contains the interface FirebaseInterface.java.
- `core/main/java/progark.mygdx.game/state/modelstates`: Defines states related to the game model.
- `core/main/java/progark.mygdx.game/state/viewstates`: Defines view/UI states — each state corresponds to a screen in the app.
- `core/main/java/progark.mygdx.game/view`: Contains the view layer components, which display the current state of the model to the user.


## Instructions for compilation and execution
Instructions on how to install, compile and execute:
1. Clone the repository from Github
2. Open the project in Android Studio
3. Click **Sync Project with Gradle Files** in **File** on the toolbar
4. Choose the **android** configuration
5. Launch an emulator
6. Open Device Manager
7. Start an Android Virtual Device (AVD)
8. Click the green run button
9. The game will build and launch on the emulator

## How to play
- **Join a game** by clicking "Join Game", enter a nickname and PIN received by host, click "Join"
- **Create a new game** by clicking "New Game", choose the desired level and mode, click "Create Game"
- When choosing "Single Player", you will enter the game directly after clicking "Create Game"
- For **instructions** on how to play, click "Tutorial"
- When all players has entered the lobby the **host** can click "Start Game"
- When choosing "Multiplayer", all the players will have to solve the same pattern, the player with fewest attempts win
- Click on the desired color peg to put on board
- When all the empty holes are filled out, click the "Guess" button to guess
- To change the color of a selected peg, first click on the peg you want to modify, then click on the new color you want to apply
- The score is based on how few attempts the player uses
- A **leaderboard** will be presented after each game
- To turn off/on music or color blind mode, click the settings button

### General rules
*The game will give feedback after each guess*

- **Black peg**: One of the guessed pegs is the correct color **and** in the correct position
- **White peg**: One of the guessed pegs is the correct color but **in the wrong position**
- **No peg**: The color does not appear in the secret code
- The feedback pegs do not correspond to the position of the colored pegs






