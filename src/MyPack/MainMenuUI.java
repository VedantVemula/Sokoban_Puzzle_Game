package MyPack;

import javax.swing.*;
import java.awt.*;

public class MainMenuUI extends JFrame {

    private final Color BG_COLOR = new Color(30, 35, 45);
    private final Color BTN_COLOR = new Color(70, 130, 180);
    private final Color BTN_HOVER = new Color(100, 160, 210);

    public MainMenuUI() {

        setTitle("Sokoban Game");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(BG_COLOR);
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(20, 0, 20, 0);

        JLabel title = new JLabel("SOKOBAN");
        title.setFont(new Font("Segoe UI", Font.BOLD, 60));
        title.setForeground(Color.WHITE);

        gbc.gridy = 0;
        panel.add(title, gbc);

        JButton playBtn = createButton("PLAY");
        JButton levelBtn = createButton("LEVELS");
        JButton exitBtn = createButton("EXIT");

        gbc.gridy = 1;
        panel.add(playBtn, gbc);

        gbc.gridy = 2;
        panel.add(levelBtn, gbc);

        gbc.gridy = 3;
        panel.add(exitBtn, gbc);

        playBtn.addActionListener(e -> {
            dispose();
            new LevelSelectionUI();
        });

        levelBtn.addActionListener(e -> {
            dispose();
            new LevelSelectionUI();
        });

        exitBtn.addActionListener(e -> System.exit(0));

        add(panel);
        setVisible(true);
    }

    private JButton createButton(String text) {

        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 28));
        btn.setForeground(Color.WHITE);
        btn.setBackground(BTN_COLOR);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(250, 60));
        btn.setBorder(BorderFactory.createEmptyBorder());

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(BTN_HOVER);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(BTN_COLOR);
            }
        });

        return btn;
    }
}