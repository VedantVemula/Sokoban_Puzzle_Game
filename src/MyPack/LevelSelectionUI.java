package MyPack;

import javax.swing.*;
import java.awt.*;

public class LevelSelectionUI extends JFrame {

    private final Color BG_COLOR = new Color(30, 35, 45);
    private final Color BTN_COLOR = new Color(70, 130, 180);
    private final Color LOCK_COLOR = new Color(100, 100, 100);

    public LevelSelectionUI() {

        setTitle("Select Level");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_COLOR);

        JLabel title = new JLabel("SELECT LEVEL", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 40));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));

        mainPanel.add(title, BorderLayout.NORTH);

        int totalLevels = LevelManager.getTotalLevels();

        JPanel gridPanel = new JPanel(
                new GridLayout(1, totalLevels, 40, 0)
        );
        gridPanel.setBackground(BG_COLOR);
        gridPanel.setBorder(BorderFactory.createEmptyBorder(100, 100, 100, 100));

        for (int i = 1; i <= totalLevels; i++) {

            JButton levelBtn = new JButton();
            levelBtn.setFont(new Font("Segoe UI", Font.BOLD, 40));
            levelBtn.setFocusPainted(false);
            levelBtn.setPreferredSize(new Dimension(120, 120));

            if (LevelManager.isUnlocked(i)) {
                levelBtn.setText(String.valueOf(i));
                levelBtn.setBackground(BTN_COLOR);
                levelBtn.setForeground(Color.WHITE);
            } else {
                levelBtn.setText("🔒");
                levelBtn.setBackground(LOCK_COLOR);
                levelBtn.setForeground(Color.WHITE);
                levelBtn.setEnabled(false);
            }

            int level = i;

            levelBtn.addActionListener(e -> {
                dispose();
                new SokobanUI(level);
            });

            gridPanel.add(levelBtn);
        }

        mainPanel.add(gridPanel, BorderLayout.CENTER);

        JButton backBtn = new JButton("BACK");
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 20));
        backBtn.setBackground(BTN_COLOR);
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        backBtn.addActionListener(e -> {
            dispose();
            new MainMenuUI();
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(BG_COLOR);
        bottomPanel.add(backBtn);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }
}