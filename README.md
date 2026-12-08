# 🎮 Sokoban – Java Puzzle Game

A 2D Sokoban puzzle game developed using **Java and Java Swing**. The objective is to move boxes onto designated target positions while navigating through walls and obstacles.

The project combines an interactive graphical user interface with fundamental Data Structures and Algorithms concepts, including **Breadth-First Search (BFS), Sorting, and Divide and Conquer**.

## ✨ Features

- **Interactive Gameplay:** Control the player using keyboard keys.
- **Three Levels:** Play through three different puzzle levels.
- **Level Unlocking:** Complete a level to unlock the next level.
- **Auto Move:** Automatically calculates a path for moving a box towards a goal.
- **Path Visualization:** Highlights the calculated path during automatic movement.
- **Restart Option:** Restart the current level at any time.
- **Graphical User Interface:** Built using Java Swing.
- **Level Selection:** Choose from available unlocked levels.

## 🕹️ Controls

| Key / Button | Action |
|---|---|
| W | Move Up |
| A | Move Left |
| S | Move Down |
| D | Move Right |
| H | Automatic Box Movement |
| RESTART | Restart Current Level |
| BACK | Return to Level Selection |
| EXIT | Close the Game |

## 🧠 Algorithms and Data Structures

This project demonstrates the application of different algorithms and data structures.

### 1. Breadth-First Search (BFS)
- Implemented in the `Graph.java` class.
- Finds the shortest path between a box and a target position.
- Uses a Queue to explore neighboring cells.
- Uses a visited array to avoid revisiting cells.
- Uses a parent array to reconstruct the shortest path.

**Time Complexity:** O(V + E)

### 2. Sorting
- Implemented in the `GreedySolver.java` class.
- Sorts boxes based on their Manhattan distance from the player.
- Sorts available goals based on their Manhattan distance from the selected box.
- Helps identify the nearest box and goal.

**Time Complexity:** O(n log n) for sorting n elements.

### 3. Divide and Conquer
- Implemented in the `GreedySolver.java` class.
- Recursively divides the list of boxes into smaller parts.
- Compares the nearest box from each part.
- Returns the box with the minimum Manhattan distance from the player.

**Time Complexity:** O(n) for finding the nearest box.

### 4. Greedy Approach
- Selects the nearest box based on Manhattan distance.
- Selects the nearest available goal based on Manhattan distance.
- Uses BFS to calculate the shortest path between the selected positions.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **GUI Framework:** Java Swing
- **IDE:** Eclipse IDE
- **Data Structures:** Queue, Array, ArrayList
- **Algorithms:** BFS, Sorting, Divide and Conquer, Greedy Approach
- **Version Control:** Git and GitHub

## 📂 Project Structure

```text
Sokoban/
│
├── src/
│   └── MyPack/
│       ├── Main.java
│       ├── MainMenuUI.java
│       ├── LevelSelectionUI.java
│       ├── SokobanUI.java
│       ├── GameBoard.java
│       ├── GameObject.java
│       ├── Player.java
│       ├── Box.java
│       ├── LevelManager.java
│       ├── Graph.java
│       └── GreedySolver.java
│
└── README.md
```

## 📌 Class Descriptions

| Class | Description |
|---|---|
| `Main.java` | Entry point of the application. |
| `MainMenuUI.java` | Displays the main menu. |
| `LevelSelectionUI.java` | Displays available levels. |
| `SokobanUI.java` | Handles gameplay, keyboard controls and GUI updates. |
| `GameBoard.java` | Manages the game grid, player, boxes and goals. |
| `GameObject.java` | Base class for game objects. |
| `Player.java` | Handles player movement. |
| `Box.java` | Represents movable boxes. |
| `LevelManager.java` | Stores levels and manages level unlocking. |
| `Graph.java` | Implements BFS shortest-path search. |
| `GreedySolver.java` | Implements sorting, Divide and Conquer and automatic path selection. |

## 🚀 How to Run the Project

### Prerequisites
- Java Development Kit (JDK 8 or above).
- Eclipse IDE or another Java IDE.

### Steps

1. Clone this repository:

```bash
git clone https://github.com/YOUR-USERNAME/Sokoban.git
```

2. Open Eclipse IDE.

3. Select **File → Import → Existing Projects into Workspace**.

4. Select the cloned Sokoban project folder.

5. Open `src/MyPack/Main.java`.

6. Run the `Main.java` file as a Java Application.

7. Start playing!

## 🎯 Objective

The main objective of this project is to develop an interactive puzzle game while applying important Data Structures and Algorithms concepts in a real-world application.

It demonstrates how graph traversal, shortest-path algorithms, sorting techniques and Divide and Conquer can be incorporated into a Java-based game.

## 👥 Team Project

Developed as part of an academic Data Structures and Algorithms project.

**Language:** Java  
**Project Type:** Desktop Puzzle Game  
**Domain:** Game Development and Algorithm Design

---
