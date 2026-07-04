# 🎮 Tic-Tac-Toe Game (Java Swing + Maven)

A polished, fully object-oriented **Tic-Tac-Toe** desktop application built with **Java 21** and **Java Swing**, developed as a professional portfolio project for a Java Development Internship. It features two game modes, a three-tier AI opponent (including an **unbeatable Minimax-based Hard mode**), a live scoreboard, and a clean, modern UI.

---

## 📖 Project Description

This project implements the classic Tic-Tac-Toe game as a desktop GUI application using Java Swing, following clean object-oriented design principles and a layered package structure (`model`, `service`, `ui`, `util`). It was built to demonstrate practical skills in Java application architecture, GUI development, algorithm design (Minimax), and clean coding practices — suitable for showcasing on GitHub, LinkedIn, and a resume.

---

## ✨ Features

### Main Menu
- New Game
- Exit

### Game Modes
- **Player vs Player** — two humans share the same board
- **Player vs Computer** — play against an AI opponent

### Computer Difficulty Levels
- **Easy** — makes fully random moves
- **Medium** — wins when possible, blocks the opponent's winning move, otherwise plays randomly
- **Hard** — powered by the **Minimax algorithm**; mathematically guaranteed to never lose (it will always win when possible, or force a draw)

### Gameplay
- Classic 3×3 grid with clearly marked **X** and **O**
- Turn indicator in the status bar
- Occupied cells are automatically disabled
- Full win detection: rows, columns, and both diagonals
- Draw detection when the board fills with no winner
- "Computer is thinking..." indicator with a short simulated delay for a natural feel

### Scoreboard
- Persistent running score for Player X, Player O, and Draws
- Displayed live at the top of the game window

### Controls
- **Restart** — starts a new round, keeping the scoreboard
- **Reset Score** — clears the scoreboard back to zero
- **Main Menu** — returns to the main menu to change mode/difficulty
- **Exit** — closes the application

### Dialogs
- Winner announcement dialog with **Play Again** / **Main Menu** options
- Draw announcement dialog with the same options

### Sound (Optional, Fails Gracefully)
- Click sound on every move
- Win sound when a game ends
- If sound files are not present, the game runs normally without any errors or crashes

### Professional UI
- Centered, fixed-size (non-resizable) windows
- Clean color palette with strong contrast and readable fonts
- Built using `BorderLayout`, `GridLayout`, and `CardLayout` with proper padding and spacing
- Native system look-and-feel applied where available

### Robustness
- Defensive checks on every board interaction (no out-of-bounds or double-placement bugs)
- All optional resources (sound) are wrapped in try/catch and degrade gracefully
- No unhandled exceptions during normal gameplay

---

## 🛠️ Technologies Used

| Technology         | Purpose                              |
|--------------------|---------------------------------------|
| Java 21            | Core language                         |
| Java Swing         | Graphical user interface              |
| Maven              | Build automation and dependency setup |
| javax.sound.sampled| Optional sound effects                |
| Minimax Algorithm  | Unbeatable Hard-difficulty AI         |
| IntelliJ IDEA      | Recommended IDE                       |

No external third-party libraries are required — the project relies entirely on the standard Java SE platform.

---

## 📁 Folder Structure

```
TicTacToeGame/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── pinnacle/
        │           └── tictactoe/
        │               ├── Main.java
        │               ├── model/
        │               │   ├── Board.java
        │               │   ├── Difficulty.java
        │               │   ├── GameMode.java
        │               │   ├── Mark.java
        │               │   ├── Move.java
        │               │   └── Player.java
        │               ├── service/
        │               │   ├── AIStrategy.java
        │               │   ├── ComputerPlayer.java
        │               │   ├── EasyAIStrategy.java
        │               │   ├── GameController.java
        │               │   ├── HardAIStrategy.java
        │               │   ├── MediumAIStrategy.java
        │               │   └── SoundManager.java
        │               ├── ui/
        │               │   ├── GameWindow.java
        │               │   └── MainMenu.java
        │               └── util/
        │                   └── GameUtils.java
        └── resources/
            └── sounds/
                └── README.txt   (optional click.wav / win.wav go here)
```

### Package Responsibilities
- **`model`** — plain data/state classes: `Board`, `Player`, `Mark`, `Move`, enums for mode/difficulty. No UI or game-flow logic.
- **`service`** — game rules and AI: `GameController` orchestrates a session; `AIStrategy` implementations (`Easy`/`Medium`/`Hard`) provide computer decision-making; `SoundManager` handles optional audio.
- **`ui`** — Swing screens: `MainMenu` (menu + mode/difficulty selection) and `GameWindow` (the actual board, scoreboard, and controls).
- **`util`** — shared constants and helpers (`GameUtils`) for consistent colors, fonts, and button styling.

---

## ▶️ How to Run

### Option 1 — IntelliJ IDEA (Recommended)
1. Open IntelliJ IDEA → **File → Open** → select the `TicTacToeGame` folder.
2. Let IntelliJ import the Maven project automatically (it will detect `pom.xml`).
3. Open `src/main/java/com/pinnacle/tictactoe/Main.java`.
4. Click the green **Run** ▶ button next to the `main` method.

### Option 2 — Command Line (Maven)
```bash
cd TicTacToeGame
mvn clean package
java -jar target/tictactoe-game.jar
```

### Option 3 — Maven Exec Plugin
```bash
mvn clean compile exec:java
```

**Requirements:** JDK 21 or later, Apache Maven 3.8+.

---

## 🖼️ Screenshots

> Add screenshots here after running the application locally.

```
docs/screenshots/main-menu.png
docs/screenshots/mode-selection.png
docs/screenshots/gameplay-board.png
docs/screenshots/winner-dialog.png
```

---

## 🚀 Future Improvements

- Add a persistent scoreboard (save/load scores between sessions via a local file or database)
- Add animated win-line highlighting across the winning row/column/diagonal
- Add a settings screen for custom player names and theme colors
- Add network multiplayer support (LAN or online) for remote Player vs Player games
- Add unit tests (JUnit 5) covering `Board`, `GameController`, and each `AIStrategy`
- Package as a native installer using `jpackage` for one-click distribution
- Add an adjustable board size (4×4, 5×5) with a configurable win-length

---

## 👤 Author

Built as part of a Java Development Internship portfolio project.

---

## 📄 License

This project is free to use for educational and portfolio purposes.
