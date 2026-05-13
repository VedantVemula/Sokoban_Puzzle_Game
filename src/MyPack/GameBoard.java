package MyPack;

import java.util.*;

public class GameBoard {

    public final int ROWS = 10;
    public final int COLS = 12;

    private char[][] board;
    private boolean[][] goalMap = new boolean[ROWS][COLS];
    Player player;

    public GameBoard(char[][] levelData) {

        board = new char[ROWS][COLS];

        for (int i = 0; i < ROWS; i++)
            board[i] = Arrays.copyOf(levelData[i], COLS);

        locatePlayer();
        locateGoals();
    }

    public int getRows() { return ROWS; }
    public int getCols() { return COLS; }
    public char getCell(int x, int y) { return board[x][y]; }
    public Player getPlayer() { return player; }

    private void locateGoals() {
        for (int i = 0; i < ROWS; i++)
            for (int j = 0; j < COLS; j++)
                if (board[i][j] == '.')
                    goalMap[i][j] = true;
    }

    private void locatePlayer() {
        for (int i = 0; i < ROWS; i++)
            for (int j = 0; j < COLS; j++)
                if (board[i][j] == '@')
                    player = new Player(i, j);
    }

    public void movePlayer(char c) {

        int dx = 0, dy = 0;

        switch (c) {
            case 'W': dx = -1; break;
            case 'S': dx = 1; break;
            case 'A': dy = -1; break;
            case 'D': dy = 1; break;
            default: return;
        }

        int nx = player.getX() + dx;
        int ny = player.getY() + dy;

        if (isFree(nx, ny)) {
            movePlayerTo(nx, ny);
        }
        else if (board[nx][ny] == '$') {

            int bx = nx + dx;
            int by = ny + dy;

            if (isFree(bx, by)) {
                moveBox(nx, ny, bx, by);
                movePlayerTo(nx, ny);
            }
        }
    }

    private void movePlayerTo(int x, int y) {
        board[player.getX()][player.getY()] =
                goalMap[player.getX()][player.getY()] ? '.' : ' ';
        board[x][y] = '@';
        player.setPosition(x, y);
    }

    private void moveBox(int x1, int y1, int x2, int y2) {
        board[x2][y2] = goalMap[x2][y2] ? '+' : '$';
        board[x1][y1] = goalMap[x1][y1] ? '.' : ' ';
    }

    public void moveBoxStep(int fromX, int fromY, int toX, int toY) {
        board[toX][toY] = goalMap[toX][toY] ? '+' : '$';
        board[fromX][fromY] = goalMap[fromX][fromY] ? '.' : ' ';
    }

    private boolean isFree(int x, int y) {
        return board[x][y] == ' ' || board[x][y] == '.';
    }

    public boolean isSolved() {
        for (int i = 0; i < ROWS; i++)
            for (int j = 0; j < COLS; j++)
                if (goalMap[i][j] && board[i][j] != '+')
                    return false;
        return true;
    }

    public List<Box> getBoxes() {
        List<Box> boxes = new ArrayList<>();
        for (int i = 0; i < ROWS; i++)
            for (int j = 0; j < COLS; j++)
                if (board[i][j] == '$')
                    boxes.add(new Box(i, j));
        return boxes;
    }

    public List<int[]> getGoals() {
        List<int[]> goals = new ArrayList<>();
        for (int i = 0; i < ROWS; i++)
            for (int j = 0; j < COLS; j++)
                if (goalMap[i][j] && board[i][j] == '.')
                    goals.add(new int[]{i, j});
        return goals;
    }
    public void markPath(List<int[]> path) {

        for (int[] p : path) {

            int x = p[0];
            int y = p[1];

            if (board[x][y] == ' ' ||
                board[x][y] == '.') {

                board[x][y] = '*';
            }
        }
    }

    public void clearPath() {

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {

                if (board[i][j] == '*') {

                    board[i][j] =
                            goalMap[i][j] ? '.' : ' ';
                }
            }
        }
    }
}