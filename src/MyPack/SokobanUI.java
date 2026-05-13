package MyPack;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SokobanUI extends JFrame {

    private GameBoard board;
    private JButton[][] cells;
    private int currentLevel;
    private boolean solvedShown = false;
    private boolean autoRunning = false;

    // Modern color palette
    private final Color BG_COLOR = new Color(30, 35, 45);
    private final Color FLOOR = new Color(70, 75, 90);
    private final Color WALL = new Color(120, 60, 60);
    private final Color PLAYER = new Color(255, 200, 90);
    private final Color BOX = new Color(0, 150, 120);
    private final Color GOAL = new Color(0, 200, 150);
    private final Color PATH = new Color(100, 180, 255);

    public SokobanUI(int level) {

        this.currentLevel = level;
        board = new GameBoard(LevelManager.getLevel(level));

        setTitle("Sokoban - Level " + level);
        setSize(950, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_COLOR);

        // 🔹 TOP PANEL WITH INSTRUCTIONS
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(BG_COLOR);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel title = new JLabel("LEVEL " + level, SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);

        JLabel controls = new JLabel(
                "W ↑  A ←  S ↓  D →   |   H - Auto Move   |   Restart - Reset Level   |   Back - Level Menu",
                SwingConstants.CENTER
        );
        controls.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        controls.setForeground(new Color(200, 200, 200));

        JPanel centerPanel = new JPanel(new GridLayout(2, 1));
        centerPanel.setBackground(BG_COLOR);
        centerPanel.add(title);
        centerPanel.add(controls);

        JButton restartBtn = modernButton("Restart");
        restartBtn.addActionListener(e -> {
            dispose();
            new SokobanUI(currentLevel);
        });

        JButton backBtn = modernButton("Back");
        backBtn.addActionListener(e -> {
            dispose();
            new LevelSelectionUI();
        });

        topPanel.add(restartBtn, BorderLayout.WEST);
        topPanel.add(centerPanel, BorderLayout.CENTER);
        topPanel.add(backBtn, BorderLayout.EAST);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // 🔹 GRID PANEL
        JPanel gridPanel = new JPanel(
                new GridLayout(board.getRows(), board.getCols(), 4, 4)
        );
        gridPanel.setBackground(BG_COLOR);
        gridPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        cells = new JButton[board.getRows()][board.getCols()];

        for (int i = 0; i < board.getRows(); i++) {
            for (int j = 0; j < board.getCols(); j++) {

                JButton btn = new JButton();
                btn.setEnabled(false);
                btn.setFocusPainted(false);
                btn.setBorder(BorderFactory.createEmptyBorder());
                btn.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));

                cells[i][j] = btn;
                gridPanel.add(btn);
            }
        }

        mainPanel.add(gridPanel, BorderLayout.CENTER);
        add(mainPanel);

        setupKeys();
        refresh();
        setVisible(true);
    }

    private JButton modernButton(String text) {

        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(70, 130, 180));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(100, 160, 210));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(70, 130, 180));
            }
        });

        return btn;
    }

    private void setupKeys() {

        JComponent root = getRootPane();

        bind(root, "W", () -> move('W'));
        bind(root, "S", () -> move('S'));
        bind(root, "A", () -> move('A'));
        bind(root, "D", () -> move('D'));
        bind(root, "H", this::autoMoveBox);
    }

    private void bind(JComponent comp, String key, Runnable action) {

        comp.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(key), key);

        comp.getActionMap().put(key,
                new AbstractAction() {
                    public void actionPerformed(
                            java.awt.event.ActionEvent e
                    ) {
                        action.run();
                    }
                });
    }

    private void move(char c) {
        if (autoRunning) return;
        board.movePlayer(c);
        refresh();
    }

    private void autoMoveBox() {

        List<int[]> path = GreedySolver.getAutoMovePath(board);
        if (path == null || path.isEmpty()) return;

        autoRunning = true;

        List<Box> boxes = board.getBoxes();
        if (boxes.isEmpty()) return;

        Box box = boxes.get(0);
        final int[] pos = {box.getX(), box.getY()};
        final int[] index = {0};

        board.markPath(path);
        refresh();

        Timer moveTimer = new Timer(250, null);

        moveTimer.addActionListener(e -> {

            if (index[0] >= path.size()) {
                moveTimer.stop();
                board.clearPath();
                autoRunning = false;
                refresh();
                return;
            }

            int nx = path.get(index[0])[0];
            int ny = path.get(index[0])[1];

            board.moveBoxStep(pos[0], pos[1], nx, ny);

            pos[0] = nx;
            pos[1] = ny;
            index[0]++;

            refresh();
        });

        moveTimer.start();
    }

    private void refresh() {

        for (int i = 0; i < board.getRows(); i++) {
            for (int j = 0; j < board.getCols(); j++) {

                char ch = board.getCell(i, j);
                JButton b = cells[i][j];

                b.setText("");

                switch (ch) {

                    case '#':
                        b.setBackground(WALL);
                        break;

                    case '@':
                        b.setBackground(PLAYER);
                        b.setText("🙂");
                        break;

                    case '$':
                        b.setBackground(BOX);
                        b.setText("📦");
                        break;

                    case '+':
                        b.setBackground(GOAL);
                        b.setText("📦");
                        break;

                    case '.':
                        b.setBackground(GOAL);
                        b.setText("🎯");
                        break;

                    case '*':
                        b.setBackground(PATH);
                        break;

                    default:
                        b.setBackground(FLOOR);
                }
            }
        }

        if (board.isSolved() && !solvedShown) {

            solvedShown = true;
            LevelManager.unlockNext(currentLevel);

            JOptionPane.showMessageDialog(
                    this,
                    "🎉 Level " + currentLevel + " Completed!"
            );

            dispose();
            new LevelSelectionUI();
        }
    }
}