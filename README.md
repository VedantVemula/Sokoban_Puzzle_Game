# 🎮 SOKOBAN – Java Puzzle Game

A graphical 2D puzzle game developed using **Java and Java Swing**, inspired by the classic Sokoban game.

The objective is to move boxes across a grid and place them on designated goal positions without getting blocked by walls or obstacles.

This project demonstrates the practical application of Data Structures and Algorithms, including **Breadth-First Search (BFS), Sorting, Divide and Conquer, and Greedy Approach**, through an interactive puzzle game.

## ✨ Features

- 🎮 Interactive graphical user interface using Java Swing.
- 🧩 Multiple puzzle levels with increasing difficulty.
- 🔓 Level unlocking system.
- 🚶 Player movement using keyboard controls.
- 📦 Box movement and goal detection.
- 🤖 Automatic box movement using pathfinding algorithms.
- 🛣️ Shortest-path calculation using BFS.
- 🎨 Visual path highlighting during automatic movement.
- 🔄 Restart functionality.
- 🏠 Main menu and level selection interface.
- 🏆 Automatic level completion detection.

## 🕹️ Game Controls

| Key / Button | Function |
|---|---|
| W | Move Up |
| A | Move Left |
| S | Move Down |
| D | Move Right |
| H | Activate Auto Move |
| RESTART | Restart the current level |
| BACK | Return to level selection |
| EXIT | Close the game |

## 🧠 Algorithms and Data Structures

The project implements the following algorithmic concepts:

### 1. Breadth-First Search (BFS)

**Implementation:** `Graph.java`

BFS is used to find the shortest path between a selected box position and a goal position.

- Uses a Queue to explore neighboring cells.
- Explores four possible directions: Up, Down, Left and Right.
- Maintains a visited array to prevent revisiting cells.
- Uses a parent array to reconstruct the shortest path.
- Avoids walls and occupied box positions.

**Time Complexity:** O(V + E)

**Space Complexity:** O(V)

Where V represents the number of grid cells and E represents the connections between neighboring cells.

### 2. Sorting

**Implementation:** `GreedySolver.java`

Sorting is used to arrange boxes and goals based on Manhattan distance.

- Boxes are sorted according to their distance from the player.
- Goals are sorted according to their distance from the selected box.
- Helps identify the nearest box and goal.

Manhattan Distance:

`Distance = |x1 - x2| + |y1 - y2|`

**Time Complexity:** O(n log n) for sorting n elements.

### 3. Divide and Conquer

**Implementation:** `GreedySolver.java`

Divide and Conquer is used to identify the nearest box to the player.

The process involves:

1. Divide the list of boxes into two smaller parts.
2. Recursively find the nearest box in each part.
3. Compare the distances of both selected boxes.
4. Return the box with the smaller Manhattan distance.
5. Continue until the nearest box is identified.

**Time Complexity:** O(n)

**Space Complexity:** O(log n) recursion stack for a balanced recursive division.

### 4. Greedy Approach

**Implementation:** `GreedySolver.java`

The Greedy approach selects the nearest available box and goal based on Manhattan distance.

- Selects a box based on its distance from the player.
- Selects the nearest available goal relative to that box.
- Uses BFS to calculate the shortest path between the selected box and goal positions.

This provides an automated approach to selecting a box-goal pair.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Swing | Graphical User Interface |
| Java AWT | GUI components and graphics |
| Eclipse IDE | Development environment |
| Git | Version control |
| GitHub | Source code hosting |

## 📂 Project Structure

```text
Sokoban/
│
├── src/
│   └── MyPack/
│       │
│       ├── Main.java
│       ├── MainMenuUI.java
│       ├── LevelSelectionUI.java
│       ├── SokobanUI.java
│       │
│       ├── GameBoard.java
│       ├── GameObject.java
│       ├── Player.java
│       ├── Box.java
│       │
│       ├── LevelManager.java
│       ├── Graph.java
│       └── GreedySolver.java
│
├── bin/
│   └── MyPack/
│
├── .classpath
├── .project
└── README.md
```

## 📌 Class Descriptions

| Class | Description |
|---|---|
| `Main.java` | Entry point of the application. |
| `MainMenuUI.java` | Displays the main menu with Play, Levels and Exit options. |
| `LevelSelectionUI.java` | Displays the available levels and handles level selection. |
| `SokobanUI.java` | Manages the gameplay interface, keyboard controls and automatic movement. |
| `GameBoard.java` | Manages the game grid, player, boxes, goals and movement logic. |
| `GameObject.java` | Abstract parent class for game objects. |
| `Player.java` | Represents the player and handles position updates. |
| `Box.java` | Represents movable boxes in the game. |
| `LevelManager.java` | Stores level layouts and manages level unlocking. |
| `Graph.java` | Implements BFS for shortest-path calculation. |
| `GreedySolver.java` | Implements Sorting, Divide and Conquer, and Greedy-based box-goal selection. |

## 🚀 How to Run the Project

### Prerequisites

- Java Development Kit (JDK 8 or above).
- Eclipse IDE or any Java-compatible IDE.

### Steps to Run

1. Clone the repository:

```bash
git clone https://github.com/YOUR-USERNAME/Sokoban.git
```

2. Open Eclipse IDE.

3. Navigate to **File → Import → Existing Projects into Workspace**.

4. Select the cloned project folder.

5. Open the `src/MyPack/Main.java` file.

6. Right-click and select **Run As → Java Application**.

7. The Sokoban game will launch.

## 🎯 Game Objective

The objective is to move all boxes onto their designated goal positions.

The player must carefully navigate the grid, avoid walls and obstacles, and position every box correctly to complete the level.

The game automatically detects when all goals are occupied and unlocks the next level.

## 👨‍💻 Developer

**Vedant Vemula**

This project was independently designed and developed as an individual academic project.

**Project Type:** Individual Project  
**Programming Language:** Java  
**Framework:** Java Swing  
**Domain:** Game Development and Data Structures & Algorithms

## 📚 Learning Outcomes

Through this project, I gained practical experience in:

- Object-Oriented Programming using Java.
- Developing desktop applications using Java Swing.
- Implementing graph traversal algorithms.
- Understanding BFS-based shortest-path finding.
- Applying Sorting and Divide and Conquer techniques.
- Implementing Greedy-based selection.
- Working with queues, arrays and collections.
- Designing interactive game interfaces.
- Managing game states and level progression.

---
